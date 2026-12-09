package org.apache.olingo.odata2.api.uri.info;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.commons.InlineCount;
import org.apache.olingo.odata2.api.edm.EdmEntityContainer;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmFunctionImport;
import org.apache.olingo.odata2.api.edm.EdmLiteral;
import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.uri.KeyPredicate;
import org.apache.olingo.odata2.api.uri.NavigationPropertySegment;
import org.apache.olingo.odata2.api.uri.NavigationSegment;
import org.apache.olingo.odata2.api.uri.SelectItem;
import org.apache.olingo.odata2.api.uri.expression.FilterExpression;
import org.apache.olingo.odata2.api.uri.expression.OrderByExpression;

/* JADX INFO: loaded from: classes5.dex */
public interface GetEntitySetUriInfo {
    Map<String, String> getCustomQueryOptions();

    EdmEntityContainer getEntityContainer();

    List<ArrayList<NavigationPropertySegment>> getExpand();

    FilterExpression getFilter();

    String getFormat();

    EdmFunctionImport getFunctionImport();

    Map<String, EdmLiteral> getFunctionImportParameters();

    InlineCount getInlineCount();

    List<KeyPredicate> getKeyPredicates();

    List<NavigationSegment> getNavigationSegments();

    OrderByExpression getOrderBy();

    List<SelectItem> getSelect();

    Integer getSkip();

    String getSkipToken();

    EdmEntitySet getStartEntitySet();

    EdmEntitySet getTargetEntitySet();

    EdmType getTargetType();

    Integer getTop();
}
