package org.apache.olingo.odata2.core;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.ODataDebugResponseWrapperCallback;
import org.apache.olingo.odata2.api.ODataService;
import org.apache.olingo.odata2.api.ODataServiceFactory;
import org.apache.olingo.odata2.api.ODataServiceVersion;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;
import org.apache.olingo.odata2.api.commons.ODataHttpMethod;
import org.apache.olingo.odata2.api.edm.EdmConcurrencyMode;
import org.apache.olingo.odata2.api.edm.EdmEntityType;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeKind;
import org.apache.olingo.odata2.api.exception.ODataBadRequestException;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.exception.ODataMethodNotAllowedException;
import org.apache.olingo.odata2.api.exception.ODataPreconditionRequiredException;
import org.apache.olingo.odata2.api.exception.ODataUnsupportedMediaTypeException;
import org.apache.olingo.odata2.api.processor.ODataContext;
import org.apache.olingo.odata2.api.processor.ODataProcessor;
import org.apache.olingo.odata2.api.processor.ODataRequest;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.api.processor.part.EntityLinkProcessor;
import org.apache.olingo.odata2.api.processor.part.EntityLinksProcessor;
import org.apache.olingo.odata2.api.processor.part.EntityMediaProcessor;
import org.apache.olingo.odata2.api.processor.part.EntityProcessor;
import org.apache.olingo.odata2.api.processor.part.EntitySetProcessor;
import org.apache.olingo.odata2.api.processor.part.EntitySimplePropertyValueProcessor;
import org.apache.olingo.odata2.api.processor.part.FunctionImportProcessor;
import org.apache.olingo.odata2.api.processor.part.FunctionImportValueProcessor;
import org.apache.olingo.odata2.api.uri.PathSegment;
import org.apache.olingo.odata2.api.uri.UriInfo;
import org.apache.olingo.odata2.core.commons.ContentType;
import org.apache.olingo.odata2.core.debug.ODataDebugResponseWrapper;
import org.apache.olingo.odata2.core.exception.ODataRuntimeException;
import org.apache.olingo.odata2.core.rest.ODataExceptionWrapper;
import org.apache.olingo.odata2.core.uri.UriInfoImpl;
import org.apache.olingo.odata2.core.uri.UriParserImpl;
import org.apache.olingo.odata2.core.uri.UriType;

/* JADX INFO: loaded from: classes5.dex */
public class ODataRequestHandler {
    private final ODataContext context;
    private final ODataService service;
    private final ODataServiceFactory serviceFactory;

