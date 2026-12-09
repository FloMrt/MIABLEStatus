package org.apache.olingo.odata2.core.rest.app;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import javax.ws.rs.Produces;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Application;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.ext.MessageBodyWriter;
import javax.ws.rs.ext.Provider;
import org.apache.olingo.odata2.api.commons.HttpContentType;
import org.apache.olingo.odata2.core.rest.ODataExceptionMapperImpl;
import org.apache.olingo.odata2.core.rest.ODataRootLocator;

/* JADX INFO: loaded from: classes5.dex */
public class ODataApplication extends Application {
    @Override // javax.ws.rs.core.Application
    public Set<Class<?>> getClasses() {
        HashSet hashSet = new HashSet();
        hashSet.add(ODataRootLocator.class);
        hashSet.add(ODataExceptionMapperImpl.class);
        hashSet.add(MyProvider.class);
        return hashSet;
    }

    @Override // javax.ws.rs.core.Application
    public Set<Object> getSingletons() {
        return Collections.EMPTY_SET;
    }

    @Produces({"generic/value", HttpContentType.MULTIPART_MIXED})
    @Provider
    public static class MyProvider implements MessageBodyWriter<String> {
        @Override // javax.ws.rs.ext.MessageBodyWriter
        public /* bridge */ /* synthetic */ long getSize(String str, Class cls, Type type, Annotation[] annotationArr, MediaType mediaType) {
            return getSize2(str, (Class<?>) cls, type, annotationArr, mediaType);
        }

        @Override // javax.ws.rs.ext.MessageBodyWriter
        public /* bridge */ /* synthetic */ void writeTo(String str, Class cls, Type type, Annotation[] annotationArr, MediaType mediaType, MultivaluedMap multivaluedMap, OutputStream outputStream) throws WebApplicationException, IOException {
            writeTo2(str, (Class<?>) cls, type, annotationArr, mediaType, (MultivaluedMap<String, Object>) multivaluedMap, outputStream);
        }

        @Override // javax.ws.rs.ext.MessageBodyWriter
        public boolean isWriteable(Class<?> cls, Type type, Annotation[] annotationArr, MediaType mediaType) {
            return cls == String.class;
        }

        /* JADX INFO: renamed from: getSize, reason: avoid collision after fix types in other method */
        public long getSize2(String str, Class<?> cls, Type type, Annotation[] annotationArr, MediaType mediaType) {
            return str.length();
        }

        /* JADX INFO: renamed from: writeTo, reason: avoid collision after fix types in other method */
        public void writeTo2(String str, Class<?> cls, Type type, Annotation[] annotationArr, MediaType mediaType, MultivaluedMap<String, Object> multivaluedMap, OutputStream outputStream) throws WebApplicationException, IOException {
            outputStream.write((str).getBytes("UTF-8"));
            outputStream.flush();
        }
    }
}
