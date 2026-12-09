package org.apache.olingo.odata2.api.edm.provider;

import java.util.List;
import org.apache.olingo.odata2.api.edm.FullQualifiedName;

/* JADX INFO: loaded from: classes5.dex */
public class AssociationSet {
    private List<AnnotationAttribute> annotationAttributes;
    private List<AnnotationElement> annotationElements;
    private FullQualifiedName association;
    private Documentation documentation;
    private AssociationSetEnd end1;
    private AssociationSetEnd end2;
    private String name;

    public String getName() {
        return this.name;
    }

    public FullQualifiedName getAssociation() {
        return this.association;
    }

    public AssociationSetEnd getEnd1() {
        return this.end1;
    }

    public AssociationSetEnd getEnd2() {
        return this.end2;
    }

    public Documentation getDocumentation() {
        return this.documentation;
    }

    public List<AnnotationAttribute> getAnnotationAttributes() {
        return this.annotationAttributes;
    }

    public List<AnnotationElement> getAnnotationElements() {
        return this.annotationElements;
    }

    public AssociationSet setName(String str) {
        this.name = str;
        return this;
    }

    public AssociationSet setAssociation(FullQualifiedName fullQualifiedName) {
        this.association = fullQualifiedName;
        return this;
    }

    public AssociationSet setEnd1(AssociationSetEnd associationSetEnd) {
        this.end1 = associationSetEnd;
        return this;
    }

    public AssociationSet setEnd2(AssociationSetEnd associationSetEnd) {
        this.end2 = associationSetEnd;
        return this;
    }

    public AssociationSet setDocumentation(Documentation documentation) {
        this.documentation = documentation;
        return this;
    }

    public AssociationSet setAnnotationAttributes(List<AnnotationAttribute> list) {
        this.annotationAttributes = list;
        return this;
    }

    public AssociationSet setAnnotationElements(List<AnnotationElement> list) {
        this.annotationElements = list;
        return this;
    }
}
