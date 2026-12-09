package org.apache.olingo.odata2.core.edm.provider;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmAnnotationAttribute;
import org.apache.olingo.odata2.api.edm.EdmAnnotationElement;
import org.apache.olingo.odata2.api.edm.provider.AnnotationElement;

/* JADX INFO: loaded from: classes5.dex */
public class EdmAnnotationElementImplProv implements EdmAnnotationElement {
    List<EdmAnnotationAttribute> attributes;
    ArrayList<EdmAnnotationElement> childElements;
    private AnnotationElement element;

    public EdmAnnotationElementImplProv(AnnotationElement annotationElement) {
        this.element = annotationElement;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotationElement
    public String getName() {
        return this.element.getName();
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotationElement
    public String getNamespace() {
        return this.element.getNamespace();
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotationElement
    public String getPrefix() {
        return this.element.getPrefix();
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotationElement
    public String getText() {
        return this.element.getText();
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotationElement
    public List<EdmAnnotationElement> getChildElements() {
        if (this.childElements == null && this.element.getChildElements() != null) {
            this.childElements = new ArrayList<>();
            Iterator<AnnotationElement> it2 = this.element.getChildElements().iterator();
            while (it2.hasNext()) {
                this.childElements.add(new EdmAnnotationElementImplProv(it2.next()));
            }
        }
        return this.childElements;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotationElement
    public List<EdmAnnotationAttribute> getAttributes() {
        if (this.attributes == null && this.element.getAttributes() != null) {
            ArrayList arrayList = new ArrayList();
            this.attributes = arrayList;
            arrayList.addAll(this.element.getAttributes());
        }
        return this.attributes;
    }
}
