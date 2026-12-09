package org.apache.olingo.odata2.core.servicedocument;

import java.util.List;
import org.apache.olingo.odata2.api.servicedocument.ExtensionAttribute;
import org.apache.olingo.odata2.api.servicedocument.ExtensionElement;

/* JADX INFO: loaded from: classes5.dex */
public class ExtensionElementImpl implements ExtensionElement {
    private List<ExtensionElement> anyElements;
    private List<ExtensionAttribute> attributes;
    private String name;
    private String namespace;
    private String prefix;
    private String text;

    @Override // org.apache.olingo.odata2.api.servicedocument.ExtensionElement
    public String getNamespace() {
        return this.namespace;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.ExtensionElement
    public String getPrefix() {
        return this.prefix;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.ExtensionElement
    public String getName() {
        return this.name;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.ExtensionElement
    public String getText() {
        return this.text;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.ExtensionElement
    public List<ExtensionElement> getElements() {
        return this.anyElements;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.ExtensionElement
    public List<ExtensionAttribute> getAttributes() {
        return this.attributes;
    }

    public ExtensionElementImpl setNamespace(String str) {
        this.namespace = str;
        return this;
    }

    public ExtensionElementImpl setPrefix(String str) {
        this.prefix = str;
        return this;
    }

    public ExtensionElementImpl setName(String str) {
        this.name = str;
        return this;
    }

    public ExtensionElementImpl setText(String str) {
        this.text = str;
        return this;
    }

    public ExtensionElementImpl setElements(List<ExtensionElement> list) {
        this.anyElements = list;
        return this;
    }

    public ExtensionElementImpl setAttributes(List<ExtensionAttribute> list) {
        this.attributes = list;
        return this;
    }
}
