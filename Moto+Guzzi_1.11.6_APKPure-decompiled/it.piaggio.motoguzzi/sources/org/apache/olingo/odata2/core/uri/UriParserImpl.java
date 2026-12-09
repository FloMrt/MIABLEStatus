package org.apache.olingo.odata2.core.uri;

import com.facebook.appevents.integrity.IntegrityManager;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.ws.rs.core.MediaType;
import org.apache.olingo.odata2.api.commons.InlineCount;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmComplexType;
import org.apache.olingo.odata2.api.edm.EdmEntityContainer;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmEntityType;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmFunctionImport;
import org.apache.olingo.odata2.api.edm.EdmLiteral;
import org.apache.olingo.odata2.api.edm.EdmLiteralException;
import org.apache.olingo.odata2.api.edm.EdmMultiplicity;
import org.apache.olingo.odata2.api.edm.EdmNavigationProperty;
import org.apache.olingo.odata2.api.edm.EdmParameter;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeFacade;
import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.edm.EdmTypeKind;
import org.apache.olingo.odata2.api.edm.EdmTyped;
import org.apache.olingo.odata2.api.exception.MessageReference;
import org.apache.olingo.odata2.api.exception.ODataBadRequestException;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.exception.ODataMessageException;
import org.apache.olingo.odata2.api.uri.ExpandSelectTreeNode;
import org.apache.olingo.odata2.api.uri.KeyPredicate;
import org.apache.olingo.odata2.api.uri.NavigationPropertySegment;
import org.apache.olingo.odata2.api.uri.PathSegment;
import org.apache.olingo.odata2.api.uri.SelectItem;
import org.apache.olingo.odata2.api.uri.UriInfo;
import org.apache.olingo.odata2.api.uri.UriNotMatchingException;
import org.apache.olingo.odata2.api.uri.UriParser;
import org.apache.olingo.odata2.api.uri.UriSyntaxException;
import org.apache.olingo.odata2.api.uri.expression.ExpressionParserException;
import org.apache.olingo.odata2.api.uri.expression.FilterExpression;
import org.apache.olingo.odata2.api.uri.expression.OrderByExpression;
import org.apache.olingo.odata2.core.ODataPathSegmentImpl;
import org.apache.olingo.odata2.core.commons.Decoder;
import org.apache.olingo.odata2.core.edm.EdmSimpleTypeFacadeImpl;
import org.apache.olingo.odata2.core.exception.ODataRuntimeException;
import org.apache.olingo.odata2.core.uri.expression.FilterParserImpl;
import org.apache.olingo.odata2.core.uri.expression.OrderByParserImpl;

/* JADX INFO: loaded from: classes5.dex */
public class UriParserImpl extends UriParser {
    private static final String ACCEPT_FORM_ENCODING = "odata-accept-forms-encoding";
    private static final char COMMA = ',';
    private static final char SQUOTE = '\'';
    private String currentPathSegment;
    private final Edm edm;
    private Map<String, String> otherQueryParameters;
    private List<String> pathSegments;
    private final EdmSimpleTypeFacade simpleTypeFacade = new EdmSimpleTypeFacadeImpl();
    private Map<SystemQueryOption, String> systemQueryOptions;
    private UriInfoImpl uriResult;
    private static final Pattern INITIAL_SEGMENT_PATTERN = Pattern.compile("(?:([^.()]+)\\.)?([^.()]+)(?:\\((.+)\\)|(\\(\\)))?");
    private static final Pattern NAVIGATION_SEGMENT_PATTERN = Pattern.compile("([^()]+)(?:\\((.+)\\)|(\\(\\)))?");
    private static final Pattern NAMED_VALUE_PATTERN = Pattern.compile("(?:([^=]+)=)?([^=]+)");

    public UriParserImpl(Edm edm) {
        this.edm = edm;
    }

    @Override // org.apache.olingo.odata2.api.uri.UriParser
    public UriInfo parse(List<PathSegment> list, Map<String, String> map) throws UriNotMatchingException, EdmException, UriSyntaxException {
        return parseAll(list, convertFromSingleMapToMultiMap(map));
    }

    @Override // org.apache.olingo.odata2.api.uri.UriParser
    public UriInfo parseAll(List<PathSegment> list, Map<String, List<String>> map) throws EdmException, UriNotMatchingException, UriSyntaxException {
        this.pathSegments = copyPathSegmentList(list);
        this.systemQueryOptions = new HashMap();
        this.otherQueryParameters = new HashMap();
        this.uriResult = new UriInfoImpl();
        preparePathSegments();
        handleResourcePath();
        distributeQueryParameters(map);
        checkSystemQueryOptionsCompatibility();
        handleSystemQueryOptions();
        handleOtherQueryParameters();
        return this.uriResult;
    }

