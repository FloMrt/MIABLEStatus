package org.apache.olingo.odata2.core.ep.producer;

import java.io.IOException;
import java.io.Writer;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeKind;
import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.core.ep.EntityProviderProducerException;
import org.apache.olingo.odata2.core.ep.aggregator.EntityComplexPropertyInfo;
import org.apache.olingo.odata2.core.ep.aggregator.EntityPropertyInfo;
import org.apache.olingo.odata2.core.ep.util.FormatJson;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;

/* JADX INFO: loaded from: classes5.dex */
public class JsonPropertyEntityProducer {
    public void append(Writer writer, EntityPropertyInfo entityPropertyInfo, Object obj) throws EntityProviderException {
        JsonStreamWriter jsonStreamWriter = new JsonStreamWriter(writer);
        try {
            jsonStreamWriter.beginObject().name("d").beginObject();
            jsonStreamWriter.name(entityPropertyInfo.getName());
            if (entityPropertyInfo.isComplex()) {
                entityPropertyInfo = (EntityComplexPropertyInfo) entityPropertyInfo;
            }
            appendPropertyValue(jsonStreamWriter, entityPropertyInfo, obj, true, false);
            jsonStreamWriter.endObject().endObject();
        } catch (IOException e) {
            throw new EntityProviderProducerException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        } catch (EdmException e2) {
            throw new EntityProviderProducerException(e2.getMessageReference(), e2);
        }
    }

    protected static void appendPropertyValue(JsonStreamWriter jsonStreamWriter, EntityPropertyInfo entityPropertyInfo, Object obj, boolean z, boolean z2) throws EdmException, IOException, EntityProviderException {
        if (entityPropertyInfo.isComplex()) {
            if (obj == null || (obj instanceof Map)) {
                jsonStreamWriter.beginObject();
                appendPropertyMetadata(jsonStreamWriter, entityPropertyInfo.getType());
                if (obj == null && z2) {
                    jsonStreamWriter.endObject();
                    return;
                }
                for (EntityPropertyInfo entityPropertyInfo2 : ((EntityComplexPropertyInfo) entityPropertyInfo).getPropertyInfos()) {
                    String name = entityPropertyInfo2.getName();
                    if (!z2 || ((Map) obj).containsKey(name)) {
                        jsonStreamWriter.separator();
                        jsonStreamWriter.name(name);
                        appendPropertyValue(jsonStreamWriter, entityPropertyInfo2, obj == null ? null : ((Map) obj).get(name), z, z2);
                    }
                }
                jsonStreamWriter.endObject();
                return;
            }
            throw new EntityProviderProducerException(EntityProviderException.ILLEGAL_ARGUMENT.addContent("A complex property must have a Map as data"));
        }
        EdmSimpleType edmSimpleType = (EdmSimpleType) entityPropertyInfo.getType();
        if (obj instanceof Map) {
            obj = ((Map) obj).get(entityPropertyInfo.getName());
        }
        try {
            String strValueToString = edmSimpleType.valueToString(obj, EdmLiteralKind.JSON, z ? entityPropertyInfo.getFacets() : null);
            switch (AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.valueOf(edmSimpleType.getName()).ordinal()]) {
                case 1:
                    jsonStreamWriter.stringValue(strValueToString);
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    jsonStreamWriter.unquotedValue(strValueToString);
                    return;
                case 7:
                case 8:
                    jsonStreamWriter.stringValueRaw(strValueToString != null ? strValueToString.replace("/", "\\/") : null);
                    return;
                default:
                    jsonStreamWriter.stringValueRaw(strValueToString);
                    return;
            }
        } catch (EdmSimpleTypeException e) {
            throw new EntityProviderProducerException(EdmSimpleTypeException.getMessageReference(e.getMessageReference()).updateContent(e.getMessageReference().getContent(), entityPropertyInfo.getName()), e);
        }
    }

    /* JADX INFO: renamed from: org.apache.olingo.odata2.core.ep.producer.JsonPropertyEntityProducer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind;

        static {
            int[] iArr = new int[EdmSimpleTypeKind.values().length];
            $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind = iArr;
            try {
                iArr[EdmSimpleTypeKind.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Byte.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.SByte.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Int16.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Int32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.DateTime.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.DateTimeOffset.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    protected static void appendPropertyMetadata(JsonStreamWriter jsonStreamWriter, EdmType edmType) throws EdmException, IOException {
        jsonStreamWriter.name(FormatJson.METADATA).beginObject().namedStringValueRaw("type", edmType.getNamespace() + Edm.DELIMITER + edmType.getName()).endObject();
    }
}
