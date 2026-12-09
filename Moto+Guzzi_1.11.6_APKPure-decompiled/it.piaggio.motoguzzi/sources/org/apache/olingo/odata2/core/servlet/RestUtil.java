package org.apache.olingo.odata2.core.servlet;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.servlet.http.HttpServletRequest;
import org.apache.olingo.odata2.api.exception.ODataBadRequestException;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.exception.ODataNotFoundException;
import org.apache.olingo.odata2.api.exception.ODataUnsupportedMediaTypeException;
import org.apache.olingo.odata2.api.uri.PathInfo;
import org.apache.olingo.odata2.api.uri.PathSegment;
import org.apache.olingo.odata2.core.ODataPathSegmentImpl;
import org.apache.olingo.odata2.core.PathInfoImpl;
import org.apache.olingo.odata2.core.commons.ContentType;
import org.apache.olingo.odata2.core.commons.Decoder;

/* JADX INFO: loaded from: classes5.dex */
public class RestUtil {
    private static final String ACCEPT_FORM_ENCODING = "odata-accept-forms-encoding";
    private static final Pattern REG_EX_ACCEPT;
    private static final Pattern REG_EX_ACCEPT_LANGUAGES;
    private static final Pattern REG_EX_ACCEPT_LANGUAGES_WITH_Q_FACTOR;
    private static final Pattern REG_EX_ACCEPT_WITH_Q_FACTOR;
    private static final String REG_EX_FIELD_VALUE_SEPARATOR = ",\\s*";
    private static final Pattern REG_EX_MATRIX_PARAMETER;
    private static final String REG_EX_OPTIONAL_WHITESPACE = "\\s*";
    private static final String REG_EX_PARAMETER = "(?:;\\s*(?:(?:[^qQ].*)|(?:[qQ]\\s*=\\s*(?:[^01].*))))*";
    private static final String REG_EX_QVALUE = "q=((?:1(?:\\.0{0,3})?)|(?:0(?:\\.[0-9]{0,3})?))";

    static {
        Pattern patternCompile = Pattern.compile("([a-z\\*\\s]+/[a-zA-Z\\+\\*\\-=\\s]+(?:;\\s*(?:(?:[^qQ].*)|(?:[qQ]\\s*=\\s*(?:[^01].*))))*)");
        REG_EX_ACCEPT = patternCompile;
        REG_EX_ACCEPT_WITH_Q_FACTOR = Pattern.compile(patternCompile + "(?:\\s*q=((?:1(?:\\.0{0,3})?)|(?:0(?:\\.[0-9]{0,3})?)))?");
        Pattern patternCompile2 = Pattern.compile("((?:\\*)|(?:[a-z]{1,8}(?:\\-[a-zA-Z]{1,8})?))");
        REG_EX_ACCEPT_LANGUAGES = patternCompile2;
        REG_EX_ACCEPT_LANGUAGES_WITH_Q_FACTOR = Pattern.compile(patternCompile2 + "(?:;\\s*q=((?:1(?:\\.0{0,3})?)|(?:0(?:\\.[0-9]{0,3})?)))?");
        REG_EX_MATRIX_PARAMETER = Pattern.compile("([^=]*)(?:=(.*))?");
    }

    public static ContentType extractRequestContentType(String str) throws ODataUnsupportedMediaTypeException {
        if (str == null || str.isEmpty()) {
            return ContentType.APPLICATION_OCTET_STREAM;
        }
        if (ContentType.isParseable(str)) {
            return ContentType.create(str);
        }
        throw new ODataUnsupportedMediaTypeException(ODataUnsupportedMediaTypeException.NOT_SUPPORTED_CONTENT_TYPE.addContent(str));
    }

    public static Map<String, String> extractQueryParameters(String str) {
        HashMap map = new HashMap();
        if (str != null && str.length() > 0) {
            Iterator it2 = Arrays.asList(str.split("\\&")).iterator();
            while (it2.hasNext()) {
                String strDecode = Decoder.decode((String) it2.next());
                int iIndexOf = strDecode.indexOf(Constants.compare);
                if (iIndexOf < 0) {
                    map.put(strDecode, "");
                } else {
                    map.put(strDecode.substring(0, iIndexOf), strDecode.substring(iIndexOf + 1));
                }
            }
        }
        return map;
    }