    private <T, K> Map<T, List<K>> convertFromSingleMapToMultiMap(Map<T, K> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<T, K> entry : map.entrySet()) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(entry.getValue());
            map2.put(entry.getKey(), linkedList);
        }
        return map2;
    }

    private void preparePathSegments() throws UriSyntaxException {
        if (!this.pathSegments.isEmpty() && "".equals(this.pathSegments.get(0))) {
            this.pathSegments.remove(0);
        }
        if (!this.pathSegments.isEmpty()) {
            List<String> list = this.pathSegments;
            if ("".equals(list.get(list.size() - 1))) {
                List<String> list2 = this.pathSegments;
                list2.remove(list2.size() - 1);
            }
        }
        Iterator<String> it2 = this.pathSegments.iterator();
        while (it2.hasNext()) {
            if ("".equals(it2.next())) {
                throw new UriSyntaxException(UriSyntaxException.EMPTYSEGMENT);
            }
        }
    }

    private void handleResourcePath() throws EdmException, UriNotMatchingException, UriSyntaxException {
        if (this.pathSegments.isEmpty()) {
            this.uriResult.setUriType(UriType.URI0);
            return;
        }
        String strRemove = this.pathSegments.remove(0);
        this.currentPathSegment = strRemove;
        String strPercentDecode = percentDecode(strRemove);
        if ("$metadata".equals(strPercentDecode)) {
            ensureLastSegment();
            this.uriResult.setUriType(UriType.URI8);
        } else if ("$batch".equals(strPercentDecode)) {
            ensureLastSegment();
            this.uriResult.setUriType(UriType.URI9);
        } else {
            handleNormalInitialSegment();
        }
    }

    private void handleNormalInitialSegment() throws EdmException, UriNotMatchingException, UriSyntaxException {
        Matcher matcher = INITIAL_SEGMENT_PATTERN.matcher(this.currentPathSegment);
        if (!matcher.matches()) {
            throw new UriNotMatchingException(UriNotMatchingException.MATCHPROBLEM.addContent(this.currentPathSegment));
        }
        String strPercentDecode = percentDecode(matcher.group(1));
        String strPercentDecode2 = percentDecode(matcher.group(2));
        String strGroup = matcher.group(3);
        String strGroup2 = matcher.group(4);
        EdmEntityContainer defaultEntityContainer = strPercentDecode == null ? this.edm.getDefaultEntityContainer() : this.edm.getEntityContainer(strPercentDecode);
        if (defaultEntityContainer == null) {
            throw new UriNotMatchingException(UriNotMatchingException.CONTAINERNOTFOUND.addContent(strPercentDecode));
        }
        this.uriResult.setEntityContainer(defaultEntityContainer);
        EdmEntitySet entitySet = defaultEntityContainer.getEntitySet(strPercentDecode2);
        if (entitySet != null) {
            this.uriResult.setStartEntitySet(entitySet);
            handleEntitySet(entitySet, strGroup);
            return;
        }
        EdmFunctionImport functionImport = defaultEntityContainer.getFunctionImport(strPercentDecode2);
        if (functionImport == null) {
            throw new UriNotMatchingException(UriNotMatchingException.NOTFOUND.addContent(strPercentDecode2));
        }
        this.uriResult.setFunctionImport(functionImport);
        handleFunctionImport(functionImport, strGroup2, strGroup);
    }

    private void handleEntitySet(EdmEntitySet edmEntitySet, String str) throws EdmException, UriNotMatchingException, UriSyntaxException {
        EdmEntityType entityType = edmEntitySet.getEntityType();
        this.uriResult.setTargetType(entityType);
        this.uriResult.setTargetEntitySet(edmEntitySet);
        if (str == null) {
            if (this.pathSegments.isEmpty()) {
                this.uriResult.setUriType(UriType.URI1);
                return;
            }
            this.currentPathSegment = this.pathSegments.remove(0);
            checkCount();
            if (this.uriResult.isCount()) {
                this.uriResult.setUriType(UriType.URI15);
                return;
            }
            throw new UriSyntaxException(UriSyntaxException.ENTITYSETINSTEADOFENTITY.addContent(edmEntitySet.getName()));
        }
        this.uriResult.setKeyPredicates(parseKey(str, entityType));
        if (this.pathSegments.isEmpty()) {
            this.uriResult.setUriType(UriType.URI2);
        } else {
            handleNavigationPathOptions();
        }
    }

    private void handleNavigationPathOptions() throws UriNotMatchingException, EdmException, UriSyntaxException {
        String strRemove = this.pathSegments.remove(0);
        this.currentPathSegment = strRemove;
        String strPercentDecode = percentDecode(strRemove);
        checkCount();
        if (this.uriResult.isCount()) {
            this.uriResult.setUriType(UriType.URI16);
            return;
        }
        if ("$value".equals(strPercentDecode)) {
            if (this.uriResult.getTargetEntitySet().getEntityType().hasStream()) {
                ensureLastSegment();
                this.uriResult.setUriType(UriType.URI17);
                this.uriResult.setValue(true);
                return;
            }
            throw new UriSyntaxException(UriSyntaxException.NOMEDIARESOURCE);
        }
        if ("$links".equals(strPercentDecode)) {
            this.uriResult.setLinks(true);
            if (this.pathSegments.isEmpty()) {
                throw new UriSyntaxException(UriSyntaxException.MUSTNOTBELASTSEGMENT.addContent(this.currentPathSegment));
            }
            this.currentPathSegment = this.pathSegments.remove(0);
            handleNavigationProperties();
            return;
        }
        handleNavigationProperties();
    }

    private void handleNavigationProperties() throws EdmException, UriNotMatchingException, UriSyntaxException {
        Matcher matcher = NAVIGATION_SEGMENT_PATTERN.matcher(this.currentPathSegment);
        if (!matcher.matches()) {
            throw new UriNotMatchingException(UriNotMatchingException.MATCHPROBLEM.addContent(this.currentPathSegment));
        }
        String strPercentDecode = percentDecode(matcher.group(1));
        String strGroup = matcher.group(2);
        String strGroup2 = matcher.group(3);
        EdmTyped property = this.uriResult.getTargetEntitySet().getEntityType().getProperty(strPercentDecode);
        if (property == null) {
            throw new UriNotMatchingException(UriNotMatchingException.PROPERTYNOTFOUND.addContent(strPercentDecode));
        }
        int i = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$edm$EdmTypeKind[property.getType().getKind().ordinal()];
        if (i == 1 || i == 2) {
            if (strGroup != null || strGroup2 != null) {
                throw new UriSyntaxException(UriSyntaxException.INVALIDSEGMENT.addContent(this.currentPathSegment));
            }
            if (this.uriResult.isLinks()) {
                throw new UriSyntaxException(UriSyntaxException.NONAVIGATIONPROPERTY.addContent(property));
            }
            handlePropertyPath((EdmProperty) property);
            return;
        }
        if (i == 3) {
            EdmNavigationProperty edmNavigationProperty = (EdmNavigationProperty) property;
            if ((strGroup != null || strGroup2 != null) && edmNavigationProperty.getMultiplicity() != EdmMultiplicity.MANY) {
                throw new UriSyntaxException(UriSyntaxException.INVALIDSEGMENT.addContent(this.currentPathSegment));
            }
            addNavigationSegment(strGroup, edmNavigationProperty);
            boolean z = edmNavigationProperty.getMultiplicity() == EdmMultiplicity.MANY && strGroup == null;
            if (this.pathSegments.isEmpty()) {
                if (z) {
                    if (this.uriResult.isLinks()) {
                        this.uriResult.setUriType(UriType.URI7B);
                        return;
                    } else {
                        this.uriResult.setUriType(UriType.URI6B);
                        return;
                    }
                }
                if (this.uriResult.isLinks()) {
                    this.uriResult.setUriType(UriType.URI7A);
                    return;
                } else {
                    this.uriResult.setUriType(UriType.URI6A);
                    return;
                }
            }
            if (z || this.uriResult.isLinks()) {
                this.currentPathSegment = this.pathSegments.remove(0);
                checkCount();
                if (!this.uriResult.isCount()) {
                    throw new UriSyntaxException(UriSyntaxException.INVALIDSEGMENT.addContent(this.currentPathSegment));
                }
                if (z) {
                    if (this.uriResult.isLinks()) {
                        this.uriResult.setUriType(UriType.URI50B);
                        return;
                    } else {
                        this.uriResult.setUriType(UriType.URI15);
                        return;
                    }
                }
                this.uriResult.setUriType(UriType.URI50A);
                return;
            }
            handleNavigationPathOptions();
            return;
        }
        throw new UriSyntaxException(UriSyntaxException.INVALIDPROPERTYTYPE.addContent(property.getType().getKind()));
    }

    private void addNavigationSegment(String str, EdmNavigationProperty edmNavigationProperty) throws EdmException, UriSyntaxException {
        EdmEntitySet relatedEntitySet = this.uriResult.getTargetEntitySet().getRelatedEntitySet(edmNavigationProperty);
        EdmEntityType entityType = relatedEntitySet.getEntityType();
        this.uriResult.setTargetEntitySet(relatedEntitySet);
        this.uriResult.setTargetType(entityType);
        NavigationSegmentImpl navigationSegmentImpl = new NavigationSegmentImpl();
        navigationSegmentImpl.setEntitySet(relatedEntitySet);
        navigationSegmentImpl.setNavigationProperty(edmNavigationProperty);
        if (str != null) {
            navigationSegmentImpl.setKeyPredicates(parseKey(str, entityType));
        }
        this.uriResult.addNavigationSegment(navigationSegmentImpl);
    }

    private void handlePropertyPath(EdmProperty edmProperty) throws UriNotMatchingException, EdmException, UriSyntaxException {
        this.uriResult.addProperty(edmProperty);
        EdmType type = edmProperty.getType();
        if (this.pathSegments.isEmpty()) {
            if (type.getKind() == EdmTypeKind.SIMPLE) {
                if (this.uriResult.getPropertyPath().size() == 1) {
                    this.uriResult.setUriType(UriType.URI5);
                } else {
                    this.uriResult.setUriType(UriType.URI4);
                }
            } else if (type.getKind() == EdmTypeKind.COMPLEX) {
                this.uriResult.setUriType(UriType.URI3);
            } else {
                throw new UriSyntaxException(UriSyntaxException.INVALIDPROPERTYTYPE.addContent(type.getKind()));
            }
            this.uriResult.setTargetType(type);
            return;
        }
        this.currentPathSegment = percentDecode(this.pathSegments.remove(0));
        int i = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$edm$EdmTypeKind[type.getKind().ordinal()];
        if (i != 1) {
            if (i == 2) {
                EdmProperty edmProperty2 = (EdmProperty) ((EdmComplexType) type).getProperty(this.currentPathSegment);
                if (edmProperty2 == null) {
                    throw new UriNotMatchingException(UriNotMatchingException.PROPERTYNOTFOUND.addContent(this.currentPathSegment));
                }
                handlePropertyPath(edmProperty2);
                return;
            }
            throw new UriSyntaxException(UriSyntaxException.INVALIDPROPERTYTYPE.addContent(type.getKind()));
        }
        if ("$value".equals(percentDecode(this.currentPathSegment))) {
            ensureLastSegment();
            this.uriResult.setValue(true);
            if (this.uriResult.getPropertyPath().size() == 1) {
                this.uriResult.setUriType(UriType.URI5);
            } else {
                this.uriResult.setUriType(UriType.URI4);
            }
            this.uriResult.setTargetType(type);
            return;
        }
        throw new UriSyntaxException(UriSyntaxException.INVALIDSEGMENT.addContent(this.currentPathSegment));
    }

    private void ensureLastSegment() throws UriSyntaxException {
        if (!this.pathSegments.isEmpty()) {
            throw new UriSyntaxException(UriSyntaxException.MUSTBELASTSEGMENT.addContent(this.currentPathSegment));
        }
    }

    private void checkCount() throws UriSyntaxException {
        if ("$count".equals(percentDecode(this.currentPathSegment))) {
            if (this.pathSegments.isEmpty()) {
                this.uriResult.setCount(true);
                return;
            }
            throw new UriSyntaxException(UriSyntaxException.MUSTBELASTSEGMENT.addContent(this.currentPathSegment));
        }
    }

    private ArrayList<KeyPredicate> parseKey(String str, EdmEntityType edmEntityType) throws EdmException, UriSyntaxException {
        EdmProperty next;
        List<EdmProperty> keyProperties = edmEntityType.getKeyProperties();
        ArrayList arrayList = new ArrayList();
        ArrayList<KeyPredicate> arrayList2 = new ArrayList<>();
        for (String str2 : splitKeyPredicate(str)) {
            Matcher matcher = NAMED_VALUE_PATTERN.matcher(str2);
            if (!matcher.matches()) {
                throw new UriSyntaxException(UriSyntaxException.INVALIDKEYPREDICATE.addContent(str));
            }
            String strPercentDecode = percentDecode(matcher.group(1));
            String strPercentDecode2 = percentDecode(matcher.group(2));
            if (strPercentDecode == null) {
                if (keyProperties.size() == 1) {
                    strPercentDecode = keyProperties.get(0).getName();
                } else {
                    throw new UriSyntaxException(UriSyntaxException.MISSINGKEYPREDICATENAME.addContent(str2));
                }
            }
            Iterator<EdmProperty> it2 = keyProperties.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!next.getName().equals(strPercentDecode));
            if (next == null) {
                throw new UriSyntaxException(UriSyntaxException.INVALIDKEYPREDICATE.addContent(str));
            }
            if (arrayList.contains(next)) {
                throw new UriSyntaxException(UriSyntaxException.DUPLICATEKEYNAMES.addContent(str));
            }
            arrayList.add(next);
            arrayList2.add(new KeyPredicateImpl(parseLiteral(strPercentDecode2, (EdmSimpleType) next.getType()).getLiteral(), next));
        }
        if (arrayList.size() == keyProperties.size()) {
            return arrayList2;
        }
        throw new UriSyntaxException(UriSyntaxException.INVALIDKEYPREDICATE.addContent(str));
    }

    private List<String> splitKeyPredicate(String str) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ('\'' == cCharAt) {
                z = !z;
                sb.append(cCharAt);
            } else if (',' == cCharAt && !z) {
                arrayList.add(sb.toString());
                sb = new StringBuilder();
            } else {
                sb.append(cCharAt);
            }
        }
        arrayList.add(sb.toString());
        return arrayList;
    }

    private void handleFunctionImport(EdmFunctionImport edmFunctionImport, String str, String str2) throws EdmException, UriNotMatchingException, UriSyntaxException {
        EdmTyped returnType = edmFunctionImport.getReturnType();
        EdmType type = returnType.getType();
        boolean z = returnType.getMultiplicity() == EdmMultiplicity.MANY;
        if (type.getKind() == EdmTypeKind.ENTITY && z) {
            handleEntitySet(edmFunctionImport.getEntitySet(), str2);
            return;
        }
        if (str != null) {
            throw new UriSyntaxException(UriSyntaxException.INVALIDSEGMENT.addContent(str));
        }
        this.uriResult.setTargetType(type);
        int i = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$edm$EdmTypeKind[type.getKind().ordinal()];
        if (i == 1) {
            this.uriResult.setUriType(z ? UriType.URI13 : UriType.URI14);
        } else if (i == 2) {
            this.uriResult.setUriType(z ? UriType.URI11 : UriType.URI12);
        } else if (i == 3) {
            this.uriResult.setUriType(UriType.URI10);
        } else {
            throw new UriSyntaxException(UriSyntaxException.INVALIDRETURNTYPE.addContent(type.getKind()));
        }
        if (!this.pathSegments.isEmpty() && this.uriResult.getUriType() == UriType.URI14) {
            String strRemove = this.pathSegments.remove(0);
            this.currentPathSegment = strRemove;
            if ("$value".equals(percentDecode(strRemove))) {
                this.uriResult.setValue(true);
            } else {
                throw new UriSyntaxException(UriSyntaxException.INVALIDSEGMENT.addContent(this.currentPathSegment));
            }
        }
        ensureLastSegment();
    }

    private void distributeQueryParameters(Map<String, List<String>> map) throws UriSyntaxException {
        boolean z;
        if (map.containsKey(ACCEPT_FORM_ENCODING)) {
            z = Boolean.parseBoolean(map.get(ACCEPT_FORM_ENCODING).get(0));
            map.remove(ACCEPT_FORM_ENCODING);
        } else {
            z = false;
        }
        for (String str : map.keySet()) {
            String strPercentDecode = percentDecode(str);
            List<String> list = map.get(str);
            if (list.size() >= 1) {
                String formEncodedValue = list.get(0);
                if (z) {
                    formEncodedValue = getFormEncodedValue(formEncodedValue);
                }
                if (strPercentDecode.startsWith(Constants.DOLLAR)) {
                    try {
                        SystemQueryOption systemQueryOptionValueOf = SystemQueryOption.valueOf(strPercentDecode);
                        if ("".equals(formEncodedValue)) {
                            throw new UriSyntaxException(UriSyntaxException.INVALIDNULLVALUE.addContent(str));
                        }
                        if (list.size() == 1 && !this.systemQueryOptions.containsKey(systemQueryOptionValueOf)) {
                            this.systemQueryOptions.put(systemQueryOptionValueOf, formEncodedValue);
                        } else {
                            throw new UriSyntaxException(UriSyntaxException.DUPLICATESYSTEMQUERYPARAMETES.addContent(str));
                        }
                    } catch (IllegalArgumentException e) {
                        throw new UriSyntaxException(UriSyntaxException.INVALIDSYSTEMQUERYOPTION.addContent(str), e);
                    }
                } else {
                    this.otherQueryParameters.put(strPercentDecode, formEncodedValue);
                }
            } else {
                throw new UriSyntaxException(UriSyntaxException.INVALIDNULLVALUE.addContent(str));
            }
        }
    }

    private String getFormEncodedValue(String str) {
        return str.contains("+") ? str.replaceAll("\\+", " ") : str;
    }

    private void checkSystemQueryOptionsCompatibility() throws UriSyntaxException {
        UriType uriType = this.uriResult.getUriType();
        for (SystemQueryOption systemQueryOption : this.systemQueryOptions.keySet()) {
            if (systemQueryOption == SystemQueryOption.$format && ((uriType == UriType.URI4 || uriType == UriType.URI5) && this.uriResult.isValue())) {
                throw new UriSyntaxException(UriSyntaxException.INCOMPATIBLESYSTEMQUERYOPTION.addContent(systemQueryOption));
            }
            if (!uriType.isCompatible(systemQueryOption)) {
                throw new UriSyntaxException(UriSyntaxException.INCOMPATIBLESYSTEMQUERYOPTION.addContent(systemQueryOption));
            }
        }
    }

    /* JADX INFO: renamed from: org.apache.olingo.odata2.core.uri.UriParserImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$olingo$odata2$api$edm$EdmTypeKind;
        static final /* synthetic */ int[] $SwitchMap$org$apache$olingo$odata2$core$uri$SystemQueryOption;

        static {
            int[] iArr = new int[SystemQueryOption.values().length];
            $SwitchMap$org$apache$olingo$odata2$core$uri$SystemQueryOption = iArr;
            try {
                iArr[SystemQueryOption.$format.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$SystemQueryOption[SystemQueryOption.$filter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$SystemQueryOption[SystemQueryOption.$inlinecount.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$SystemQueryOption[SystemQueryOption.$orderby.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$SystemQueryOption[SystemQueryOption.$skiptoken.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$SystemQueryOption[SystemQueryOption.$skip.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$SystemQueryOption[SystemQueryOption.$top.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$SystemQueryOption[SystemQueryOption.$expand.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$SystemQueryOption[SystemQueryOption.$select.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr2 = new int[EdmTypeKind.values().length];
            $SwitchMap$org$apache$olingo$odata2$api$edm$EdmTypeKind = iArr2;
            try {
                iArr2[EdmTypeKind.SIMPLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmTypeKind[EdmTypeKind.COMPLEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmTypeKind[EdmTypeKind.ENTITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private void handleSystemQueryOptions() throws EdmException, UriNotMatchingException, UriSyntaxException {
        for (SystemQueryOption systemQueryOption : this.systemQueryOptions.keySet()) {
            switch (AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$core$uri$SystemQueryOption[systemQueryOption.ordinal()]) {
                case 1:
                    handleSystemQueryOptionFormat(this.systemQueryOptions.get(SystemQueryOption.$format));
                    break;
                case 2:
                    handleSystemQueryOptionFilter(this.systemQueryOptions.get(SystemQueryOption.$filter));
                    break;
                case 3:
                    handleSystemQueryOptionInlineCount(this.systemQueryOptions.get(SystemQueryOption.$inlinecount));
                    break;
                case 4:
                    handleSystemQueryOptionOrderBy(this.systemQueryOptions.get(SystemQueryOption.$orderby));
                    break;
                case 5:
                    handleSystemQueryOptionSkipToken(this.systemQueryOptions.get(SystemQueryOption.$skiptoken));
                    break;
                case 6:
                    handleSystemQueryOptionSkip(this.systemQueryOptions.get(SystemQueryOption.$skip));
                    break;
                case 7:
                    handleSystemQueryOptionTop(this.systemQueryOptions.get(SystemQueryOption.$top));
                    break;
                case 8:
                    handleSystemQueryOptionExpand(this.systemQueryOptions.get(SystemQueryOption.$expand));
                    break;
                case 9:
                    handleSystemQueryOptionSelect(this.systemQueryOptions.get(SystemQueryOption.$select));
                    break;
                default:
                    throw new ODataRuntimeException("Invalid System Query Option " + systemQueryOption);
            }
        }
    }

    private void handleSystemQueryOptionFormat(String str) throws UriSyntaxException {
        this.uriResult.setFormat(str);
    }

    private void handleSystemQueryOptionFilter(String str) throws UriSyntaxException {
        EdmType targetType = this.uriResult.getTargetType();
        if (targetType instanceof EdmEntityType) {
            try {
                this.uriResult.setFilter(new FilterParserImpl((EdmEntityType) targetType).parseFilterString(str, true));
            } catch (ExpressionParserException e) {
                throw new UriSyntaxException(UriSyntaxException.INVALIDFILTEREXPRESSION.addContent(str), e);
            } catch (ODataMessageException e2) {
                throw new UriSyntaxException(UriSyntaxException.INVALIDFILTEREXPRESSION.addContent(str), e2);
            }
        }
    }

    private void handleSystemQueryOptionOrderBy(String str) throws UriSyntaxException {
        EdmType targetType = this.uriResult.getTargetType();
        if (targetType instanceof EdmEntityType) {
            try {
                this.uriResult.setOrderBy(parseOrderByString((EdmEntityType) targetType, str));
            } catch (ExpressionParserException e) {
                throw new UriSyntaxException(UriSyntaxException.INVALIDORDERBYEXPRESSION.addContent(str), e);
            } catch (ODataMessageException e2) {
                throw new UriSyntaxException(UriSyntaxException.INVALIDORDERBYEXPRESSION.addContent(str), e2);
            }
        }
    }

    private void handleSystemQueryOptionInlineCount(String str) throws UriSyntaxException {
        if ("allpages".equals(str)) {
            this.uriResult.setInlineCount(InlineCount.ALLPAGES);
        } else {
            if (IntegrityManager.INTEGRITY_TYPE_NONE.equals(str)) {
                this.uriResult.setInlineCount(InlineCount.NONE);
                return;
            }
            throw new UriSyntaxException(UriSyntaxException.INVALIDVALUE.addContent(str));
        }
    }

    private void handleSystemQueryOptionSkipToken(String str) throws UriSyntaxException {
        this.uriResult.setSkipToken(str);
    }

    private void handleSystemQueryOptionSkip(String str) throws UriSyntaxException {
        try {
            this.uriResult.setSkip(Integer.valueOf(str));
            if (str.startsWith("-")) {
                throw new UriSyntaxException(UriSyntaxException.INVALIDNEGATIVEVALUE.addContent(str));
            }
            if (str.startsWith("+")) {
                throw new UriSyntaxException(UriSyntaxException.INVALIDVALUE.addContent(str));
            }
        } catch (NumberFormatException e) {
            throw new UriSyntaxException(UriSyntaxException.INVALIDVALUE.addContent(str), e);
        }
    }

    private void handleSystemQueryOptionTop(String str) throws UriSyntaxException {
        try {
            this.uriResult.setTop(Integer.valueOf(str));
            if (str.startsWith("-")) {
                throw new UriSyntaxException(UriSyntaxException.INVALIDNEGATIVEVALUE.addContent(str));
            }
            if (str.startsWith("+")) {
                throw new UriSyntaxException(UriSyntaxException.INVALIDVALUE.addContent(str));
            }
        } catch (NumberFormatException e) {
            throw new UriSyntaxException(UriSyntaxException.INVALIDVALUE.addContent(str), e);
        }
    }

    private void handleSystemQueryOptionExpand(String str) throws EdmException, UriNotMatchingException, UriSyntaxException {
        ArrayList arrayList = new ArrayList();
        if (str.startsWith(",") || str.endsWith(",")) {
            throw new UriSyntaxException(UriSyntaxException.EMPTYSEGMENT);
        }
        for (String str2 : str.split(",")) {
            String strTrim = str2.trim();
            if ("".equals(strTrim)) {
                throw new UriSyntaxException(UriSyntaxException.EMPTYSEGMENT);
            }
            if (strTrim.startsWith("/") || strTrim.endsWith("/")) {
                throw new UriSyntaxException(UriSyntaxException.EMPTYSEGMENT);
            }
            ArrayList arrayList2 = new ArrayList();
            EdmEntitySet targetEntitySet = this.uriResult.getTargetEntitySet();
            for (String str3 : strTrim.split("/")) {
                if ("".equals(str3)) {
                    throw new UriSyntaxException(UriSyntaxException.EMPTYSEGMENT);
                }
                EdmTyped property = targetEntitySet.getEntityType().getProperty(str3);
                if (property == null) {
                    throw new UriNotMatchingException(UriNotMatchingException.PROPERTYNOTFOUND.addContent(str3));
                }
                if (property.getType().getKind() == EdmTypeKind.ENTITY) {
                    EdmNavigationProperty edmNavigationProperty = (EdmNavigationProperty) property;
                    targetEntitySet = targetEntitySet.getRelatedEntitySet(edmNavigationProperty);
                    NavigationPropertySegmentImpl navigationPropertySegmentImpl = new NavigationPropertySegmentImpl();
                    navigationPropertySegmentImpl.setNavigationProperty(edmNavigationProperty);
                    navigationPropertySegmentImpl.setTargetEntitySet(targetEntitySet);
                    arrayList2.add(navigationPropertySegmentImpl);
                } else {
                    throw new UriSyntaxException(UriSyntaxException.NONAVIGATIONPROPERTY.addContent(str3));
                }
            }
            arrayList.add(arrayList2);
        }
        this.uriResult.setExpand(arrayList);
    }

    private void handleSystemQueryOptionSelect(String str) throws EdmException, UriNotMatchingException, UriSyntaxException {
        ArrayList arrayList = new ArrayList();
        if (str.startsWith(",") || str.endsWith(",")) {
            throw new UriSyntaxException(UriSyntaxException.EMPTYSEGMENT);
        }
        for (String str2 : str.split(",")) {
            String strTrim = str2.trim();
            if ("".equals(strTrim)) {
                throw new UriSyntaxException(UriSyntaxException.EMPTYSEGMENT);
            }
            if (strTrim.startsWith("/") || strTrim.endsWith("/")) {
                throw new UriSyntaxException(UriSyntaxException.EMPTYSEGMENT);
            }
            SelectItemImpl selectItemImpl = new SelectItemImpl();
            EdmEntitySet targetEntitySet = this.uriResult.getTargetEntitySet();
            boolean z = false;
            for (String str3 : strTrim.split("/")) {
                if ("".equals(str3)) {
                    throw new UriSyntaxException(UriSyntaxException.EMPTYSEGMENT);
                }
                if (z) {
                    throw new UriSyntaxException(UriSyntaxException.INVALIDSEGMENT.addContent(strTrim));
                }
                if (MediaType.MEDIA_TYPE_WILDCARD.equals(str3)) {
                    selectItemImpl.setStar(true);
                    z = true;
                } else {
                    EdmTyped property = targetEntitySet.getEntityType().getProperty(str3);
                    if (property == null) {
                        throw new UriNotMatchingException(UriNotMatchingException.PROPERTYNOTFOUND.addContent(str3));
                    }
                    int i = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$edm$EdmTypeKind[property.getType().getKind().ordinal()];
                    if (i == 1 || i == 2) {
                        selectItemImpl.setProperty((EdmProperty) property);
                        z = true;
                    } else if (i == 3) {
                        EdmNavigationProperty edmNavigationProperty = (EdmNavigationProperty) property;
                        EdmEntitySet relatedEntitySet = targetEntitySet.getRelatedEntitySet(edmNavigationProperty);
                        NavigationPropertySegmentImpl navigationPropertySegmentImpl = new NavigationPropertySegmentImpl();
                        navigationPropertySegmentImpl.setNavigationProperty(edmNavigationProperty);
                        navigationPropertySegmentImpl.setTargetEntitySet(relatedEntitySet);
                        selectItemImpl.addNavigationPropertySegment(navigationPropertySegmentImpl);
                        targetEntitySet = relatedEntitySet;
                    } else {
                        throw new UriSyntaxException(UriSyntaxException.INVALIDPROPERTYTYPE);
                    }
                }
            }
            arrayList.add(selectItemImpl);
        }
        this.uriResult.setSelect(arrayList);
    }

    private void handleOtherQueryParameters() throws EdmException, UriSyntaxException {
        EdmFunctionImport functionImport = this.uriResult.getFunctionImport();
        if (functionImport != null) {
            for (String str : functionImport.getParameterNames()) {
                EdmParameter parameter = functionImport.getParameter(str);
                String strRemove = this.otherQueryParameters.remove(str);
                if (strRemove == null) {
                    if (parameter.getFacets() != null && parameter.getFacets().isNullable() != null && !parameter.getFacets().isNullable().booleanValue()) {
                        throw new UriSyntaxException(UriSyntaxException.MISSINGPARAMETER);
                    }
                } else {
                    this.uriResult.addFunctionImportParameter(str, parseLiteral(strRemove, (EdmSimpleType) parameter.getType()));
                }
            }
        }
        this.uriResult.setCustomQueryOptions(this.otherQueryParameters);
    }

    private EdmLiteral parseLiteral(String str, EdmSimpleType edmSimpleType) throws UriSyntaxException {
        try {
            EdmLiteral uriLiteral = this.simpleTypeFacade.parseUriLiteral(str);
            if (edmSimpleType.isCompatible(uriLiteral.getType())) {
                return uriLiteral;
            }
            throw new UriSyntaxException(UriSyntaxException.INCOMPATIBLELITERAL.addContent(str, edmSimpleType));
        } catch (EdmLiteralException e) {
            throw convertEdmLiteralException(e);
        }
    }

    private static UriSyntaxException convertEdmLiteralException(EdmLiteralException edmLiteralException) {
        MessageReference messageReference = edmLiteralException.getMessageReference();
        if (EdmLiteralException.LITERALFORMAT.equals(messageReference)) {
            return new UriSyntaxException(UriSyntaxException.LITERALFORMAT.addContent(messageReference.getContent()), edmLiteralException);
        }
        if (EdmLiteralException.NOTEXT.equals(messageReference)) {
            return new UriSyntaxException(UriSyntaxException.NOTEXT.addContent(messageReference.getContent()), edmLiteralException);
        }
        if (EdmLiteralException.UNKNOWNLITERAL.equals(messageReference)) {
            return new UriSyntaxException(UriSyntaxException.UNKNOWNLITERAL.addContent(messageReference.getContent()), edmLiteralException);
        }
        return new UriSyntaxException(ODataBadRequestException.COMMON, edmLiteralException);
    }

    private static List<String> copyPathSegmentList(List<PathSegment> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<PathSegment> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().getPath());
        }
        return arrayList;
    }

    private static String percentDecode(String str) throws UriSyntaxException {
        try {
            return Decoder.decode(str);
        } catch (RuntimeException e) {
            throw new UriSyntaxException(UriSyntaxException.URISYNTAX, e);
        }
    }

    @Override // org.apache.olingo.odata2.api.uri.UriParser
    public FilterExpression parseFilterString(EdmEntityType edmEntityType, String str) throws ODataMessageException {
        return new FilterParserImpl(edmEntityType).parseFilterString(str);
    }

    @Override // org.apache.olingo.odata2.api.uri.UriParser
    public OrderByExpression parseOrderByString(EdmEntityType edmEntityType, String str) throws ODataMessageException {
        return new OrderByParserImpl(edmEntityType).parseOrderByString(str);
    }

    @Override // org.apache.olingo.odata2.api.uri.UriParser
    public ExpandSelectTreeNode buildExpandSelectTree(List<SelectItem> list, List<ArrayList<NavigationPropertySegment>> list2) throws EdmException {
        return new ExpandSelectTreeCreator(list, list2).create();
    }

    @Override // org.apache.olingo.odata2.api.uri.UriParser
    protected PathSegment buildPathSegment(String str, Map<String, List<String>> map) {
        return new ODataPathSegmentImpl(str, map);
    }

    @Override // org.apache.olingo.odata2.api.uri.UriParser
    public List<KeyPredicate> getKeyFromEntityLink(EdmEntitySet edmEntitySet, String str, URI uri) throws ODataException {
        if (uri != null && str.startsWith(uri.toString())) {
            str = str.substring(uri.toString().length());
        }
        Matcher matcher = INITIAL_SEGMENT_PATTERN.matcher(str);
        if (!matcher.matches()) {
            throw new UriNotMatchingException(UriNotMatchingException.MATCHPROBLEM.addContent(str));
        }
        String strPercentDecode = percentDecode(matcher.group(1));
        if ((strPercentDecode == null && !edmEntitySet.getEntityContainer().isDefaultEntityContainer()) || (strPercentDecode != null && !strPercentDecode.equals(edmEntitySet.getEntityContainer().getName()))) {
            throw new UriNotMatchingException(UriNotMatchingException.CONTAINERNOTFOUND.addContent(strPercentDecode));
        }
        String strPercentDecode2 = percentDecode(matcher.group(2));
        if (!strPercentDecode2.equals(edmEntitySet.getName())) {
            throw new UriNotMatchingException(UriNotMatchingException.NOTFOUND.addContent(strPercentDecode2));
        }
        String strGroup = matcher.group(3);
        if (strGroup == null) {
            throw new UriSyntaxException(UriSyntaxException.ENTITYSETINSTEADOFENTITY.addContent(strPercentDecode2));
        }
        return parseKey(strGroup, edmEntitySet.getEntityType());
    }
}
