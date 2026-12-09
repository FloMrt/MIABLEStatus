package org.apache.olingo.odata2.api.uri.info;

import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.commons.InlineCount;
import org.apache.olingo.odata2.api.edm.EdmEntityContainer;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmFunctionImport;
import org.apache.olingo.odata2.api.edm.EdmLiteral;
import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.uri.KeyPredicate;
import org.apache.olingo.odata2.api.uri.NavigationSegment;
import org.apache.olingo.odata2.api.uri.expression.FilterExpression;

/* JADX INFO: loaded from: classes5.dex */
public interface GetEntitySetLinksUriInfo {
    Map<String, String> getCustomQueryOptions();

    EdmEntityContainer getEntityContainer();

    FilterExpression getFilter();

    String getFormat();

    EdmFunctionImport getFunctionImport();

    Map<String, EdmLiteral> getFunctionImportParameters();

    InlineCount getInlineCount();

    List<KeyPredicate> getKeyPredicates();

    List<NavigationSegment> getNavigationSegments();

    Integer getSkip();

    String getSkipToken();

    EdmEntitySet getStartEntitySet();

    EdmEntitySet getTargetEntitySet();

    EdmType getTargetType();

    Integer getTop();

    boolean isLinks();
}
