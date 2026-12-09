package javax.ws.rs.core;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.ext.RuntimeDelegate;
import javax.xml.bind.annotation.XmlAnyAttribute;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.adapters.XmlAdapter;
import javax.xml.namespace.QName;

/* JADX INFO: loaded from: classes5.dex */
public final class Link {
    public static final String REL = "rel";
    public static final String TITLE = "title";
    public static final String TYPE = "type";
    private static final RuntimeDelegate.HeaderDelegate<Link> delegate = RuntimeDelegate.getInstance().createHeaderDelegate(Link.class);
    private Map<String, String> map = new HashMap();
    private URI uri;

    public URI getUri() {
        return this.uri;
    }

    public UriBuilder getUriBuilder() {
        return UriBuilder.fromUri(this.uri);
    }

    public String getRel() {
        return this.map.get("rel");
    }

    public String getTitle() {
        return this.map.get("title");
    }

    public String getType() {
        return this.map.get("type");
    }

    public Map<String, String> getParams() {
        return new HashMap(this.map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Link) {
            Link link = (Link) obj;
            if (this.uri.equals(link.uri) && this.map.equals(link.map)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        URI uri = this.uri;
        int iHashCode = (267 + (uri != null ? uri.hashCode() : 0)) * 89;
        Map<String, String> map = this.map;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return delegate.toString(this);
    }

    public static Link valueOf(String str) throws IllegalArgumentException {
        return delegate.fromString(str);
    }

    public static Builder fromUri(URI uri) throws IllegalArgumentException {
        Builder builder = new Builder();
        builder.uri(uri);
        return builder;
    }

    public static Builder fromUri(String str) throws IllegalArgumentException {
        Builder builder = new Builder();
        builder.uri(str);
        return builder;
    }

    public static Builder fromLink(Link link) {
        Builder builder = new Builder();
        builder.uri(link.uri);
        builder.link.map = new HashMap(link.map);
        return builder;
    }

    public static Builder fromResourceMethod(Class<?> cls, String str) throws IllegalArgumentException {
        return fromResourceMethod(cls, str, str);
    }

    public static Builder fromResourceMethod(Class<?> cls, String str, String str2) throws IllegalArgumentException {
        if (cls == null || str == null || str2 == null) {
            throw new IllegalArgumentException("All parameters must be non-null");
        }
        Builder builderFromUri = fromUri(UriBuilder.fromResource(cls).build(new Object[0]));
        builderFromUri.rel(str2);
        for (Method method : cls.getMethods()) {
            if (method.getName().equals(str)) {
                if (((Path) method.getAnnotation(Path.class)) != null) {
                    builderFromUri.path(method);
                }
                Produces produces = (Produces) method.getAnnotation(Produces.class);
                if (produces != null) {
                    String[] strArrValue = produces.value();
                    if (strArrValue.length > 0) {
                        builderFromUri.type(strArrValue[0]);
                    }
                }
                return builderFromUri;
            }
        }
        throw new IllegalArgumentException("Method '" + str + "' not found in class '" + cls.getName() + Constants.QUOTES);
    }

    public static class Builder {
        private Link link = new Link();
        private UriBuilder uriBuilder;

        public Builder uri(URI uri) {
            this.uriBuilder = UriBuilder.fromUri(uri);
            return this;
        }

        public Builder uri(String str) throws IllegalArgumentException {
            this.uriBuilder = UriBuilder.fromUri(str);
            return this;
        }

        public Builder rel(String str) {
            param("rel", str);
            return this;
        }

        public Builder title(String str) {
            param("title", str);
            return this;
        }

        public Builder type(String str) {
            param("type", str);
            return this;
        }

        public Builder param(String str, String str2) throws IllegalArgumentException {
            if (str != null && str2 != null) {
                this.link.map.put(str, str2);
                return this;
            }
            throw new IllegalArgumentException("Link parameter name or value is null");
        }

        public Link build() {
            this.link.uri = this.uriBuilder.build(new Object[0]);
            return this.link;
        }

        public Link build(Object... objArr) throws UriBuilderException {
            this.link.uri = this.uriBuilder.build(objArr);
            return this.link;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Builder path(Method method) {
            this.uriBuilder.path(method);
            return this;
        }
    }

    public static class JaxbLink {
        private Map<QName, Object> params;
        private URI uri;

        public JaxbLink() {
        }

        public JaxbLink(URI uri) {
            this.uri = uri;
        }

        public JaxbLink(URI uri, Map<QName, Object> map) {
            this.uri = uri;
            this.params = map;
        }

        @XmlAttribute(name = "href")
        public URI getUri() {
            return this.uri;
        }

        @XmlAnyAttribute
        public Map<QName, Object> getParams() {
            if (this.params == null) {
                this.params = new HashMap();
            }
            return this.params;
        }
    }

    public static class JaxbAdapter extends XmlAdapter<JaxbLink, Link> {
        public Link unmarshal(JaxbLink jaxbLink) throws Exception {
            Builder builderFromUri = Link.fromUri(jaxbLink.getUri());
            for (Map.Entry<QName, Object> entry : jaxbLink.getParams().entrySet()) {
                builderFromUri.param(entry.getKey().getLocalPart(), entry.getValue().toString());
            }
            return builderFromUri.build();
        }

        public JaxbLink marshal(Link link) throws Exception {
            JaxbLink jaxbLink = new JaxbLink(link.getUri());
            for (Map.Entry<String, String> entry : link.getParams().entrySet()) {
                jaxbLink.getParams().put(new QName("", entry.getKey()), entry.getValue());
            }
            return jaxbLink;
        }
    }
}
