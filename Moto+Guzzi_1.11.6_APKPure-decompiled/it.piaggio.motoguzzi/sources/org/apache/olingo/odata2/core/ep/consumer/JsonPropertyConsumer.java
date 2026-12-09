package org.apache.olingo.odata2.core.ep.consumer;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeKind;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.ep.EntityProviderReadProperties;
import org.apache.olingo.odata2.core.ep.aggregator.EntityComplexPropertyInfo;
import org.apache.olingo.odata2.core.ep.aggregator.EntityInfoAggregator;
import org.apache.olingo.odata2.core.ep.aggregator.EntityPropertyInfo;
import org.apache.olingo.odata2.core.ep.util.FormatJson;

/* JADX INFO: loaded from: classes5.dex */
public class JsonPropertyConsumer {
    public Map<String, Object> readPropertyStandalone(JsonReader jsonReader, EdmProperty edmProperty, EntityProviderReadProperties entityProviderReadProperties) throws EntityProviderException {
        return readPropertyStandalone(jsonReader, EntityInfoAggregator.create(edmProperty), entityProviderReadProperties);
    }

    public Map<String, Object> readPropertyStandalone(JsonReader jsonReader, EntityPropertyInfo entityPropertyInfo, EntityProviderReadProperties entityProviderReadProperties) throws EntityProviderException {
        JsonReader jsonReader2;
        Map<String, Object> typeMappings = entityProviderReadProperties == null ? null : entityProviderReadProperties.getTypeMappings();
        HashMap map = new HashMap();
        try {
            jsonReader.beginObject();
            String strNextName = jsonReader.nextName();
            if ("d".equals(strNextName)) {
                jsonReader.beginObject();
                jsonReader2 = jsonReader;
                handleName(jsonReader2, typeMappings, entityPropertyInfo, entityProviderReadProperties, map, jsonReader.nextName());
                jsonReader2.endObject();
            } else {
                jsonReader2 = jsonReader;
                handleName(jsonReader2, typeMappings, entityPropertyInfo, entityProviderReadProperties, map, strNextName);
            }
            jsonReader2.endObject();
            if (jsonReader2.peek() == JsonToken.END_DOCUMENT) {
                return map;
            }
            throw new EntityProviderException(EntityProviderException.END_DOCUMENT_EXPECTED.addContent(jsonReader2.peek().toString()));
        } catch (IOException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        } catch (IllegalStateException e2) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e2.getClass().getSimpleName()), e2);
        }
    }

    public List<?> readCollection(JsonReader jsonReader, EntityPropertyInfo entityPropertyInfo, EntityProviderReadProperties entityProviderReadProperties) throws EntityProviderException {
        boolean z;
        String strNextName = null;
        Object obj = entityProviderReadProperties == null ? null : entityProviderReadProperties.getTypeMappings().get(entityPropertyInfo.getName());
        ArrayList arrayList = new ArrayList();
        try {
            boolean z2 = true;
            if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                jsonReader.beginObject();
                String strNextName2 = jsonReader.nextName();
                if ("d".equals(strNextName2)) {
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        strNextName = jsonReader.nextName();
                    }
                    z = true;
                } else {
                    strNextName = strNextName2;
                    z = false;
                }
            } else {
                z = false;
            }
            if (strNextName != null) {
                if (FormatJson.METADATA.equals(strNextName)) {
                    readAndCheckTypeInfo(jsonReader, "Collection(" + entityPropertyInfo.getType().getNamespace() + Edm.DELIMITER + entityPropertyInfo.getType().getName() + Constants.CLOSER);
                    strNextName = jsonReader.nextName();
                }
                if (!FormatJson.RESULTS.equals(strNextName)) {
                    throw new EntityProviderException(EntityProviderException.INVALID_PARENT_TAG.addContent(FormatJson.RESULTS, strNextName));
                }
            } else {
                z2 = false;
            }
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(readPropertyValue(jsonReader, entityPropertyInfo, obj, entityProviderReadProperties));
            }
            jsonReader.endArray();
            if (z2) {
                jsonReader.endObject();
            }
            if (z) {
                jsonReader.endObject();
            }
            if (jsonReader.peek() == JsonToken.END_DOCUMENT) {
                return arrayList;
            }
            throw new EntityProviderException(EntityProviderException.END_DOCUMENT_EXPECTED.addContent(jsonReader.peek().toString()));
        } catch (IOException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        } catch (IllegalStateException e2) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e2.getClass().getSimpleName()), e2);
        } catch (EdmException e3) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), e3);
        }
    }

    private void handleName(JsonReader jsonReader, Map<String, Object> map, EntityPropertyInfo entityPropertyInfo, EntityProviderReadProperties entityProviderReadProperties, Map<String, Object> map2, String str) throws EntityProviderException {
        if (!entityPropertyInfo.getName().equals(str)) {
            throw new EntityProviderException(EntityProviderException.ILLEGAL_ARGUMENT.addContent(str));
        }
        map2.put(str, readPropertyValue(jsonReader, entityPropertyInfo, map == null ? null : map.get(str), entityProviderReadProperties));
    }

    protected Object readPropertyValue(JsonReader jsonReader, EntityPropertyInfo entityPropertyInfo, Object obj, EntityProviderReadProperties entityProviderReadProperties) throws EntityProviderException {
        try {
            if (entityPropertyInfo.isComplex()) {
                return readComplexProperty(jsonReader, (EntityComplexPropertyInfo) entityPropertyInfo, obj, entityProviderReadProperties);
            }
            return readSimpleProperty(jsonReader, entityPropertyInfo, obj, entityProviderReadProperties);
        } catch (IOException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        } catch (EdmException e2) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e2.getClass().getSimpleName()), e2);
        }
    }

    private Object readSimpleProperty(JsonReader jsonReader, EntityPropertyInfo entityPropertyInfo, Object obj, EntityProviderReadProperties entityProviderReadProperties) throws EdmException, IOException, EntityProviderException {
        String string;
        EdmSimpleType edmSimpleType = (EdmSimpleType) entityPropertyInfo.getType();
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek == JsonToken.NULL) {
            jsonReader.nextNull();
            string = null;
        } else {
            switch (AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.valueOf(edmSimpleType.getName()).ordinal()]) {
                case 1:
                    if (jsonTokenPeek == JsonToken.BOOLEAN) {
                        string = Boolean.valueOf(jsonReader.nextBoolean()).toString();
                    } else {
                        throw new EntityProviderException(EntityProviderException.INVALID_PROPERTY_VALUE.addContent(entityPropertyInfo.getName()));
                    }
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                    if (jsonTokenPeek == JsonToken.NUMBER) {
                        string = Integer.valueOf(jsonReader.nextInt()).toString();
                    } else {
                        throw new EntityProviderException(EntityProviderException.INVALID_PROPERTY_VALUE.addContent(entityPropertyInfo.getName()));
                    }
                    break;
                case 6:
                case 7:
                    if (jsonTokenPeek == JsonToken.STRING) {
                        string = jsonReader.nextString();
                    } else if (jsonTokenPeek == JsonToken.NUMBER) {
                        string = Double.valueOf(jsonReader.nextDouble()).toString();
                    } else {
                        throw new EntityProviderException(EntityProviderException.INVALID_PROPERTY_VALUE.addContent(entityPropertyInfo.getName()));
                    }
                    break;
                default:
                    if (jsonTokenPeek == JsonToken.STRING) {
                        string = jsonReader.nextString();
                    } else {
                        throw new EntityProviderException(EntityProviderException.INVALID_PROPERTY_VALUE.addContent(entityPropertyInfo.getName()));
                    }
                    break;
            }
        }
        return edmSimpleType.valueOfString(string, EdmLiteralKind.JSON, (entityProviderReadProperties == null || entityProviderReadProperties.isValidatingFacets()) ? entityPropertyInfo.getFacets() : null, obj == null ? edmSimpleType.getDefaultType() : (Class) obj);
    }

    /* JADX INFO: renamed from: org.apache.olingo.odata2.core.ep.consumer.JsonPropertyConsumer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind;

        static {
            int[] iArr = new int[EdmSimpleTypeKind.values().length];
            $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind = iArr;
            try {
                iArr[EdmSimpleTypeKind.Boolean.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Byte.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.SByte.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Int16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Int32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Single.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Double.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private Object readComplexProperty(JsonReader jsonReader, EntityComplexPropertyInfo entityComplexPropertyInfo, Object obj, EntityProviderReadProperties entityProviderReadProperties) throws EdmException, IOException, EntityProviderException {
        Map map;
        if (jsonReader.peek().equals(JsonToken.NULL)) {
            jsonReader.nextNull();
            if ((entityProviderReadProperties == null || entityProviderReadProperties.isValidatingFacets()) && entityComplexPropertyInfo.isMandatory()) {
                throw new EntityProviderException(EntityProviderException.INVALID_PROPERTY_VALUE.addContent(entityComplexPropertyInfo.getName()));
            }
            return null;
        }
        jsonReader.beginObject();
        HashMap map2 = new HashMap();
        if (obj != null) {
            if (obj instanceof Map) {
                map = (Map) obj;
            } else {
                throw new EntityProviderException(EntityProviderException.INVALID_MAPPING.addContent(entityComplexPropertyInfo.getName()));
            }
        } else {
            map = new HashMap();
        }
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (FormatJson.METADATA.equals(strNextName)) {
                readAndCheckTypeInfo(jsonReader, entityComplexPropertyInfo.getType().getNamespace() + Edm.DELIMITER + entityComplexPropertyInfo.getType().getName());
            } else {
                EntityPropertyInfo propertyInfo = entityComplexPropertyInfo.getPropertyInfo(strNextName);
                if (propertyInfo == null) {
                    throw new EntityProviderException(EntityProviderException.INVALID_PROPERTY.addContent(strNextName));
                }
                Object propertyValue = readPropertyValue(jsonReader, propertyInfo, map.get(strNextName), entityProviderReadProperties);
                if (map2.containsKey(strNextName)) {
                    throw new EntityProviderException(EntityProviderException.DOUBLE_PROPERTY.addContent(strNextName));
                }
                map2.put(strNextName, propertyValue);
            }
        }
        jsonReader.endObject();
        return map2;
    }

    protected void readAndCheckTypeInfo(JsonReader jsonReader, String str) throws IOException, EntityProviderException {
        jsonReader.beginObject();
        if (!"type".equals(jsonReader.nextName())) {
            throw new EntityProviderException(EntityProviderException.MISSING_ATTRIBUTE.addContent("type").addContent(FormatJson.METADATA));
        }
        String strNextString = jsonReader.nextString();
        if (!str.equals(strNextString)) {
            throw new EntityProviderException(EntityProviderException.INVALID_ENTITYTYPE.addContent(str).addContent(strNextString));
        }
        jsonReader.endObject();
    }
}
