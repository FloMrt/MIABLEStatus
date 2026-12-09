package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public class FullQualifiedName {
    private final String name;
    private final String namespace;

    public FullQualifiedName(String str, String str2) {
        this.namespace = str;
        this.name = str2;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof FullQualifiedName)) {
            FullQualifiedName fullQualifiedName = (FullQualifiedName) obj;
            if (this.namespace.equals(fullQualifiedName.getNamespace()) && this.name.equals(fullQualifiedName.getName())) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return this.namespace + Edm.DELIMITER + this.name;
    }
}
