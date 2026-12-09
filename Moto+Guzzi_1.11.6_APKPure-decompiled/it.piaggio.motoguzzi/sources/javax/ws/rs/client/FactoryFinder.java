package javax.ws.rs.client;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
final class FactoryFinder {
    private static final Logger LOGGER = Logger.getLogger(FactoryFinder.class.getName());

    private FactoryFinder() {
    }

    static ClassLoader getContextClassLoader() {
        return (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() { // from class: javax.ws.rs.client.FactoryFinder.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public ClassLoader run() {
                try {
                    return Thread.currentThread().getContextClassLoader();
                } catch (SecurityException e) {
                    FactoryFinder.LOGGER.log(Level.WARNING, "Unable to get context classloader instance.", (Throwable) e);
                    return null;
                }
            }
        });
    }

    private static Object newInstance(String str, ClassLoader classLoader) throws ClassNotFoundException {
        Class<?> cls;
        try {
            try {
                if (classLoader == null) {
                    cls = Class.forName(str);
                } else {
                    try {
                        cls = Class.forName(str, false, classLoader);
                    } catch (ClassNotFoundException e) {
                        LOGGER.log(Level.FINE, "Unable to load provider class " + str + " using custom classloader " + classLoader.getClass().getName() + " trying again with current classloader.", (Throwable) e);
                        cls = Class.forName(str);
                    }
                }
                return cls.newInstance();
            } catch (Exception e2) {
                throw new ClassNotFoundException("Provider " + str + " could not be instantiated: " + e2, e2);
            }
        } catch (ClassNotFoundException e3) {
            throw e3;
        }
    }

    static Object find(String str, String str2) throws ClassNotFoundException {
        InputStream resourceAsStream;
        ClassLoader contextClassLoader = getContextClassLoader();
        String str3 = "META-INF/services/" + str;
        try {
            if (contextClassLoader == null) {
                resourceAsStream = ClassLoader.getSystemResourceAsStream(str3);
            } else {
                resourceAsStream = contextClassLoader.getResourceAsStream(str3);
            }
            if (resourceAsStream != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream, "UTF-8"));
                String line = bufferedReader.readLine();
                bufferedReader.close();
                if (line != null && !"".equals(line)) {
                    return newInstance(line, contextClassLoader);
                }
            }
        } catch (Exception e) {
            LOGGER.log(Level.FINER, "Failed to load service " + str + " from " + str3, (Throwable) e);
        }
        try {
            File file = new File(System.getProperty("java.home") + File.separator + "lib" + File.separator + "jaxrs.properties");
            if (file.exists()) {
                Properties properties = new Properties();
                properties.load(new FileInputStream(file));
                return newInstance(properties.getProperty(str), contextClassLoader);
            }
        } catch (Exception e2) {
            LOGGER.log(Level.FINER, "Failed to load service " + str + " from $java.home/lib/jaxrs.properties", (Throwable) e2);
        }
        try {
            String property = System.getProperty(str);
            if (property != null) {
                return newInstance(property, contextClassLoader);
            }
        } catch (SecurityException e3) {
            LOGGER.log(Level.FINER, "Failed to load service " + str + " from a system property", (Throwable) e3);
        }
        if (str2 == null) {
            throw new ClassNotFoundException("Provider for " + str + " cannot be found", null);
        }
        return newInstance(str2, contextClassLoader);
    }
}