    public ODataRequestHandler(ODataServiceFactory oDataServiceFactory, ODataService oDataService, ODataContext oDataContext) {
        this.serviceFactory = oDataServiceFactory;
        this.service = oDataService;
        this.context = oDataContext;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0073 A[Catch: Exception -> 0x011a, TRY_ENTER, TryCatch #2 {Exception -> 0x011a, blocks: (B:4:0x0051, B:16:0x007a, B:15:0x0073), top: B:60:0x0051 }] */
    public ODataResponse handle(ODataRequest oDataRequest) {
        UriInfoImpl uriInfoImpl;
        ODataResponse oDataResponseWrapInExceptionResponse;
        int iStartRuntimeMeasurement = this.context.startRuntimeMeasurement("ODataRequestHandler", "handle");
        Exception exc = null;
        try {
            UriParserImpl uriParserImpl = new UriParserImpl(this.service.getEntityDataModel());
            Dispatcher dispatcher = new Dispatcher(this.serviceFactory, this.service);
            String serverDataServiceVersion = getServerDataServiceVersion();
            validateDataServiceVersion(serverDataServiceVersion, this.context.getRequestHeader("DataServiceVersion"));
            List<PathSegment> oDataSegments = this.context.getPathInfo().getODataSegments();
            int iStartRuntimeMeasurement2 = this.context.startRuntimeMeasurement("UriParserImpl", "parse");
            UriInfoImpl uriInfoImpl2 = (UriInfoImpl) uriParserImpl.parseAll(oDataSegments, oDataRequest.getAllQueryParameters());
            try {
                this.context.stopRuntimeMeasurement(iStartRuntimeMeasurement2);
                ODataHttpMethod method = oDataRequest.getMethod();
                validateMethodAndUri(method, uriInfoImpl2);
                if (method == ODataHttpMethod.POST) {
                    checkRequestContentType(uriInfoImpl2, oDataRequest.getContentType());
                } else {
                    try {
                        if (method == ODataHttpMethod.PUT || method == ODataHttpMethod.PATCH || method == ODataHttpMethod.MERGE) {
                            checkRequestContentType(uriInfoImpl2, oDataRequest.getContentType());
                        }
                    } catch (Exception e) {
                        exc = e;
                        uriInfoImpl = uriInfoImpl2;
                        oDataResponseWrapInExceptionResponse = new ODataExceptionWrapper(this.context, oDataRequest.getQueryParameters(), oDataRequest.getAcceptHeaders()).wrapInExceptionResponse(exc);
                    }
                }
                ContentType contentTypeDoContentNegotiation = new ContentNegotiator().doContentNegotiation(oDataRequest, uriInfoImpl2, getSupportedContentTypes(uriInfoImpl2, method));
                checkConditions(method, uriInfoImpl2, this.context.getRequestHeader("If-Match"), this.context.getRequestHeader("If-None-Match"), this.context.getRequestHeader("If-Modified-Since"), this.context.getRequestHeader("If-Unmodified-Since"));
                uriInfoImpl = uriInfoImpl2;
                try {
                    int iStartRuntimeMeasurement3 = this.context.startRuntimeMeasurement("Dispatcher", "dispatch");
                    ODataResponse oDataResponseDispatch = dispatcher.dispatch(method, uriInfoImpl, oDataRequest.getBody(), oDataRequest.getContentType(), contentTypeDoContentNegotiation.toContentTypeString());
                    this.context.stopRuntimeMeasurement(iStartRuntimeMeasurement3);
                    ODataResponse.ODataResponseBuilder oDataResponseBuilderFromResponse = ODataResponse.fromResponse(oDataResponseDispatch);
                    UriType uriType = uriInfoImpl.getUriType();
                    String idLiteral = (method == ODataHttpMethod.POST && (uriType == UriType.URI1 || uriType == UriType.URI6B)) ? oDataResponseDispatch.getIdLiteral() : null;
                    HttpStatusCodes statusCode = getStatusCode(oDataResponseDispatch, method, uriType);
                    ODataResponse.ODataResponseBuilder oDataResponseBuilderStatus = oDataResponseBuilderFromResponse.idLiteral(idLiteral).status(statusCode);
                    if (!oDataResponseDispatch.containsHeader("DataServiceVersion")) {
                        oDataResponseBuilderStatus = oDataResponseBuilderStatus.header("DataServiceVersion", serverDataServiceVersion);
                    }
                    if (!HttpStatusCodes.NO_CONTENT.equals(statusCode) && !oDataResponseDispatch.containsHeader("Content-Type")) {
                        oDataResponseBuilderStatus.header("Content-Type", contentTypeDoContentNegotiation.toContentTypeString());
                    }
                    oDataResponseWrapInExceptionResponse = oDataResponseBuilderStatus.build();
                } catch (Exception e2) {
                    e = e2;
                    exc = e;
                    oDataResponseWrapInExceptionResponse = new ODataExceptionWrapper(this.context, oDataRequest.getQueryParameters(), oDataRequest.getAcceptHeaders()).wrapInExceptionResponse(exc);
                }
            } catch (Exception e3) {
                e = e3;
                uriInfoImpl = uriInfoImpl2;
            }
        } catch (Exception e4) {
            e = e4;
            uriInfoImpl = null;
        }
        ODataResponse oDataResponse = oDataResponseWrapInExceptionResponse;
        Exception exc2 = exc;
        UriInfoImpl uriInfoImpl3 = uriInfoImpl;
        this.context.stopRuntimeMeasurement(iStartRuntimeMeasurement);
        if (!this.context.isInDebugMode()) {
            return oDataResponse;
        }
        String queryDebugValue = getQueryDebugValue(oDataRequest.getQueryParameters());
        if (queryDebugValue == null) {
            ODataDebugResponseWrapperCallback oDataDebugResponseWrapperCallback = (ODataDebugResponseWrapperCallback) this.context.getServiceFactory().getCallback(ODataDebugResponseWrapperCallback.class);
            return oDataDebugResponseWrapperCallback == null ? oDataResponse : oDataDebugResponseWrapperCallback.handle(this.context, oDataRequest, oDataResponse, uriInfoImpl3, exc2);
        }
        return new ODataDebugResponseWrapper(this.context, oDataResponse, uriInfoImpl3, exc2, queryDebugValue).wrapResponse();
    }

    private HttpStatusCodes getStatusCode(ODataResponse oDataResponse, ODataHttpMethod oDataHttpMethod, UriType uriType) {
        if (oDataResponse.getStatus() == null) {
            if (oDataHttpMethod == ODataHttpMethod.POST) {
                if (uriType == UriType.URI9) {
                    return HttpStatusCodes.OK;
                }
                if (uriType == UriType.URI7B) {
                    return HttpStatusCodes.NO_CONTENT;
                }
                return HttpStatusCodes.CREATED;
            }
            if (oDataHttpMethod == ODataHttpMethod.PUT || oDataHttpMethod == ODataHttpMethod.PATCH || oDataHttpMethod == ODataHttpMethod.MERGE || oDataHttpMethod == ODataHttpMethod.DELETE) {
                return HttpStatusCodes.NO_CONTENT;
            }
            return HttpStatusCodes.OK;
        }
        return oDataResponse.getStatus();
    }

    private String getServerDataServiceVersion() throws ODataException {
        return this.service.getVersion() == null ? ODataServiceVersion.V20 : this.service.getVersion();
    }

    private static void validateDataServiceVersion(String str, String str2) throws ODataException {
        if (str2 != null) {
            try {
                if (!ODataServiceVersion.validateDataServiceVersion(str2) || ODataServiceVersion.isBiggerThan(str2, str)) {
                    throw new ODataBadRequestException(ODataBadRequestException.VERSIONERROR.addContent(str2));
                }
            } catch (IllegalArgumentException e) {
                throw new ODataBadRequestException(ODataBadRequestException.PARSEVERSIONERROR.addContent(str2), e);
            }
        }
    }

    private static void validateMethodAndUri(ODataHttpMethod oDataHttpMethod, UriInfoImpl uriInfoImpl) throws ODataException {
        validateUriMethod(oDataHttpMethod, uriInfoImpl);
        checkFunctionImport(oDataHttpMethod, uriInfoImpl);
        if (oDataHttpMethod != ODataHttpMethod.GET) {
            checkNotGetSystemQueryOptions(oDataHttpMethod, uriInfoImpl);
            checkNumberOfNavigationSegments(uriInfoImpl);
            checkProperty(oDataHttpMethod, uriInfoImpl);
        }
    }

    /* JADX INFO: renamed from: org.apache.olingo.odata2.core.ODataRequestHandler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$olingo$odata2$core$uri$UriType;

        static {
            int[] iArr = new int[UriType.values().length];
            $SwitchMap$org$apache$olingo$odata2$core$uri$UriType = iArr;
            try {
                iArr[UriType.URI0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI8.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI15.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI50A.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI50B.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI1.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI6B.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI7B.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI2.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI6A.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI7A.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI3.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI4.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI5.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI9.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI10.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI11.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI12.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI13.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI14.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI17.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    private static void validateUriMethod(ODataHttpMethod oDataHttpMethod, UriInfoImpl uriInfoImpl) throws ODataException {
        switch (AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$core$uri$UriType[uriInfoImpl.getUriType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                if (oDataHttpMethod != ODataHttpMethod.GET) {
                    throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                }
                return;
            case 7:
            case 8:
            case 9:
                if (oDataHttpMethod != ODataHttpMethod.GET && oDataHttpMethod != ODataHttpMethod.POST) {
                    throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                }
                return;
            case 10:
            case 11:
            case 12:
                if (oDataHttpMethod != ODataHttpMethod.GET && oDataHttpMethod != ODataHttpMethod.PUT && oDataHttpMethod != ODataHttpMethod.DELETE && oDataHttpMethod != ODataHttpMethod.PATCH && oDataHttpMethod != ODataHttpMethod.MERGE) {
                    throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                }
                return;
            case 13:
                if (oDataHttpMethod != ODataHttpMethod.GET && oDataHttpMethod != ODataHttpMethod.PUT && oDataHttpMethod != ODataHttpMethod.PATCH && oDataHttpMethod != ODataHttpMethod.MERGE) {
                    throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                }
                return;
            case 14:
            case 15:
                if (oDataHttpMethod != ODataHttpMethod.GET && oDataHttpMethod != ODataHttpMethod.PUT && oDataHttpMethod != ODataHttpMethod.DELETE && oDataHttpMethod != ODataHttpMethod.PATCH && oDataHttpMethod != ODataHttpMethod.MERGE) {
                    throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                }
                if (oDataHttpMethod == ODataHttpMethod.DELETE && !uriInfoImpl.isValue()) {
                    throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                }
                return;
            case 16:
                if (oDataHttpMethod != ODataHttpMethod.POST) {
                    throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                }
                return;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return;
            case 22:
                if (oDataHttpMethod != ODataHttpMethod.GET && oDataHttpMethod != ODataHttpMethod.PUT && oDataHttpMethod != ODataHttpMethod.DELETE) {
                    throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                }
                if (uriInfoImpl.getFormat() != null) {
                    throw new ODataBadRequestException(ODataBadRequestException.INVALID_SYNTAX);
                }
                return;
            default:
                throw new ODataRuntimeException("Unknown or not implemented URI type: " + uriInfoImpl.getUriType());
        }
    }

    private static void checkFunctionImport(ODataHttpMethod oDataHttpMethod, UriInfoImpl uriInfoImpl) throws ODataException {
        if (uriInfoImpl.getFunctionImport() != null && uriInfoImpl.getFunctionImport().getHttpMethod() != null && !uriInfoImpl.getFunctionImport().getHttpMethod().equals(oDataHttpMethod.toString())) {
            throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
        }
    }

    private static void checkNotGetSystemQueryOptions(ODataHttpMethod oDataHttpMethod, UriInfoImpl uriInfoImpl) throws ODataException {
        int i = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$core$uri$UriType[uriInfoImpl.getUriType().ordinal()];
        if (i != 22) {
            switch (i) {
                case 7:
                case 8:
                    if (uriInfoImpl.getFormat() != null || uriInfoImpl.getFilter() != null || uriInfoImpl.getInlineCount() != null || uriInfoImpl.getOrderBy() != null || uriInfoImpl.getSkipToken() != null || uriInfoImpl.getSkip() != null || uriInfoImpl.getTop() != null || !uriInfoImpl.getExpand().isEmpty() || !uriInfoImpl.getSelect().isEmpty()) {
                        throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                    }
                    return;
                case 9:
                    if (uriInfoImpl.getFormat() != null || uriInfoImpl.getFilter() != null || uriInfoImpl.getInlineCount() != null || uriInfoImpl.getOrderBy() != null || uriInfoImpl.getSkipToken() != null || uriInfoImpl.getSkip() != null || uriInfoImpl.getTop() != null) {
                        throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                    }
                    return;
                case 10:
                    if (uriInfoImpl.getFormat() != null || !uriInfoImpl.getExpand().isEmpty() || !uriInfoImpl.getSelect().isEmpty()) {
                        throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                    }
                    if (oDataHttpMethod == ODataHttpMethod.DELETE && uriInfoImpl.getFilter() != null) {
                        throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                    }
                    return;
                default:
                    switch (i) {
                        case 12:
                            if (uriInfoImpl.getFormat() != null || uriInfoImpl.getFilter() != null) {
                                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                            }
                            return;
                        case 13:
                            if (uriInfoImpl.getFormat() != null) {
                                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                            }
                            return;
                        case 14:
                        case 15:
                            if ((oDataHttpMethod == ODataHttpMethod.PUT || oDataHttpMethod == ODataHttpMethod.PATCH || oDataHttpMethod == ODataHttpMethod.MERGE) && !uriInfoImpl.isValue() && uriInfoImpl.getFormat() != null) {
                                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                            }
                            return;
                        default:
                            return;
                    }
            }
        }
        if (uriInfoImpl.getFormat() != null || uriInfoImpl.getFilter() != null) {
            throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
        }
    }

    private static void checkNumberOfNavigationSegments(UriInfoImpl uriInfoImpl) throws ODataException {
        int i = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$core$uri$UriType[uriInfoImpl.getUriType().ordinal()];
        if (i != 7 && i != 8 && i != 9) {
            if (i != 22) {
                switch (i) {
                    case 12:
                        break;
                    case 13:
                    case 14:
                    case 15:
                        break;
                    default:
                        return;
                }
            }
            if (!uriInfoImpl.getNavigationSegments().isEmpty()) {
                throw new ODataBadRequestException(ODataBadRequestException.NOTSUPPORTED);
            }
            return;
        }
        if (uriInfoImpl.getNavigationSegments().size() > 1) {
            throw new ODataBadRequestException(ODataBadRequestException.NOTSUPPORTED);
        }
    }

    private static void checkProperty(ODataHttpMethod oDataHttpMethod, UriInfoImpl uriInfoImpl) throws ODataException {
        if (uriInfoImpl.getUriType() == UriType.URI4 || uriInfoImpl.getUriType() == UriType.URI5) {
            if (isPropertyKey(uriInfoImpl) || (oDataHttpMethod == ODataHttpMethod.DELETE && !isPropertyNullable(getProperty(uriInfoImpl)))) {
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            }
        }
    }

    private static EdmProperty getProperty(UriInfo uriInfo) {
        List<EdmProperty> propertyPath = uriInfo.getPropertyPath();
        if (propertyPath == null || propertyPath.isEmpty()) {
            return null;
        }
        return propertyPath.get(propertyPath.size() - 1);
    }

    private static boolean isPropertyKey(UriInfo uriInfo) throws EdmException {
        return uriInfo.getTargetEntitySet().getEntityType().getKeyProperties().contains(getProperty(uriInfo));
    }

    private static boolean isPropertyNullable(EdmProperty edmProperty) throws EdmException {
        if (edmProperty != null) {
            return edmProperty.getFacets() == null || edmProperty.getFacets().isNullable().booleanValue();
        }
        return false;
    }

    private void checkRequestContentType(UriInfoImpl uriInfoImpl, String str) throws ODataException {
        List<ContentType> supportedContentTypes;
        Class<? extends ODataProcessor> clsMapUriTypeToProcessorFeature = Dispatcher.mapUriTypeToProcessorFeature(uriInfoImpl);
        if (clsMapUriTypeToProcessorFeature == FunctionImportProcessor.class || clsMapUriTypeToProcessorFeature == FunctionImportValueProcessor.class) {
            return;
        }
        if (clsMapUriTypeToProcessorFeature == EntitySetProcessor.class) {
            clsMapUriTypeToProcessorFeature = uriInfoImpl.getTargetEntitySet().getEntityType().hasStream() ? EntityMediaProcessor.class : EntityProcessor.class;
        } else if (clsMapUriTypeToProcessorFeature == EntityLinksProcessor.class) {
            clsMapUriTypeToProcessorFeature = EntityLinkProcessor.class;
        }
        ContentType contentType = ContentType.parse(str);
        if (contentType == null || contentType.hasWildcard()) {
            throw new ODataUnsupportedMediaTypeException(ODataUnsupportedMediaTypeException.NOT_SUPPORTED.addContent(contentType));
        }
        if (clsMapUriTypeToProcessorFeature == EntitySimplePropertyValueProcessor.class) {
            supportedContentTypes = getSupportedContentTypes(getProperty(uriInfoImpl));
        } else {
            supportedContentTypes = getSupportedContentTypes(clsMapUriTypeToProcessorFeature);
        }
        if (!hasMatchingContentType(contentType, supportedContentTypes)) {
            throw new ODataUnsupportedMediaTypeException(ODataUnsupportedMediaTypeException.NOT_SUPPORTED.addContent(contentType));
        }
    }

    private static boolean hasMatchingContentType(ContentType contentType, List<ContentType> list) {
        ContentType contentTypeReceiveWithCharsetParameter = contentType.receiveWithCharsetParameter(ContentType.CHARSET_UTF_8);
        if (contentTypeReceiveWithCharsetParameter.getODataFormat() == ContentType.ODataFormat.CUSTOM || contentTypeReceiveWithCharsetParameter.getODataFormat() == ContentType.ODataFormat.MIME) {
            return contentTypeReceiveWithCharsetParameter.hasCompatible(list);
        }
        return contentTypeReceiveWithCharsetParameter.hasMatch(list);
    }

    private static List<ContentType> getSupportedContentTypes(EdmProperty edmProperty) throws EdmException {
        if (edmProperty == null) {
            return null;
        }
        if (edmProperty.getType() == EdmSimpleTypeKind.Binary.getEdmSimpleTypeInstance()) {
            return Collections.singletonList(edmProperty.getMimeType() == null ? ContentType.WILDCARD : ContentType.create(edmProperty.getMimeType()));
        }
        return Arrays.asList(ContentType.TEXT_PLAIN, ContentType.TEXT_PLAIN_CS_UTF_8);
    }

    private List<String> getSupportedContentTypes(UriInfoImpl uriInfoImpl, ODataHttpMethod oDataHttpMethod) throws ODataException {
        Class<? extends ODataProcessor> clsMapUriTypeToProcessorFeature = Dispatcher.mapUriTypeToProcessorFeature(uriInfoImpl);
        UriType uriType = uriInfoImpl.getUriType();
        if (uriType == UriType.URI11) {
            clsMapUriTypeToProcessorFeature = EntitySetProcessor.class;
        } else if (uriType == UriType.URI10) {
            clsMapUriTypeToProcessorFeature = EntityProcessor.class;
        } else if (ODataHttpMethod.POST.equals(oDataHttpMethod) && (uriType == UriType.URI1 || uriType == UriType.URI6B)) {
            clsMapUriTypeToProcessorFeature = EntityProcessor.class;
        }
        return this.service.getSupportedContentTypes(clsMapUriTypeToProcessorFeature);
    }

    private List<ContentType> getSupportedContentTypes(Class<? extends ODataProcessor> cls) throws ODataException {
        return ContentType.createAsCustom(this.service.getSupportedContentTypes(cls));
    }

    private static void checkConditions(ODataHttpMethod oDataHttpMethod, UriInfoImpl uriInfoImpl, String str, String str2, String str3, String str4) throws ODataException {
        if ((oDataHttpMethod == ODataHttpMethod.PUT || oDataHttpMethod == ODataHttpMethod.PATCH || oDataHttpMethod == ODataHttpMethod.MERGE || oDataHttpMethod == ODataHttpMethod.DELETE) && str == null && str2 == null && str3 == null && str4 == null && checkUriType(uriInfoImpl.getUriType()) && hasConcurrencyControl(uriInfoImpl.getTargetEntitySet().getEntityType())) {
            throw new ODataPreconditionRequiredException(ODataPreconditionRequiredException.COMMON);
        }
    }

    private static boolean checkUriType(UriType uriType) {
        return uriType == UriType.URI2 || uriType == UriType.URI6A || uriType == UriType.URI3 || uriType == UriType.URI4 || uriType == UriType.URI5 || uriType == UriType.URI17;
    }

    private static boolean hasConcurrencyControl(EdmEntityType edmEntityType) throws EdmException {
        Iterator<String> it2 = edmEntityType.getPropertyNames().iterator();
        while (it2.hasNext()) {
            EdmFacets facets = ((EdmProperty) edmEntityType.getProperty(it2.next())).getFacets();
            if (facets != null && facets.getConcurrencyMode() != null && facets.getConcurrencyMode() == EdmConcurrencyMode.Fixed) {
                return true;
            }
        }
        return false;
    }

    private static String getQueryDebugValue(Map<String, String> map) {
        String str = map.get(ODataDebugResponseWrapper.ODATA_DEBUG_QUERY_PARAMETER);
        if (ODataDebugResponseWrapper.ODATA_DEBUG_JSON.equals(str) || "html".equals(str) || ODataDebugResponseWrapper.ODATA_DEBUG_DOWNLOAD.equals(str)) {
            return str;
        }
        return null;
    }
}
