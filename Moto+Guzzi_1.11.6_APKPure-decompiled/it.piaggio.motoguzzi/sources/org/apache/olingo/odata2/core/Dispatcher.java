package org.apache.olingo.odata2.core;

import java.io.InputStream;
import org.apache.olingo.odata2.api.ODataService;
import org.apache.olingo.odata2.api.ODataServiceFactory;
import org.apache.olingo.odata2.api.commons.ODataHttpMethod;
import org.apache.olingo.odata2.api.exception.ODataBadRequestException;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.exception.ODataMethodNotAllowedException;
import org.apache.olingo.odata2.api.processor.ODataProcessor;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.api.processor.part.BatchProcessor;
import org.apache.olingo.odata2.api.processor.part.EntityComplexPropertyProcessor;
import org.apache.olingo.odata2.api.processor.part.EntityLinkProcessor;
import org.apache.olingo.odata2.api.processor.part.EntityLinksProcessor;
import org.apache.olingo.odata2.api.processor.part.EntityMediaProcessor;
import org.apache.olingo.odata2.api.processor.part.EntityProcessor;
import org.apache.olingo.odata2.api.processor.part.EntitySetProcessor;
import org.apache.olingo.odata2.api.processor.part.EntitySimplePropertyProcessor;
import org.apache.olingo.odata2.api.processor.part.EntitySimplePropertyValueProcessor;
import org.apache.olingo.odata2.api.processor.part.FunctionImportProcessor;
import org.apache.olingo.odata2.api.processor.part.FunctionImportValueProcessor;
import org.apache.olingo.odata2.api.processor.part.MetadataProcessor;
import org.apache.olingo.odata2.api.processor.part.ServiceDocumentProcessor;
import org.apache.olingo.odata2.core.batch.BatchHandlerImpl;
import org.apache.olingo.odata2.core.exception.ODataRuntimeException;
import org.apache.olingo.odata2.core.uri.UriInfoImpl;
import org.apache.olingo.odata2.core.uri.UriType;

/* JADX INFO: loaded from: classes5.dex */
public class Dispatcher {
    private final ODataService service;
    private final ODataServiceFactory serviceFactory;

    public Dispatcher(ODataServiceFactory oDataServiceFactory, ODataService oDataService) {
        this.service = oDataService;
        this.serviceFactory = oDataServiceFactory;
    }

    /* JADX INFO: renamed from: org.apache.olingo.odata2.core.Dispatcher$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod;
        static final /* synthetic */ int[] $SwitchMap$org$apache$olingo$odata2$core$uri$UriType;

