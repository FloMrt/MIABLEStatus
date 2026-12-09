package org.apache.olingo.odata2.core.batch.v2;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.olingo.odata2.api.batch.BatchException;
import org.apache.olingo.odata2.api.commons.HttpContentType;
import org.apache.olingo.odata2.core.batch.AcceptParser;
import org.apache.olingo.odata2.core.batch.BatchHelper;
import org.apache.olingo.odata2.core.commons.ContentType;
import org.apache.olingo.odata2.core.commons.Decoder;

/* JADX INFO: loaded from: classes5.dex */
public class BatchParserCommon {
    private static final Pattern PATTERN_LAST_CRLF = Pattern.compile("(.*)(\r\n){1}( *)", 32);
    private static final Pattern PATTERN_BOUNDARY = Pattern.compile("((?:\\w|[-.'+]){1,70})|\"((?:\\w|[-.'+(),/:=?]|\\s){0,69}(?:\\w|[-.'+(),/:=?]))\"");
    protected static final Pattern PATTERN_HEADER_LINE = Pattern.compile("((?:\\w|[!#$%\\&'*+\\-.^`|~])+):\\s?(.*)\\s*");
    public static final Pattern PATTERN_MULTIPART_MIXED = Pattern.compile("multipart/mixed(.*)", 2);
    public static final Pattern PATTERN_CONTENT_TYPE_APPLICATION_HTTP = Pattern.compile(HttpContentType.APPLICATION_HTTP, 2);
    public static final Pattern PATTERN_RELATIVE_URI = Pattern.compile("([^/][^?]*)(\\?.*)?");

    private BatchParserCommon() {
    }

    public static String trimLineListToLength(List<Line> list, int i) {
        String strLineListToString = lineListToString(list);
        int iMin = Math.min(i, strLineListToString.length());
        return iMin > 0 ? strLineListToString.substring(0, iMin) : "";
    }

    public static String lineListToString(List<Line> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<Line> it2 = list.iterator();
        while (it2.hasNext()) {
            sb.append(it2.next().toString());
        }
        return sb.toString();
    }

    public static InputStream convertToInputStream(String str, BatchQueryOperation batchQueryOperation, int i) throws BatchException {
        String strTrimLineListToLength;
        Charset charsetExtractCharset = BatchHelper.extractCharset(ContentType.parse(str));
        if (i <= -1) {
            strTrimLineListToLength = lineListToString(batchQueryOperation.getBody());
        } else {
            strTrimLineListToLength = trimLineListToLength(batchQueryOperation.getBody(), i);
        }
        return new ByteArrayInputStream(strTrimLineListToLength.getBytes(charsetExtractCharset));
    }

    static List<List<Line>> splitMessageByBoundary(List<Line> list, String str) throws BatchException {
        LinkedList linkedList = new LinkedList();
        List arrayList = new ArrayList();
        String strQuote = Pattern.quote(str);
        Pattern patternCompile = Pattern.compile(BatchLineReader.DOUBLE_DASH + strQuote + "--[\\s ]*");
        Pattern patternCompile2 = Pattern.compile(BatchLineReader.DOUBLE_DASH + strQuote + "[\\s ]*");
        boolean z = false;
        for (Line line : list) {
            if (patternCompile.matcher(line.toString()).matches()) {
                removeEndingCRLFFromList(arrayList);
                linkedList.add(arrayList);
                z = true;
            } else if (patternCompile2.matcher(line.toString()).matches()) {
                removeEndingCRLFFromList(arrayList);
                linkedList.add(arrayList);
                arrayList = new LinkedList();
            } else {
                arrayList.add(line);
            }
            if (z) {
                break;
            }
        }
        int lineNumber = !list.isEmpty() ? list.get(0).getLineNumber() : 0;
        if (!linkedList.isEmpty()) {
            linkedList.remove(0);
            if (!z) {
                throw new BatchException(BatchException.MISSING_CLOSE_DELIMITER.addContent(Integer.valueOf(lineNumber)));
            }
            if (linkedList.isEmpty()) {
                throw new BatchException(BatchException.NO_MATCH_WITH_BOUNDARY_STRING.addContent(str).addContent(Integer.valueOf(lineNumber)));
            }
            return linkedList;
        }
        throw new BatchException(BatchException.MISSING_BOUNDARY_DELIMITER.addContent(Integer.valueOf(lineNumber)));
    }

