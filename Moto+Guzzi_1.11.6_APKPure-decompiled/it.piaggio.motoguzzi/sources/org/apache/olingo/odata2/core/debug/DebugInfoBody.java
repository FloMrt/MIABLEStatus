package org.apache.olingo.odata2.core.debug;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.olingo.odata2.api.commons.HttpContentType;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.core.commons.XmlHelper;
import org.apache.olingo.odata2.core.ep.BasicEntityProvider;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;

/* JADX INFO: loaded from: classes5.dex */
public class DebugInfoBody implements DebugInfo {
    private final boolean isImage;
    private final boolean isJson;
    private final boolean isText;
    private final boolean isXml;
    private final ODataResponse response;
    private final String serviceRoot;

    public DebugInfoBody(ODataResponse oDataResponse, String str) {
        this.response = oDataResponse;
        this.serviceRoot = str;
        String contentHeader = oDataResponse.getContentHeader();
        boolean zContains = contentHeader.contains(Edm.PREFIX_XML);
        this.isXml = zContains;
        boolean z = !zContains && contentHeader.startsWith("application/json");
        this.isJson = z;
        boolean z2 = zContains || z || contentHeader.startsWith("text/") || contentHeader.startsWith(HttpContentType.APPLICATION_HTTP) || contentHeader.startsWith(HttpContentType.MULTIPART_MIXED);
        this.isText = z2;
        this.isImage = !z2 && contentHeader.startsWith("image/");
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public String getName() {
        return "Body";
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public void appendJson(JsonStreamWriter jsonStreamWriter) throws IOException {
        if (this.isJson) {
            jsonStreamWriter.unquotedValue(getContentString());
        } else if (this.isText) {
            jsonStreamWriter.stringValue(getContentString());
        } else {
            jsonStreamWriter.stringValueRaw(getContentString());
        }
    }

    private String getContentString() {
        if (this.response.getEntity() instanceof String) {
            return (String) this.response.getEntity();
        }
        if (this.response.getEntity() instanceof InputStream) {
            InputStream inputStream = (InputStream) this.response.getEntity();
            try {
                if (this.isText) {
                    return new BasicEntityProvider().readText(inputStream);
                }
                return Base64.encodeBase64String(new BasicEntityProvider().readBinary(inputStream));
            } catch (EntityProviderException unused) {
                return null;
            }
        }
        throw new ClassCastException("Unsupported content entity class: " + this.response.getEntity().getClass().getName());
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public void appendHtml(Writer writer) throws IOException {
        String str;
        String strAddLinks;
        String contentString = getContentString();
        if (this.isImage) {
            writer.append("<img src=\"data:").append((CharSequence) this.response.getContentHeader()).append(";base64,").append((CharSequence) contentString).append("\" />\n");
            return;
        }
        Writer writerAppend = writer.append("<pre class=\"code");
        if (this.isXml) {
            str = " xml";
        } else {
            str = this.isJson ? " json" : "";
        }
        Writer writerAppend2 = writerAppend.append((CharSequence) str).append("\">\n");
        boolean z = this.isXml;
        if (z || this.isJson) {
            strAddLinks = addLinks(ODataDebugResponseWrapper.escapeHtml(z ? formatXml(contentString) : formatJson(contentString)), this.isXml);
        } else {
            strAddLinks = ODataDebugResponseWrapper.escapeHtml(contentString);
        }
        writerAppend2.append((CharSequence) strAddLinks).append("</pre>\n");
    }

    private String formatXml(String str) throws IOException {
        try {
            Transformer transformerNewTransformer = XmlHelper.getTransformerFactory().newTransformer();
            transformerNewTransformer.setOutputProperty("indent", BooleanUtils.YES);
            transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", ExifInterface.GPS_MEASUREMENT_2D);
            StreamResult streamResult = new StreamResult(new StringWriter());
            transformerNewTransformer.transform(new StreamSource(new StringReader(str)), streamResult);
            return streamResult.getWriter().toString();
        } catch (TransformerException unused) {
            return str;
        }
    }

    private String formatJson(String str) {
        return new GsonBuilder().disableHtmlEscaping().setPrettyPrinting().create().toJson(new JsonParser().parse(str));
    }

    private String addLinks(String str, boolean z) {
        StringBuilder sb = new StringBuilder(Constants.INITIALIZER);
        sb.append(z ? "(?:href|src|base)=" : "\"(?:uri|media_src|edit_media|__next)\":\\p{Space}*");
        sb.append("\")(.+?)\"");
        String string = sb.toString();
        if (z) {
            str = str.replaceAll("(xmlns(?::\\p{Alnum}+)?=\")(.+?)\"", "$1<span class=\"ns\">$2</span>\"");
        }
        return str.replaceAll(string, "$1<a href=\"" + this.serviceRoot + "$2?odata-debug=html\">$2</a>\"").replaceAll("(<a href=\"" + Pattern.quote(this.serviceRoot) + ')' + Pattern.quote(this.serviceRoot), "$1").replaceAll("<a href=\"(.+?)\\?(.+?)\\?odata-debug=html", "<a href=\"$1?$2&amp;odata-debug=html").replaceAll("&amp;amp;", "&amp;");
    }
}
