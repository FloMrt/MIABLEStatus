package javax.ws.rs.container;

import java.io.InputStream;
import java.net.URI;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.ws.rs.core.Cookie;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Request;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.core.UriInfo;

/* JADX INFO: loaded from: classes3.dex */
public interface ContainerRequestContext {
    void abortWith(Response response);

    List<Locale> getAcceptableLanguages();

    List<MediaType> getAcceptableMediaTypes();

    Map<String, Cookie> getCookies();

    Date getDate();

    InputStream getEntityStream();

    String getHeaderString(String str);

    MultivaluedMap<String, String> getHeaders();

    Locale getLanguage();

    int getLength();

    MediaType getMediaType();

    String getMethod();

    Object getProperty(String str);

    Enumeration<String> getPropertyNames();

    Request getRequest();

    SecurityContext getSecurityContext();

    UriInfo getUriInfo();

    boolean hasEntity();

    void removeProperty(String str);

    void setEntityStream(InputStream inputStream);

    void setMethod(String str) throws IllegalStateException;

    void setProperty(String str, Object obj);

    void setRequestUri(URI uri) throws IllegalStateException;

    void setRequestUri(URI uri, URI uri2) throws IllegalStateException;

    void setSecurityContext(SecurityContext securityContext);
}