    private static void removeEndingCRLFFromList(List<Line> list) {
        if (list.isEmpty()) {
            return;
        }
        list.add(removeEndingCRLF(list.remove(list.size() - 1)));
    }

    public static Line removeEndingCRLF(Line line) {
        Matcher matcher = PATTERN_LAST_CRLF.matcher(line.toString());
        return matcher.matches() ? new Line(matcher.group(1), line.getLineNumber()) : line;
    }

    public static Header consumeHeaders(List<Line> list) throws BatchException {
        Header header = new Header(!list.isEmpty() ? list.get(0).getLineNumber() : 0);
        Iterator<Line> it2 = list.iterator();
        AcceptParser acceptParser = new AcceptParser();
        int lineNumber = 0;
        int lineNumber2 = 0;
        boolean z = true;
        while (it2.hasNext() && z) {
            Line next = it2.next();
            Matcher matcher = PATTERN_HEADER_LINE.matcher(next.toString());
            if (matcher.matches() && matcher.groupCount() == 2) {
                it2.remove();
                String strTrim = matcher.group(1).trim();
                String strTrim2 = matcher.group(2).trim();
                if ("Accept".equalsIgnoreCase(strTrim)) {
                    acceptParser.addAcceptHeaderValue(strTrim2);
                    lineNumber = next.getLineNumber();
                } else if ("Accept-Language".equalsIgnoreCase(strTrim)) {
                    acceptParser.addAcceptLanguageHeaderValue(strTrim2);
                    lineNumber2 = next.getLineNumber();
                } else {
                    header.addHeader(strTrim, Header.splitValuesByComma(strTrim2), next.getLineNumber());
                }
            } else {
                z = false;
            }
        }
        header.addHeader("Accept", acceptParser.parseAcceptHeaders(), lineNumber);
        header.addHeader("Accept-Language", acceptParser.parseAcceptableLanguages(), lineNumber2);
        return header;
    }

    public static void consumeBlankLine(List<Line> list, boolean z) throws BatchException {
        if (!list.isEmpty() && list.get(0).toString().matches("\\s*\r\n\\s*")) {
            list.remove(0);
        } else if (z) {
            throw new BatchException(BatchException.MISSING_BLANK_LINE.addContent("[None]").addContent(Integer.valueOf(list.isEmpty() ? 0 : list.get(0).getLineNumber())));
        }
    }

    public static String getBoundary(String str, int i) throws BatchException {
        if (str.toLowerCase(Locale.ENGLISH).startsWith(HttpContentType.MULTIPART_MIXED)) {
            for (String str2 : str.split(";")) {
                String[] strArrSplit = str2.split(Constants.compare);
                if (strArrSplit.length == 2 && BatchLineReader.BOUNDARY.equals(strArrSplit[0].trim().toLowerCase(Locale.ENGLISH))) {
                    if (PATTERN_BOUNDARY.matcher(strArrSplit[1]).matches()) {
                        return trimQuota(strArrSplit[1].trim());
                    }
                    throw new BatchException(BatchException.INVALID_BOUNDARY.addContent(Integer.valueOf(i)));
                }
            }
        }
        throw new BatchException(BatchException.INVALID_CONTENT_TYPE.addContent(HttpContentType.MULTIPART_MIXED));
    }

    private static String trimQuota(String str) {
        return str.matches("\".*\"") ? str.replace("\"", "") : str;
    }

    public static Map<String, List<String>> parseQueryParameter(Line line) {
        HashMap map = new HashMap();
        String[] strArrSplit = line.toString().split(" ");
        if (strArrSplit.length == 3) {
            String[] strArrSplit2 = strArrSplit[1].split("\\?");
            if (strArrSplit2.length == 2) {
                for (String str : strArrSplit2[1].split("&")) {
                    String[] strArrSplit3 = str.split(Constants.compare);
                    String str2 = strArrSplit3[0];
                    if (strArrSplit3.length == 2) {
                        List linkedList = (List) map.get(str2);
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                        }
                        map.put(str2, linkedList);
                        linkedList.add(Decoder.decode(strArrSplit3[1]));
                    }
                }
            }
        }
        return map;
    }
}