        static {
            int[] iArr = new int[UriType.values().length];
            $SwitchMap$org$apache$olingo$odata2$core$uri$UriType = iArr;
            try {
                iArr[UriType.URI0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI6B.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI2.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI3.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI4.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI5.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI6A.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI7A.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI7B.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI8.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI9.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI10.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI11.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI12.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI13.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI14.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI15.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI16.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI17.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI50A.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$UriType[UriType.URI50B.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            int[] iArr2 = new int[ODataHttpMethod.values().length];
            $SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod = iArr2;
            try {
                iArr2[ODataHttpMethod.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[ODataHttpMethod.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[ODataHttpMethod.PUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[ODataHttpMethod.PATCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[ODataHttpMethod.MERGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[ODataHttpMethod.DELETE.ordinal()] = 6;
            } catch (NoSuchFieldError unused28) {
            }
        }
    }

    public ODataResponse dispatch(ODataHttpMethod oDataHttpMethod, UriInfoImpl uriInfoImpl, InputStream inputStream, String str, String str2) throws ODataException {
        switch (AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$core$uri$UriType[uriInfoImpl.getUriType().ordinal()]) {
            case 1:
                if (oDataHttpMethod == ODataHttpMethod.GET) {
                    return this.service.getServiceDocumentProcessor().readServiceDocument(uriInfoImpl, str2);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 2:
            case 3:
                int i = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[oDataHttpMethod.ordinal()];
                if (i == 1) {
                    return this.service.getEntitySetProcessor().readEntitySet(uriInfoImpl, str2);
                }
                if (i == 2) {
                    return this.service.getEntitySetProcessor().createEntity(uriInfoImpl, inputStream, str, str2);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 4:
                int i2 = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[oDataHttpMethod.ordinal()];
                if (i2 == 1) {
                    return this.service.getEntityProcessor().readEntity(uriInfoImpl, str2);
                }
                if (i2 == 3) {
                    return this.service.getEntityProcessor().updateEntity(uriInfoImpl, inputStream, str, false, str2);
                }
                if (i2 == 4 || i2 == 5) {
                    return this.service.getEntityProcessor().updateEntity(uriInfoImpl, inputStream, str, true, str2);
                }
                if (i2 == 6) {
                    return this.service.getEntityProcessor().deleteEntity(uriInfoImpl, str2);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 5:
                int i3 = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[oDataHttpMethod.ordinal()];
                if (i3 == 1) {
                    return this.service.getEntityComplexPropertyProcessor().readEntityComplexProperty(uriInfoImpl, str2);
                }
                if (i3 == 3) {
                    return this.service.getEntityComplexPropertyProcessor().updateEntityComplexProperty(uriInfoImpl, inputStream, str, false, str2);
                }
                if (i3 == 4 || i3 == 5) {
                    return this.service.getEntityComplexPropertyProcessor().updateEntityComplexProperty(uriInfoImpl, inputStream, str, true, str2);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 6:
            case 7:
                int i4 = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[oDataHttpMethod.ordinal()];
                if (i4 == 1) {
                    if (uriInfoImpl.isValue()) {
                        return this.service.getEntitySimplePropertyValueProcessor().readEntitySimplePropertyValue(uriInfoImpl, str2);
                    }
                    return this.service.getEntitySimplePropertyProcessor().readEntitySimpleProperty(uriInfoImpl, str2);
                }
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    if (uriInfoImpl.isValue()) {
                        return this.service.getEntitySimplePropertyValueProcessor().updateEntitySimplePropertyValue(uriInfoImpl, inputStream, str, str2);
                    }
                    return this.service.getEntitySimplePropertyProcessor().updateEntitySimpleProperty(uriInfoImpl, inputStream, str, str2);
                }
                if (i4 == 6) {
                    if (uriInfoImpl.isValue()) {
                        return this.service.getEntitySimplePropertyValueProcessor().deleteEntitySimplePropertyValue(uriInfoImpl, str2);
                    }
                    throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 8:
                int i5 = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[oDataHttpMethod.ordinal()];
                if (i5 == 1) {
                    return this.service.getEntityProcessor().readEntity(uriInfoImpl, str2);
                }
                if (i5 == 3 || i5 == 4 || i5 == 5 || i5 == 6) {
                    throw new ODataBadRequestException(ODataBadRequestException.NOTSUPPORTED);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 9:
                int i6 = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[oDataHttpMethod.ordinal()];
                if (i6 == 1) {
                    return this.service.getEntityLinkProcessor().readEntityLink(uriInfoImpl, str2);
                }
                if (i6 == 3 || i6 == 4 || i6 == 5) {
                    return this.service.getEntityLinkProcessor().updateEntityLink(uriInfoImpl, inputStream, str, str2);
                }
                if (i6 == 6) {
                    return this.service.getEntityLinkProcessor().deleteEntityLink(uriInfoImpl, str2);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 10:
                int i7 = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[oDataHttpMethod.ordinal()];
                if (i7 == 1) {
                    return this.service.getEntityLinksProcessor().readEntityLinks(uriInfoImpl, str2);
                }
                if (i7 == 2) {
                    return this.service.getEntityLinksProcessor().createEntityLink(uriInfoImpl, inputStream, str, str2);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 11:
                if (oDataHttpMethod == ODataHttpMethod.GET) {
                    return this.service.getMetadataProcessor().readMetadata(uriInfoImpl, str2);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 12:
                if (oDataHttpMethod == ODataHttpMethod.POST) {
                    return this.service.getBatchProcessor().executeBatch(new BatchHandlerImpl(this.serviceFactory, this.service), str, inputStream);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 13:
            case 14:
            case 15:
            case 16:
                return this.service.getFunctionImportProcessor().executeFunctionImport(uriInfoImpl, str2);
            case 17:
                if (uriInfoImpl.isValue()) {
                    return this.service.getFunctionImportValueProcessor().executeFunctionImportValue(uriInfoImpl, str2);
                }
                return this.service.getFunctionImportProcessor().executeFunctionImport(uriInfoImpl, str2);
            case 18:
                if (oDataHttpMethod == ODataHttpMethod.GET) {
                    return this.service.getEntitySetProcessor().countEntitySet(uriInfoImpl, str2);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 19:
                if (oDataHttpMethod == ODataHttpMethod.GET) {
                    return this.service.getEntityProcessor().existsEntity(uriInfoImpl, str2);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 20:
                int i8 = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$commons$ODataHttpMethod[oDataHttpMethod.ordinal()];
                if (i8 == 1) {
                    return this.service.getEntityMediaProcessor().readEntityMedia(uriInfoImpl, str2);
                }
                if (i8 == 3) {
                    return this.service.getEntityMediaProcessor().updateEntityMedia(uriInfoImpl, inputStream, str, str2);
                }
                if (i8 == 6) {
                    return this.service.getEntityMediaProcessor().deleteEntityMedia(uriInfoImpl, str2);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 21:
                if (oDataHttpMethod == ODataHttpMethod.GET) {
                    return this.service.getEntityLinkProcessor().existsEntityLink(uriInfoImpl, str2);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            case 22:
                if (oDataHttpMethod == ODataHttpMethod.GET) {
                    return this.service.getEntityLinksProcessor().countEntityLinks(uriInfoImpl, str2);
                }
                throw new ODataMethodNotAllowedException(ODataMethodNotAllowedException.DISPATCH);
            default:
                throw new ODataRuntimeException("Unknown or not implemented URI type: " + uriInfoImpl.getUriType());
        }
    }

    protected static Class<? extends ODataProcessor> mapUriTypeToProcessorFeature(UriInfoImpl uriInfoImpl) {
        switch (AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$core$uri$UriType[uriInfoImpl.getUriType().ordinal()]) {
            case 1:
                return ServiceDocumentProcessor.class;
            case 2:
            case 3:
            case 18:
                return EntitySetProcessor.class;
            case 4:
            case 8:
            case 19:
                return EntityProcessor.class;
            case 5:
                return EntityComplexPropertyProcessor.class;
            case 6:
            case 7:
                return uriInfoImpl.isValue() ? EntitySimplePropertyValueProcessor.class : EntitySimplePropertyProcessor.class;
            case 9:
            case 21:
                return EntityLinkProcessor.class;
            case 10:
            case 22:
                return EntityLinksProcessor.class;
            case 11:
                return MetadataProcessor.class;
            case 12:
                return BatchProcessor.class;
            case 13:
            case 14:
            case 15:
            case 16:
                return FunctionImportProcessor.class;
            case 17:
                return uriInfoImpl.isValue() ? FunctionImportValueProcessor.class : FunctionImportProcessor.class;
            case 20:
                return EntityMediaProcessor.class;
            default:
                throw new ODataRuntimeException("Unknown or not implemented URI type: " + uriInfoImpl.getUriType());
        }
    }
}
