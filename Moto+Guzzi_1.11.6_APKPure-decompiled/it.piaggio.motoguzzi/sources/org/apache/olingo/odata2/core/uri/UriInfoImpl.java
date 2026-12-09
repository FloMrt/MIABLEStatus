package org.apache.olingo.odata2.core.uri;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.commons.InlineCount;
import org.apache.olingo.odata2.api.edm.EdmEntityContainer;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmFunctionImport;
import org.apache.olingo.odata2.api.edm.EdmLiteral;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.uri.KeyPredicate;
import org.apache.olingo.odata2.api.uri.NavigationPropertySegment;
import org.apache.olingo.odata2.api.uri.NavigationSegment;
import org.apache.olingo.odata2.api.uri.SelectItem;
import org.apache.olingo.odata2.api.uri.UriInfo;
import org.apache.olingo.odata2.api.uri.expression.FilterExpression;
import org.apache.olingo.odata2.api.uri.expression.OrderByExpression;

/* JADX INFO: loaded from: classes5.dex */
public class UriInfoImpl implements UriInfo {
    private boolean count;
    private EdmEntityContainer entityContainer;
    private FilterExpression filter;
    private String format;
    private EdmFunctionImport functionImport;
    private InlineCount inlineCount;
    private boolean links;
    private OrderByExpression orderBy;
    private Integer skip;
    private String skipToken;
    private EdmEntitySet startEntitySet;
    private EdmEntitySet targetEntitySet;
    private EdmType targetType;
    private Integer top;
    private UriType uriType;
    private boolean value;
    private List<KeyPredicate> keyPredicates = Collections.EMPTY_LIST;
    private List<NavigationSegment> navigationSegments = Collections.EMPTY_LIST;
    private List<EdmProperty> propertyPath = Collections.EMPTY_LIST;
    private List<ArrayList<NavigationPropertySegment>> expand = Collections.EMPTY_LIST;
    private List<SelectItem> select = Collections.EMPTY_LIST;
    private Map<String, EdmLiteral> functionImportParameters = Collections.EMPTY_MAP;
    private Map<String, String> customQueryOptions = Collections.EMPTY_MAP;

    public UriType getUriType() {
        return this.uriType;
    }

    public void setUriType(UriType uriType) {
        this.uriType = uriType;
    }

