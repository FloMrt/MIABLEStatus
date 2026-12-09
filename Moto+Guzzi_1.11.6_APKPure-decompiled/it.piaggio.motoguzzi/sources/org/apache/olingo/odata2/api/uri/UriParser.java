package org.apache.olingo.odata2.api.uri;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmEntityType;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.exception.ODataMessageException;
import org.apache.olingo.odata2.api.rt.RuntimeDelegate;
import org.apache.olingo.odata2.api.uri.expression.FilterExpression;
import org.apache.olingo.odata2.api.uri.expression.OrderByExpression;

/* JADX INFO: loaded from: classes5.dex */
public abstract class UriParser {
    public abstract ExpandSelectTreeNode buildExpandSelectTree(List<SelectItem> list, List<ArrayList<NavigationPropertySegment>> list2) throws EdmException;

    protected abstract PathSegment buildPathSegment(String str, Map<String, List<String>> map);

    public abstract List<KeyPredicate> getKeyFromEntityLink(EdmEntitySet edmEntitySet, String str, URI uri) throws ODataException;

    public abstract UriInfo parse(List<PathSegment> list, Map<String, String> map) throws UriNotMatchingException, EdmException, UriSyntaxException;

    public abstract UriInfo parseAll(List<PathSegment> list, Map<String, List<String>> map) throws UriNotMatchingException, EdmException, UriSyntaxException;

    public abstract FilterExpression parseFilterString(EdmEntityType edmEntityType, String str) throws ODataMessageException;

    public abstract OrderByExpression parseOrderByString(EdmEntityType edmEntityType, String str) throws ODataMessageException;

    public static UriInfo parse(Edm edm, List<PathSegment> list, Map<String, String> map) throws ODataException {
        return RuntimeDelegate.getUriParser(edm).parse(list, map);
    }

    public static FilterExpression parseFilter(Edm edm, EdmEntityType edmEntityType, String str) throws ODataMessageException {
        return RuntimeDelegate.getUriParser(edm).parseFilterString(edmEntityType, str);
    }

    public static OrderByExpression parseOrderBy(Edm edm, EdmEntityType edmEntityType, String str) throws ODataMessageException {
        return RuntimeDelegate.getUriParser(edm).parseOrderByString(edmEntityType, str);
    }

    public static ExpandSelectTreeNode createExpandSelectTree(List<SelectItem> list, List<ArrayList<NavigationPropertySegment>> list2) throws EdmException {
        return RuntimeDelegate.getUriParser(null).buildExpandSelectTree(list, list2);
    }

    public static PathSegment createPathSegment(String str, Map<String, List<String>> map) {
        return RuntimeDelegate.getUriParser(null).buildPathSegment(str, map);
    }

    public static List<KeyPredicate> getKeyPredicatesFromEntityLink(EdmEntitySet edmEntitySet, String str, URI uri) throws ODataException {
        return RuntimeDelegate.getUriParser(null).getKeyFromEntityLink(edmEntitySet, str, uri);
    }
}
