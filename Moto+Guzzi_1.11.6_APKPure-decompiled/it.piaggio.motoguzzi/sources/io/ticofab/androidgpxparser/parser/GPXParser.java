package io.ticofab.androidgpxparser.parser;

import android.util.Xml;
import io.ticofab.androidgpxparser.parser.domain.Author;
import io.ticofab.androidgpxparser.parser.domain.Bounds;
import io.ticofab.androidgpxparser.parser.domain.Copyright;
import io.ticofab.androidgpxparser.parser.domain.Email;
import io.ticofab.androidgpxparser.parser.domain.Extensions;
import io.ticofab.androidgpxparser.parser.domain.Gpx;
import io.ticofab.androidgpxparser.parser.domain.Link;
import io.ticofab.androidgpxparser.parser.domain.Metadata;
import io.ticofab.androidgpxparser.parser.domain.Point;
import io.ticofab.androidgpxparser.parser.domain.Route;
import io.ticofab.androidgpxparser.parser.domain.RoutePoint;
import io.ticofab.androidgpxparser.parser.domain.Track;
import io.ticofab.androidgpxparser.parser.domain.TrackPoint;
import io.ticofab.androidgpxparser.parser.domain.TrackSegment;
import io.ticofab.androidgpxparser.parser.domain.WayPoint;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import org.joda.time.DateTime;
import org.joda.time.format.ISODateTimeFormat;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public class GPXParser {
    private static final String TAG_AUTHOR = "author";
    private static final String TAG_BOUNDS = "bounds";
    private static final String TAG_CMT = "cmt";
    private static final String TAG_COPYRIGHT = "copyright";
    private static final String TAG_CREATOR = "creator";
    private static final String TAG_DESC = "desc";
    private static final String TAG_DOMAIN = "domain";
    private static final String TAG_ELEVATION = "ele";
    private static final String TAG_EMAIL = "email";
    private static final String TAG_EXTENSIONS = "extensions";
    private static final String TAG_GPX = "gpx";
    private static final String TAG_HREF = "href";
    private static final String TAG_ID = "id";
    private static final String TAG_KEYWORDS = "keywords";
    private static final String TAG_LAT = "lat";
    private static final String TAG_LICENSE = "license";
    private static final String TAG_LINK = "link";
    private static final String TAG_LON = "lon";
    private static final String TAG_MAX_LAT = "maxlat";
    private static final String TAG_MAX_LON = "maxlon";
    private static final String TAG_METADATA = "metadata";
    private static final String TAG_MIN_LAT = "minlat";
    private static final String TAG_MIN_LON = "minlon";
    private static final String TAG_NAME = "name";
    private static final String TAG_NUMBER = "number";
    private static final String TAG_ROUTE = "rte";
    private static final String TAG_ROUTE_POINT = "rtept";
    private static final String TAG_SEGMENT = "trkseg";
    private static final String TAG_SPEED = "speed";
    private static final String TAG_SRC = "src";
    private static final String TAG_SYM = "sym";
    private static final String TAG_TEXT = "text";
    private static final String TAG_TIME = "time";
    private static final String TAG_TRACK = "trk";
    private static final String TAG_TRACK_POINT = "trkpt";
    private static final String TAG_TYPE = "type";
    private static final String TAG_VERSION = "version";
    private static final String TAG_WAY_POINT = "wpt";
    private static final String TAG_YEAR = "year";
    private static final String namespace = null;

    private boolean loopMustContinue(int i) {
        return (i == 3 || i == 1) ? false : true;
    }

    public Gpx parse(InputStream inputStream) throws XmlPullParserException, IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            xmlPullParserNewPullParser.setInput(inputStream, null);
            xmlPullParserNewPullParser.nextTag();
            return readGpx(xmlPullParserNewPullParser);
        } finally {
            inputStream.close();
        }
    }

    private Gpx readGpx(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String str = namespace;
        xmlPullParser.require(2, str, TAG_GPX);
        Gpx.Builder builder = new Gpx.Builder();
        builder.setVersion(xmlPullParser.getAttributeValue(str, "version"));
        builder.setCreator(xmlPullParser.getAttributeValue(str, TAG_CREATOR));
        while (true) {
            if (loopMustContinue(xmlPullParser.next())) {
                if (xmlPullParser.getEventType() == 2) {
                    String name = xmlPullParser.getName();
                    name.hashCode();
                    switch (name) {
                        case "metadata":
                            builder.setMetadata(readMetadata(xmlPullParser));
                            break;
                        case "rte":
                            arrayList3.add(readRoute(xmlPullParser));
                            break;
                        case "trk":
                            arrayList2.add(readTrack(xmlPullParser));
                            break;
                        case "wpt":
                            arrayList.add(readWayPoint(xmlPullParser));
                            break;
                        default:
                            skip(xmlPullParser);
                            break;
                    }
                }
            } else {
                xmlPullParser.require(3, namespace, TAG_GPX);
                return builder.setWayPoints(arrayList).setRoutes(arrayList3).setTracks(arrayList2).build();
            }
        }
    }

    private Track readTrack(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        Track.Builder builder = new Track.Builder();
        ArrayList arrayList = new ArrayList();
        xmlPullParser.require(2, namespace, TAG_TRACK);
        while (true) {
            if (loopMustContinue(xmlPullParser.next())) {
                if (xmlPullParser.getEventType() == 2) {
                    String name = xmlPullParser.getName();
                    name.hashCode();
                    switch (name) {
                        case "number":
                            builder.setTrackNumber(readNumber(xmlPullParser));
                            break;
                        case "trkseg":
                            arrayList.add(readSegment(xmlPullParser));
                            break;
                        case "cmt":
                            builder.setTrackCmt(readCmt(xmlPullParser));
                            break;
                        case "src":
                            builder.setTrackSrc(readString(xmlPullParser, "src"));
                            break;
                        case "desc":
                            builder.setTrackDesc(readDesc(xmlPullParser));
                            break;
                        case "link":
                            builder.setTrackLink(readLink(xmlPullParser));
                            break;
                        case "name":
                            builder.setTrackName(readName(xmlPullParser));
                            break;
                        case "type":
                            builder.setTrackType(readString(xmlPullParser, "type"));
                            break;
                        default:
                            skip(xmlPullParser);
                            break;
                    }
                }
            } else {
                xmlPullParser.require(3, namespace, TAG_TRACK);
                return builder.setTrackSegments(arrayList).build();
            }
        }
    }

    private Link readLink(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str = namespace;
        xmlPullParser.require(2, str, "link");
        Link.Builder builder = new Link.Builder();
        builder.setLinkHref(xmlPullParser.getAttributeValue(str, "href"));
        while (loopMustContinue(xmlPullParser.next())) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                if (name.equals("text")) {
                    builder.setLinkText(readString(xmlPullParser, "text"));
                } else if (name.equals("type")) {
                    builder.setLinkType(readString(xmlPullParser, "type"));
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, namespace, "link");
        return builder.build();
    }

    private Bounds readBounds(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str = namespace;
        xmlPullParser.require(2, str, TAG_BOUNDS);
        Bounds boundsBuild = new Bounds.Builder().setMinLat(Double.valueOf(xmlPullParser.getAttributeValue(str, TAG_MIN_LAT))).setMinLon(Double.valueOf(xmlPullParser.getAttributeValue(str, TAG_MIN_LON))).setMaxLat(Double.valueOf(xmlPullParser.getAttributeValue(str, TAG_MAX_LAT))).setMaxLon(Double.valueOf(xmlPullParser.getAttributeValue(str, TAG_MAX_LON))).build();
        xmlPullParser.nextTag();
        xmlPullParser.require(3, str, TAG_BOUNDS);
        return boundsBuild;
    }

    private TrackSegment readSegment(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        xmlPullParser.require(2, namespace, TAG_SEGMENT);
        while (loopMustContinue(xmlPullParser.next())) {
            if (xmlPullParser.getEventType() == 2) {
                if (TAG_TRACK_POINT.equals(xmlPullParser.getName())) {
                    arrayList.add(readTrackPoint(xmlPullParser));
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, namespace, TAG_SEGMENT);
        return new TrackSegment.Builder().setTrackPoints(arrayList).build();
    }

    private Route readRoute(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        xmlPullParser.require(2, namespace, TAG_ROUTE);
        Route.Builder builder = new Route.Builder();
        while (true) {
            if (loopMustContinue(xmlPullParser.next())) {
                if (xmlPullParser.getEventType() == 2) {
                    String name = xmlPullParser.getName();
                    name.hashCode();
                    switch (name) {
                        case "number":
                            builder.setRouteNumber(readNumber(xmlPullParser));
                            break;
                        case "cmt":
                            builder.setRouteCmt(readCmt(xmlPullParser));
                            break;
                        case "src":
                            builder.setRouteSrc(readString(xmlPullParser, "src"));
                            break;
                        case "desc":
                            builder.setRouteDesc(readDesc(xmlPullParser));
                            break;
                        case "link":
                            builder.setRouteLink(readLink(xmlPullParser));
                            break;
                        case "name":
                            builder.setRouteName(readName(xmlPullParser));
                            break;
                        case "type":
                            builder.setRouteType(readString(xmlPullParser, "type"));
                            break;
                        case "rtept":
                            arrayList.add(readRoutePoint(xmlPullParser));
                            break;
                        default:
                            skip(xmlPullParser);
                            break;
                    }
                }
            } else {
                xmlPullParser.require(3, namespace, TAG_ROUTE);
                return builder.setRoutePoints(arrayList).build();
            }
        }
    }

    private Point readPoint(Point.Builder builder, XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String str2 = namespace;
        xmlPullParser.require(2, str2, str);
        builder.setLatitude(Double.valueOf(xmlPullParser.getAttributeValue(str2, TAG_LAT)));
        builder.setLongitude(Double.valueOf(xmlPullParser.getAttributeValue(str2, TAG_LON)));
        while (true) {
            if (loopMustContinue(xmlPullParser.next())) {
                if (xmlPullParser.getEventType() == 2) {
                    String name = xmlPullParser.getName();
                    name.hashCode();
                    switch (name) {
                        case "extensions":
                            builder.setExtensions(readExtensions(xmlPullParser));
                            break;
                        case "cmt":
                            builder.setCmt(readCmt(xmlPullParser));
                            break;
                        case "ele":
                            builder.setElevation(readElevation(xmlPullParser));
                            break;
                        case "sym":
                            builder.setSym(readSym(xmlPullParser));
                            break;
                        case "desc":
                            builder.setDesc(readDesc(xmlPullParser));
                            break;
                        case "name":
                            builder.setName(readName(xmlPullParser));
                            break;
                        case "time":
                            builder.setTime(readTime(xmlPullParser));
                            break;
                        case "type":
                            builder.setType(readType(xmlPullParser));
                            break;
                        default:
                            skip(xmlPullParser);
                            break;
                    }
                }
            } else {
                xmlPullParser.require(3, namespace, str);
                return builder.build();
            }
        }
    }

    private Metadata readMetadata(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        Metadata.Builder builder = new Metadata.Builder();
        xmlPullParser.require(2, namespace, TAG_METADATA);
        while (loopMustContinue(xmlPullParser.next())) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                switch (name.hashCode()) {
                    case -1809421292:
                        name.equals(TAG_EXTENSIONS);
                        skip(xmlPullParser);
                        break;
                    case -1406328437:
                        if (!name.equals("author")) {
                            skip(xmlPullParser);
                        } else {
                            builder.setAuthor(readAuthor(xmlPullParser));
                        }
                        break;
                    case -1383205195:
                        if (!name.equals(TAG_BOUNDS)) {
                            skip(xmlPullParser);
                        } else {
                            builder.setBounds(readBounds(xmlPullParser));
                        }
                        break;
                    case 3079825:
                        if (!name.equals(TAG_DESC)) {
                            skip(xmlPullParser);
                        } else {
                            builder.setDesc(readDesc(xmlPullParser));
                        }
                        break;
                    case 3321850:
                        if (!name.equals("link")) {
                            skip(xmlPullParser);
                        } else {
                            builder.setLink(readLink(xmlPullParser));
                        }
                        break;
                    case 3373707:
                        if (!name.equals("name")) {
                            skip(xmlPullParser);
                        } else {
                            builder.setName(readName(xmlPullParser));
                        }
                        break;
                    case 3560141:
                        if (!name.equals("time")) {
                            skip(xmlPullParser);
                        } else {
                            builder.setTime(readTime(xmlPullParser));
                        }
                        break;
                    case 523149226:
                        if (!name.equals(TAG_KEYWORDS)) {
                            skip(xmlPullParser);
                        } else {
                            builder.setKeywords(readString(xmlPullParser, TAG_KEYWORDS));
                        }
                        break;
                    case 1522889671:
                        if (!name.equals(TAG_COPYRIGHT)) {
                            skip(xmlPullParser);
                        } else {
                            builder.setCopyright(readCopyright(xmlPullParser));
                        }
                        break;
                    default:
                        skip(xmlPullParser);
                        break;
                }
            }
        }
        xmlPullParser.require(3, namespace, TAG_METADATA);
        return builder.build();
    }

    private Author readAuthor(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        Author.Builder builder = new Author.Builder();
        xmlPullParser.require(2, namespace, "author");
        while (loopMustContinue(xmlPullParser.next())) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                switch (name) {
                    case "link":
                        builder.setLink(readLink(xmlPullParser));
                        break;
                    case "name":
                        builder.setName(readString(xmlPullParser, "name"));
                        break;
                    case "email":
                        builder.setEmail(readEmail(xmlPullParser));
                        break;
                    default:
                        skip(xmlPullParser);
                        break;
                }
            }
        }
        xmlPullParser.require(3, namespace, "author");
        return builder.build();
    }

    private Email readEmail(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str = namespace;
        xmlPullParser.require(2, str, "email");
        Email.Builder builder = new Email.Builder();
        builder.setId(xmlPullParser.getAttributeValue(str, "id"));
        builder.setDomain(xmlPullParser.getAttributeValue(str, TAG_DOMAIN));
        xmlPullParser.next();
        xmlPullParser.require(3, str, "email");
        return builder.build();
    }

    private Copyright readCopyright(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str = namespace;
        xmlPullParser.require(2, str, TAG_COPYRIGHT);
        Copyright.Builder builder = new Copyright.Builder();
        builder.setAuthor(xmlPullParser.getAttributeValue(str, "author"));
        while (loopMustContinue(xmlPullParser.next())) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                if (name.equals(TAG_YEAR)) {
                    builder.setYear(readYear(xmlPullParser));
                } else if (name.equals(TAG_LICENSE)) {
                    builder.setLicense(readString(xmlPullParser, TAG_LICENSE));
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, namespace, TAG_COPYRIGHT);
        return builder.build();
    }

    private WayPoint readWayPoint(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return (WayPoint) readPoint(new WayPoint.Builder(), xmlPullParser, TAG_WAY_POINT);
    }

    private TrackPoint readTrackPoint(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return (TrackPoint) readPoint(new TrackPoint.Builder(), xmlPullParser, TAG_TRACK_POINT);
    }

    private RoutePoint readRoutePoint(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return (RoutePoint) readPoint(new RoutePoint.Builder(), xmlPullParser, TAG_ROUTE_POINT);
    }

    private String readName(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return readString(xmlPullParser, "name");
    }

    private String readDesc(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return readString(xmlPullParser, TAG_DESC);
    }

    private String readType(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return readString(xmlPullParser, "type");
    }

    private String readCmt(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return readString(xmlPullParser, TAG_CMT);
    }

    private String readString(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String str2 = namespace;
        xmlPullParser.require(2, str2, str);
        String text = readText(xmlPullParser);
        xmlPullParser.require(3, str2, str);
        return text;
    }

    private Double readElevation(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str = namespace;
        xmlPullParser.require(2, str, TAG_ELEVATION);
        Double dValueOf = Double.valueOf(readText(xmlPullParser));
        xmlPullParser.require(3, str, TAG_ELEVATION);
        return dValueOf;
    }

    private DateTime readTime(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str = namespace;
        xmlPullParser.require(2, str, "time");
        DateTime dateTime = ISODateTimeFormat.dateTimeParser().parseDateTime(readText(xmlPullParser));
        xmlPullParser.require(3, str, "time");
        return dateTime;
    }

    private String readSym(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str = namespace;
        xmlPullParser.require(2, str, TAG_SYM);
        String text = readText(xmlPullParser);
        xmlPullParser.require(3, str, TAG_SYM);
        return text;
    }

    private String readText(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.next() == 4) {
            String text = xmlPullParser.getText();
            xmlPullParser.nextTag();
            return text;
        }
        return "";
    }

    private Integer readNumber(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException, NumberFormatException {
        String str = namespace;
        xmlPullParser.require(2, str, TAG_NUMBER);
        Integer numValueOf = Integer.valueOf(readText(xmlPullParser));
        xmlPullParser.require(3, str, TAG_NUMBER);
        return numValueOf;
    }

    private Double readSpeed(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        double d;
        xmlPullParser.require(2, namespace, TAG_SPEED);
        try {
            d = Double.parseDouble(readText(xmlPullParser));
        } catch (NumberFormatException unused) {
            d = 0.0d;
        }
        xmlPullParser.require(3, namespace, TAG_SPEED);
        return Double.valueOf(d);
    }

    private Integer readYear(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException, NumberFormatException {
        String str = namespace;
        xmlPullParser.require(2, str, TAG_YEAR);
        String text = readText(xmlPullParser);
        int iIndexOf = text.indexOf(43);
        if (iIndexOf == -1) {
            iIndexOf = text.indexOf(45);
        }
        if (iIndexOf != -1) {
            text = text.substring(0, iIndexOf);
        }
        Integer numValueOf = Integer.valueOf(text);
        xmlPullParser.require(3, str, TAG_YEAR);
        return numValueOf;
    }

    private Extensions readExtensions(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        Extensions.Builder builder = new Extensions.Builder();
        xmlPullParser.require(2, namespace, TAG_EXTENSIONS);
        while (loopMustContinue(xmlPullParser.next())) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                if (name.equals(TAG_SPEED)) {
                    builder.setSpeed(readSpeed(xmlPullParser));
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, namespace, TAG_EXTENSIONS);
        return builder.build();
    }

    private void skip(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i = 1;
        while (i != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }
}
