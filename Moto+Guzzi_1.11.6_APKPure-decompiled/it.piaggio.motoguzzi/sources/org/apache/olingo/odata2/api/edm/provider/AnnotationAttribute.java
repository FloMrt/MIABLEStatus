package org.apache.olingo.odata2.api.edm.provider;

import org.apache.olingo.odata2.api.edm.EdmAnnotationAttribute;

/* JADX INFO: loaded from: classes5.dex */
public class AnnotationAttribute implements EdmAnnotationAttribute {
    private String name;
    private String namespace;
    private String prefix;
    private String text;

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotationAttribute
    public String getNamespace() {
        return this.namespace;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotationAttribute
    public String getPrefix() {
        return this.prefix;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotationAttribute
    public String getName() {
        return this.name;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotationAttribute
    public String getText() {
        return this.text;
    }

    public AnnotationAttribute setNamespace(String str) {
        this.namespace = str;
        return this;
    }

    public AnnotationAttribute setPrefix(String str) {
        this.prefix = str;
        return this;
    }

    public AnnotationAttribute setName(String str) {
        this.name = str;
        return this;
    }

    public AnnotationAttribute setText(String str) {
        this.text = str;
        return this;
    }
}
