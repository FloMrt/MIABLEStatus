package org.apache.olingo.odata2.core.batch;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.olingo.odata2.api.batch.BatchException;
import org.apache.olingo.odata2.api.exception.MessageReference;

/* JADX INFO: loaded from: classes5.dex */
public class AcceptParser {
    private static final String ALL = "*";
    private static final String BAD_REQUEST = "400";
    private static final double QUALITY_PARAM_FACTOR = 0.001d;
    private static final Pattern REG_EX_ACCEPT;
    private static final Pattern REG_EX_ACCEPT_LANGUAGES;
    private static final Pattern REG_EX_ACCEPT_LANGUAGES_WITH_Q_FACTOR;
    private static final Pattern REG_EX_ACCEPT_WITH_Q_FACTOR;
    private static final String REG_EX_OPTIONAL_WHITESPACE = "\\s?";
    private static final String REG_EX_QUALITY_FACTOR = "q=((?:1\\.0{0,3})|(?:0\\.[0-9]{0,2}[1-9]))";
    private List<String> acceptHeaderValues = new ArrayList();
    private List<String> acceptLanguageHeaderValues = new ArrayList();

    static {
        Pattern patternCompile = Pattern.compile("([a-z\\*]+/[a-z0-9\\+\\*\\-=;\\s]+)");
        REG_EX_ACCEPT = patternCompile;
        REG_EX_ACCEPT_WITH_Q_FACTOR = Pattern.compile(patternCompile + "(?:;\\s?q=((?:1\\.0{0,3})|(?:0\\.[0-9]{0,2}[1-9])))?");
        Pattern patternCompile2 = Pattern.compile("((?:(?:[a-zA-Z]{1,8})(?:-[a-zA-Z0-9]{1,8}){0,})|(?:\\*))");
        REG_EX_ACCEPT_LANGUAGES = patternCompile2;
        REG_EX_ACCEPT_LANGUAGES_WITH_Q_FACTOR = Pattern.compile(patternCompile2 + "(?:;\\s?q=((?:1\\.0{0,3})|(?:0\\.[0-9]{0,2}[1-9])))?");
    }

    public List<String> parseAcceptHeaders() throws BatchException {
        return parseQualifiedHeader(this.acceptHeaderValues, REG_EX_ACCEPT_WITH_Q_FACTOR, BatchException.INVALID_ACCEPT_HEADER);
    }

    public List<String> parseAcceptableLanguages() throws BatchException {
        return parseQualifiedHeader(this.acceptLanguageHeaderValues, REG_EX_ACCEPT_LANGUAGES_WITH_Q_FACTOR, BatchException.INVALID_ACCEPT_LANGUAGE_HEADER);
    }

    private List<String> parseQualifiedHeader(List<String> list, Pattern pattern, MessageReference messageReference) throws BatchException {
        TreeSet<Accept> treeSet = new TreeSet();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            for (String str : it2.next().split(",")) {
                Matcher matcher = pattern.matcher(str.trim());
                if (matcher.matches() && matcher.groupCount() == 2) {
                    treeSet.add(getQualifiedHeader(matcher));
                } else {
                    throw new BatchException(messageReference.addContent(str), "400");
                }
            }
        }
        for (Accept accept : treeSet) {
            if (!arrayList.contains(accept.getValue())) {
                arrayList.add(accept.getValue());
            }
        }
        return arrayList;
    }

    private Accept getQualifiedHeader(Matcher matcher) {
        String strGroup = matcher.group(1);
        return new Accept().setQuality(getQualityFactor(strGroup, matcher.group(2) != null ? Double.parseDouble(matcher.group(2)) : 1.0d)).setValue(strGroup);
    }

    private double getQualityFactor(String str, double d) {
        double d2;
        String[] strArrSplit = str.split("(?=[^;]+);");
        String[] strArrSplit2 = strArrSplit[0].split("/");
        double d3 = 0.0d;
        if (strArrSplit2.length == 2) {
            String str2 = strArrSplit2[0];
            String str3 = strArrSplit2[1];
            double d4 = !"*".equals(str2) ? 0.001d : 0.0d;
            d2 = !"*".equals(str3) ? 0.001d : 0.0d;
            d3 = d4;
        } else {
            d2 = 0.0d;
        }
        return d + (((double) (strArrSplit.length == 2 ? strArrSplit[1].split(";\\s?").length : 0)) * QUALITY_PARAM_FACTOR) + d3 + d2;
    }

    public void addAcceptHeaderValue(String str) {
        this.acceptHeaderValues.add(str);
    }

    public void addAcceptLanguageHeaderValue(String str) {
        this.acceptLanguageHeaderValues.add(str);
    }

    private static class Accept implements Comparable<Accept> {
        private double quality;
        private String value;

        private Accept() {
        }

        public String getValue() {
            return this.value;
        }

        public Accept setValue(String str) {
            this.value = str;
            return this;
        }

        public Accept setQuality(double d) {
            this.quality = d;
            return this;
        }

        @Override // java.lang.Comparable
        public int compareTo(Accept accept) {
            return this.quality <= accept.quality ? 1 : -1;
        }
    }
}