    public static Map<String, List<String>> extractAllQueryParameters(String str, String str2) {
        HashMap map = new HashMap();
        if (Boolean.parseBoolean(str2)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str2);
            map.put(ACCEPT_FORM_ENCODING, arrayList);
        }
        if (str != null && str.length() > 0) {
            Iterator it2 = Arrays.asList(str.split("\\&")).iterator();
            while (it2.hasNext()) {
                String strDecode = Decoder.decode((String) it2.next());
                int iIndexOf = strDecode.indexOf(Constants.compare);
                if (iIndexOf < 0) {
                    List linkedList = map.containsKey(strDecode) ? (List) map.get(strDecode) : new LinkedList();
                    map.put(strDecode, linkedList);
                    linkedList.add("");
                } else {
                    String strSubstring = strDecode.substring(0, iIndexOf);
                    List linkedList2 = map.containsKey(strSubstring) ? (List) map.get(strSubstring) : new LinkedList();
                    map.put(strSubstring, linkedList2);
                    linkedList2.add(strDecode.substring(iIndexOf + 1));
                }
            }
        }
        return map;
    }

    public static List<Locale> extractAcceptableLanguage(String str) {
        Locale locale;
        ArrayList arrayList = new ArrayList();
        TreeSet<Accept> acceptTree = getAcceptTree();
        if (str != null && !str.isEmpty()) {
            Iterator it2 = Arrays.asList(str.split(REG_EX_FIELD_VALUE_SEPARATOR)).iterator();
            while (it2.hasNext()) {
                Matcher matcher = REG_EX_ACCEPT_LANGUAGES_WITH_Q_FACTOR.matcher((String) it2.next());
                if (matcher.find()) {
                    acceptTree.add(new Accept(matcher.group(1), matcher.group(2) != null ? Double.parseDouble(matcher.group(2)) : 1.0d));
                }
            }
        }
        Iterator<Accept> it3 = acceptTree.iterator();
        while (it3.hasNext()) {
            String value = it3.next().getValue();
            int iIndexOf = value.indexOf("-");
            if (iIndexOf < 0) {
                locale = new Locale(value);
            } else {
                locale = new Locale(value.substring(0, iIndexOf), value.substring(iIndexOf + 1));
            }
            arrayList.add(locale);
        }
        return arrayList;
    }

    public static List<String> extractAcceptHeaders(String str) {
        TreeSet<Accept> acceptTree = getAcceptTree();
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            Iterator it2 = Arrays.asList(str.split(REG_EX_FIELD_VALUE_SEPARATOR)).iterator();
            while (it2.hasNext()) {
                Matcher matcher = REG_EX_ACCEPT_WITH_Q_FACTOR.matcher((String) it2.next());
                if (matcher.find()) {
                    acceptTree.add(new Accept(matcher.group(1), matcher.group(2) != null ? Double.parseDouble(matcher.group(2)) : 1.0d));
                }
            }
        }
        Iterator<Accept> it3 = acceptTree.iterator();
        while (it3.hasNext()) {
            arrayList.add(it3.next().getValue());
        }
        return arrayList;
    }

    public static Map<String, List<String>> extractHeaders(HttpServletRequest httpServletRequest) {
        HashMap map = new HashMap();
        Enumeration headerNames = httpServletRequest.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String str = (String) headerNames.nextElement();
            ArrayList arrayList = new ArrayList();
            Enumeration headers = httpServletRequest.getHeaders(str);
            while (headers.hasMoreElements()) {
                arrayList.add((String) headers.nextElement());
            }
            if (map.containsKey(str)) {
                ((List) map.get(str)).addAll(arrayList);
            } else {
                map.put(str, arrayList);
            }
        }
        return map;
    }

    public static PathInfo buildODataPathInfo(HttpServletRequest httpServletRequest, int i) throws ODataException {
        PathInfoImpl pathInfoImplSplitPath = splitPath(httpServletRequest, i);
        pathInfoImplSplitPath.setServiceRoot(buildBaseUri(httpServletRequest, pathInfoImplSplitPath.getPrecedingSegments()));
        pathInfoImplSplitPath.setRequestUri(buildRequestUri(httpServletRequest));
        return pathInfoImplSplitPath;
    }

    private static URI buildBaseUri(HttpServletRequest httpServletRequest, List<PathSegment> list) throws ODataException {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(httpServletRequest.getContextPath());
            sb.append(httpServletRequest.getServletPath());
            for (PathSegment pathSegment : list) {
                if (!"".equals(pathSegment.getPath()) && pathSegment.getPath().length() > 0) {
                    sb.append("/");
                    sb.append(pathSegment.getPath());
                }
                for (String str : pathSegment.getMatrixParameters().keySet()) {
                    List<String> list2 = pathSegment.getMatrixParameters().get(str);
                    String str2 = ";" + str + Constants.compare;
                    Iterator<String> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        str2 = str2 + Decoder.decode(it2.next()) + ",";
                    }
                    sb.append(str2.substring(0, str2.length() - 1));
                }
            }
            String string = sb.toString();
            if (!string.endsWith("/")) {
                string = string + "/";
            }
            return new URI(httpServletRequest.getScheme(), null, httpServletRequest.getServerName(), httpServletRequest.getServerPort(), string, null, null);
        } catch (URISyntaxException e) {
            throw new ODataException(e);
        }
    }

    private static URI buildRequestUri(HttpServletRequest httpServletRequest) {
        StringBuilder sb = new StringBuilder();
        sb.append(httpServletRequest.getRequestURL());
        String queryString = httpServletRequest.getQueryString();
        if (queryString != null) {
            sb.append("?");
            sb.append(queryString);
        }
        return URI.create(sb.toString());
    }

    private static PathInfoImpl splitPath(HttpServletRequest httpServletRequest, int i) throws ODataException {
        List<String> listAsList;
        List list;
        PathInfoImpl pathInfoImpl = new PathInfoImpl();
        String strExtractPathInfo = extractPathInfo(httpServletRequest);
        while (strExtractPathInfo.startsWith("/")) {
            strExtractPathInfo = strExtractPathInfo.substring(1);
        }
        if (strExtractPathInfo.isEmpty()) {
            listAsList = new ArrayList();
        } else {
            listAsList = Arrays.asList(strExtractPathInfo.split("/", -1));
        }
        if (i == 0) {
            list = Collections.EMPTY_LIST;
        } else {
            if (listAsList.size() < i) {
                throw new ODataBadRequestException(ODataBadRequestException.URLTOOSHORT);
            }
            List listSubList = listAsList.subList(0, i);
            listAsList = listAsList.subList(i, listAsList.size());
            list = listSubList;
        }
        pathInfoImpl.setPrecedingPathSegment(convertPathSegmentList(list));
        ArrayList arrayList = new ArrayList();
        for (String str : listAsList) {
            int iIndexOf = str.indexOf(";");
            if (iIndexOf < 0) {
                arrayList.add(new ODataPathSegmentImpl(str, null));
            } else {
                throw new ODataNotFoundException(ODataNotFoundException.MATRIX.addContent(extractMatrixParameter(str, iIndexOf).keySet(), str.substring(0, iIndexOf)));
            }
        }
        pathInfoImpl.setODataPathSegment(arrayList);
        return pathInfoImpl;
    }

    private static List<PathSegment> convertPathSegmentList(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            int iIndexOf = str.indexOf(";");
            if (iIndexOf == -1) {
                arrayList.add(new ODataPathSegmentImpl(Decoder.decode(str), null));
            } else {
                String strSubstring = str.substring(0, iIndexOf);
                arrayList.add(new ODataPathSegmentImpl(Decoder.decode(strSubstring), extractMatrixParameter(str, iIndexOf)));
            }
        }
        return arrayList;
    }

    private static Map<String, List<String>> extractMatrixParameter(String str, int i) {
        List<String> listAsList = Arrays.asList(str.substring(i + 1).split(";"));
        HashMap map = new HashMap();
        String strGroup = "";
        String strGroup2 = strGroup;
        for (String str2 : listAsList) {
            List listAsList2 = Arrays.asList("");
            Matcher matcher = REG_EX_MATRIX_PARAMETER.matcher(str2);
            if (matcher.find()) {
                strGroup2 = matcher.group(1);
                strGroup = matcher.group(2);
            }
            if (strGroup != null) {
                listAsList2 = Arrays.asList(strGroup.split(","));
            }
            map.put(strGroup2, listAsList2);
        }
        return map;
    }

    private static String extractPathInfo(HttpServletRequest httpServletRequest) {
        String requestURI = httpServletRequest.getRequestURI();
        if (requestURI.indexOf(httpServletRequest.getContextPath()) >= 0) {
            requestURI = requestURI.substring(httpServletRequest.getContextPath().length());
        }
        int iIndexOf = requestURI.indexOf(httpServletRequest.getServletPath());
        return iIndexOf >= 0 ? requestURI.substring(iIndexOf + httpServletRequest.getServletPath().length()) : requestURI;
    }

    private static TreeSet<Accept> getAcceptTree() {
        return new TreeSet<>(new Comparator<Accept>() { // from class: org.apache.olingo.odata2.core.servlet.RestUtil.1
            @Override // java.util.Comparator
            public int compare(Accept accept, Accept accept2) {
                return accept.getQuality() <= accept2.getQuality() ? 1 : -1;
            }
        });
    }

    private static class Accept {
        private double quality;
        private String value;

        public Accept(String str, double d) {
            this.value = str;
            this.quality = d;
        }

        public String getValue() {
            return this.value;
        }

        public double getQuality() {
            return this.quality;
        }
    }
}
