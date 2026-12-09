package org.apache.olingo.odata2.core.edm.provider;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmAnnotationAttribute;
import org.apache.olingo.odata2.api.edm.EdmAnnotationElement;
import org.apache.olingo.odata2.api.edm.EdmAnnotations;
import org.apache.olingo.odata2.api.edm.provider.AnnotationAttribute;
import org.apache.olingo.odata2.api.edm.provider.AnnotationElement;

/* JADX INFO: loaded from: classes5.dex */
public class EdmAnnotationsImplProv implements EdmAnnotations {
    private List<EdmAnnotationAttribute> annotationAttributes;
    private List<EdmAnnotationElement> annotationElements;

    public EdmAnnotationsImplProv(List<AnnotationAttribute> list, List<AnnotationElement> list2) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            this.annotationAttributes = arrayList;
            arrayList.addAll(list);
        }
        if (list2 != null) {
            this.annotationElements = new ArrayList();
            Iterator<AnnotationElement> it2 = list2.iterator();
            while (it2.hasNext()) {
                this.annotationElements.add(new EdmAnnotationElementImplProv(it2.next()));
            }
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotations
    public List<EdmAnnotationElement> getAnnotationElements() {
        return this.annotationElements;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotations
    public EdmAnnotationElement getAnnotationElement(String str, String str2) {
        List<EdmAnnotationElement> list = this.annotationElements;
        if (list == null) {
            return null;
        }
        for (EdmAnnotationElement edmAnnotationElement : list) {
            if (edmAnnotationElement.getName().equals(str) && edmAnnotationElement.getNamespace().equals(str2)) {
                return edmAnnotationElement;
            }
        }
        return null;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotations
    public List<EdmAnnotationAttribute> getAnnotationAttributes() {
        return this.annotationAttributes;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotations
    public EdmAnnotationAttribute getAnnotationAttribute(String str, String str2) {
        List<EdmAnnotationAttribute> list = this.annotationAttributes;
        if (list == null) {
            return null;
        }
        for (EdmAnnotationAttribute edmAnnotationAttribute : list) {
            if (edmAnnotationAttribute.getName().equals(str) && edmAnnotationAttribute.getNamespace().equals(str2)) {
                return edmAnnotationAttribute;
            }
        }
        return null;
    }
}