    public void setEntityContainer(EdmEntityContainer edmEntityContainer) {
        this.entityContainer = edmEntityContainer;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo, org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetMediaResourceUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo, org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo, org.apache.olingo.odata2.api.uri.info.PostUriInfo, org.apache.olingo.odata2.api.uri.info.DeleteUriInfo
    public EdmEntityContainer getEntityContainer() {
        return this.entityContainer;
    }

    public void setStartEntitySet(EdmEntitySet edmEntitySet) {
        this.startEntitySet = edmEntitySet;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo, org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetMediaResourceUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo, org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo, org.apache.olingo.odata2.api.uri.info.PostUriInfo, org.apache.olingo.odata2.api.uri.info.DeleteUriInfo
    public EdmEntitySet getStartEntitySet() {
        return this.startEntitySet;
    }

    public void setTargetEntitySet(EdmEntitySet edmEntitySet) {
        this.targetEntitySet = edmEntitySet;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo, org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetMediaResourceUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo, org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo, org.apache.olingo.odata2.api.uri.info.PostUriInfo, org.apache.olingo.odata2.api.uri.info.DeleteUriInfo
    public EdmEntitySet getTargetEntitySet() {
        return this.targetEntitySet;
    }

    public void setFunctionImport(EdmFunctionImport edmFunctionImport) {
        this.functionImport = edmFunctionImport;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo, org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetFunctionImportUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetMediaResourceUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo, org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo, org.apache.olingo.odata2.api.uri.info.PostUriInfo, org.apache.olingo.odata2.api.uri.info.DeleteUriInfo
    public EdmFunctionImport getFunctionImport() {
        return this.functionImport;
    }

    public void setTargetType(EdmType edmType) {
        this.targetType = edmType;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo, org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetMediaResourceUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo, org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo, org.apache.olingo.odata2.api.uri.info.PostUriInfo, org.apache.olingo.odata2.api.uri.info.DeleteUriInfo
    public EdmType getTargetType() {
        return this.targetType;
    }

    public void setKeyPredicates(List<KeyPredicate> list) {
        this.keyPredicates = list;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo, org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetMediaResourceUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo, org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo, org.apache.olingo.odata2.api.uri.info.PostUriInfo, org.apache.olingo.odata2.api.uri.info.DeleteUriInfo
    public List<KeyPredicate> getKeyPredicates() {
        return this.keyPredicates;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo, org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetMediaResourceUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkCountUriInfo, org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo, org.apache.olingo.odata2.api.uri.info.DeleteUriInfo
    public List<KeyPredicate> getTargetKeyPredicates() {
        if (this.navigationSegments.isEmpty()) {
            return this.keyPredicates;
        }
        List<NavigationSegment> list = this.navigationSegments;
        return list.get(list.size() - 1).getKeyPredicates();
    }

    public void addNavigationSegment(NavigationSegment navigationSegment) {
        if (this.navigationSegments.equals(Collections.EMPTY_LIST)) {
            this.navigationSegments = new ArrayList();
        }
        this.navigationSegments.add(navigationSegment);
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo, org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetMediaResourceUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo, org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo, org.apache.olingo.odata2.api.uri.info.PostUriInfo, org.apache.olingo.odata2.api.uri.info.DeleteUriInfo
    public List<NavigationSegment> getNavigationSegments() {
        return this.navigationSegments;
    }

    public void addProperty(EdmProperty edmProperty) {
        if (this.propertyPath.equals(Collections.EMPTY_LIST)) {
            this.propertyPath = new ArrayList();
        }
        this.propertyPath.add(edmProperty);
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo, org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo, org.apache.olingo.odata2.api.uri.info.DeleteUriInfo
    public List<EdmProperty> getPropertyPath() {
        return this.propertyPath;
    }

    public void setCount(boolean z) {
        this.count = z;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo
    public boolean isCount() {
        return this.count;
    }

    public void setValue(boolean z) {
        this.value = z;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo
    public boolean isValue() {
        return this.value;
    }

    public void setLinks(boolean z) {
        this.links = z;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo
    public boolean isLinks() {
        return this.links;
    }

    public void setFormat(String str) {
        this.format = str;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetServiceDocumentUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo, org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetFunctionImportUriInfo, org.apache.olingo.odata2.api.uri.info.GetMediaResourceUriInfo
    public String getFormat() {
        return this.format;
    }

    public void setFilter(FilterExpression filterExpression) {
        this.filter = filterExpression;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetMediaResourceUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo, org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo
    public FilterExpression getFilter() {
        return this.filter;
    }

    public void setInlineCount(InlineCount inlineCount) {
        this.inlineCount = inlineCount;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo
    public InlineCount getInlineCount() {
        return this.inlineCount;
    }

    public void setOrderBy(OrderByExpression orderByExpression) {
        this.orderBy = orderByExpression;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo
    public OrderByExpression getOrderBy() {
        return this.orderBy;
    }

    public void setSkipToken(String str) {
        this.skipToken = str;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo
    public String getSkipToken() {
        return this.skipToken;
    }

    public void setSkip(Integer num) {
        this.skip = num;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo
    public Integer getSkip() {
        return this.skip;
    }

    public void setTop(Integer num) {
        this.top = num;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo
    public Integer getTop() {
        return this.top;
    }

    public void setExpand(List<ArrayList<NavigationPropertySegment>> list) {
        this.expand = list;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo
    public List<ArrayList<NavigationPropertySegment>> getExpand() {
        return this.expand;
    }

    public void setSelect(List<SelectItem> list) {
        this.select = list;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo
    public List<SelectItem> getSelect() {
        return this.select;
    }

    public void addFunctionImportParameter(String str, EdmLiteral edmLiteral) {
        if (this.functionImportParameters.equals(Collections.EMPTY_MAP)) {
            this.functionImportParameters = new HashMap();
        }
        this.functionImportParameters.put(str, edmLiteral);
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo, org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetFunctionImportUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetMediaResourceUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo, org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo, org.apache.olingo.odata2.api.uri.info.PostUriInfo, org.apache.olingo.odata2.api.uri.info.DeleteUriInfo
    public Map<String, EdmLiteral> getFunctionImportParameters() {
        return this.functionImportParameters;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriInfo, org.apache.olingo.odata2.api.uri.info.GetServiceDocumentUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo, org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo, org.apache.olingo.odata2.api.uri.info.GetMetadataUriInfo, org.apache.olingo.odata2.api.uri.info.GetFunctionImportUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetMediaResourceUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntityLinkCountUriInfo, org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo, org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo, org.apache.olingo.odata2.api.uri.info.PostUriInfo, org.apache.olingo.odata2.api.uri.info.DeleteUriInfo
    public Map<String, String> getCustomQueryOptions() {
        return this.customQueryOptions;
    }

    public void setCustomQueryOptions(Map<String, String> map) {
        this.customQueryOptions = map;
    }

    public String toString() {
        return "UriParserResult: uriType=" + this.uriType + ", entityContainer=" + this.entityContainer + ", entitySet=" + this.startEntitySet + ", targetEntitySet=" + this.targetEntitySet + ", functionImport=" + this.functionImport + ", targetType=" + this.targetType + ", keyPredicates=" + this.keyPredicates + ", navigationSegments=" + this.navigationSegments + ", propertyPath=" + this.propertyPath + ", isCount=" + this.count + ", isValue=" + this.value + ", isLinks=" + this.links + ", contentType=" + this.format + ", filter=" + this.filter + ", inlineCount=" + this.inlineCount + ", orderBy=" + this.orderBy + ", skipToken=" + this.skipToken + ", skip=" + this.skip + ", top=" + this.top + ", expand=" + this.expand + ", select=" + this.select + ", functionImportParameters=" + this.functionImportParameters + ", customQueryOptions=" + this.customQueryOptions;
    }
}
