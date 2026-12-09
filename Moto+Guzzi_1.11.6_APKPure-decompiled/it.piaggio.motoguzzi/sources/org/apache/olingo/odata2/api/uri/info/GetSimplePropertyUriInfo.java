package org.apache.olingo.odata2.api.uri.info;

import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.EdmEntityContainer;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmFunctionImport;
import org.apache.olingo.odata2.api.edm.EdmLiteral;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.uri.KeyPredicate;
import org.apache.olingo.odata2.api.uri.NavigationSegment;

/* JADX INFO: loaded from: classes5.dex */
public interface GetSimplePropertyUriInfo {
    Map<String, String> getCustomQueryOptions();

    EdmEntityContainer getEntityContainer();

    String getFormat();

    EdmFunctionImport getFunctionImport();

    Map<String, EdmLiteral> getFunctionImportParameters();

    List<KeyPredicate> getKeyPredicates();

    List<NavigationSegment> getNavigationSegments();

    List<EdmProperty> getPropertyPath();

    EdmEntitySet getStartEntitySet();

    EdmEntitySet getTargetEntitySet();

    List<KeyPredicate> getTargetKeyPredicates();

    EdmType getTargetType();

    boolean isValue();
}
