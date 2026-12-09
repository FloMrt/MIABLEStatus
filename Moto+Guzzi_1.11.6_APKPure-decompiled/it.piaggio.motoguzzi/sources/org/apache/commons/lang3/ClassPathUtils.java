package org.apache.commons.lang3;

import java.util.Objects;
import org.apache.commons.io.IOUtils;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.apache.olingo.odata2.api.edm.Edm;

/* JADX INFO: loaded from: classes5.dex */
public class ClassPathUtils {
    public static String packageToPath(String str) {
        return ((String) Objects.requireNonNull(str, "path")).replace('.', IOUtils.DIR_SEPARATOR_UNIX);
    }

    public static String pathToPackage(String str) {
        return ((String) Objects.requireNonNull(str, "path")).replace(IOUtils.DIR_SEPARATOR_UNIX, '.');
    }

    public static String toFullyQualifiedName(Class<?> cls, String str) {
        Objects.requireNonNull(cls, JexlScriptEngine.CONTEXT_KEY);
        Objects.requireNonNull(str, "resourceName");
        return toFullyQualifiedName(cls.getPackage(), str);
    }

    public static String toFullyQualifiedName(Package r1, String str) {
        Objects.requireNonNull(r1, JexlScriptEngine.CONTEXT_KEY);
        Objects.requireNonNull(str, "resourceName");
        return r1.getName() + Edm.DELIMITER + str;
    }

    public static String toFullyQualifiedPath(Class<?> cls, String str) {
        Objects.requireNonNull(cls, JexlScriptEngine.CONTEXT_KEY);
        Objects.requireNonNull(str, "resourceName");
        return toFullyQualifiedPath(cls.getPackage(), str);
    }

    public static String toFullyQualifiedPath(Package r1, String str) {
        Objects.requireNonNull(r1, JexlScriptEngine.CONTEXT_KEY);
        Objects.requireNonNull(str, "resourceName");
        return packageToPath(r1.getName()) + "/" + str;
    }

    @Deprecated
    public ClassPathUtils() {
    }
}
