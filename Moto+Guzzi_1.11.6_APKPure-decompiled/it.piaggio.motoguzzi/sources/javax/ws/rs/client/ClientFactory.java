package javax.ws.rs.client;

import javax.ws.rs.core.Configurable;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ClientFactory {
    private static final String JAXRS_DEFAULT_CLIENT_FACTORY = "org.glassfish.jersey.client.JerseyClientFactory";
    public static final String JAXRS_DEFAULT_CLIENT_FACTORY_PROPERTY = "javax.ws.rs.ext.ClientFactory";

    protected abstract Client getClient();

    protected abstract Client getClient(Configurable configurable);

    protected ClientFactory() {
    }

    private static ClientFactory getFactory() {
        try {
            Object objFind = FactoryFinder.find(JAXRS_DEFAULT_CLIENT_FACTORY_PROPERTY, JAXRS_DEFAULT_CLIENT_FACTORY);
            if (!(objFind instanceof ClientFactory)) {
                String str = ClientFactory.class.getName().replace('.', IOUtils.DIR_SEPARATOR_UNIX) + ".class";
                ClassLoader classLoader = ClientFactory.class.getClassLoader();
                if (classLoader == null) {
                    classLoader = ClassLoader.getSystemClassLoader();
                }
                throw new LinkageError("ClassCastException: attempting to cast" + objFind.getClass().getClassLoader().getResource(str) + " to " + classLoader.getResource(str));
            }
            return (ClientFactory) objFind;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Client newClient() {
        return getFactory().getClient();
    }

    public static Client newClient(Configurable configurable) {
        return getFactory().getClient(configurable);
    }
}
