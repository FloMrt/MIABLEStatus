package javax.ws.rs.core;

/* JADX INFO: loaded from: classes5.dex */
public class Form {
    private static final long serialVersionUID = 9081959911712065219L;
    private final MultivaluedMap<String, String> parameters;

    public Form() {
        this(new MultivaluedHashMap());
    }

    public Form(String str, String str2) {
        this(new MultivaluedHashMap());
        this.parameters.add(str, str2);
    }

    public Form(MultivaluedMap<String, String> multivaluedMap) {
        this.parameters = multivaluedMap;
    }

    public Form param(String str, String str2) {
        this.parameters.add(str, str2);
        return this;
    }

    public MultivaluedMap<String, String> asMap() {
        return this.parameters;
    }
}
