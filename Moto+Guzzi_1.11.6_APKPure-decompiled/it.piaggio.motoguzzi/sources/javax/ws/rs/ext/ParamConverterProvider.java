package javax.ws.rs.ext;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes5.dex */
public interface ParamConverterProvider {
    <T> ParamConverter<T> getConverter(Class<T> cls, Type type, Annotation[] annotationArr);
}
