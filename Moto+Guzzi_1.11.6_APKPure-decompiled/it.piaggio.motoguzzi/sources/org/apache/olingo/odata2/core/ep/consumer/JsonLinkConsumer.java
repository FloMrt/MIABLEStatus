package org.apache.olingo.odata2.core.ep.consumer;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.core.ep.feed.FeedMetadataImpl;
import org.apache.olingo.odata2.core.ep.util.FormatJson;

/* JADX INFO: loaded from: classes5.dex */
public class JsonLinkConsumer {
    public String readLink(JsonReader jsonReader, EdmEntitySet edmEntitySet) throws EntityProviderException {
        try {
            jsonReader.beginObject();
            String strNextName = jsonReader.nextName();
            boolean zEquals = "d".equals(strNextName);
            if (zEquals) {
                jsonReader.beginObject();
                strNextName = jsonReader.nextName();
            }
            if ("uri".equals(strNextName) && jsonReader.peek() == JsonToken.STRING) {
                String strNextString = jsonReader.nextString();
                jsonReader.endObject();
                if (zEquals) {
                    jsonReader.endObject();
                }
                jsonReader.peek();
                return strNextString;
            }
            throw new EntityProviderException(EntityProviderException.INVALID_CONTENT.addContent("d or uri").addContent(strNextName));
        } catch (IOException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        } catch (IllegalStateException e2) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e2.getClass().getSimpleName()), e2);
        }
    }

    public List<String> readLinks(JsonReader jsonReader, EdmEntitySet edmEntitySet) throws EntityProviderException {
        String strNextName;
        int i;
        try {
            if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                i = 0;
                strNextName = FormatJson.RESULTS;
            } else {
                jsonReader.beginObject();
                strNextName = jsonReader.nextName();
                i = 1;
            }
            if ("d".equals(strNextName)) {
                if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                    strNextName = FormatJson.RESULTS;
                } else {
                    jsonReader.beginObject();
                    i++;
                    strNextName = jsonReader.nextName();
                }
            }
            FeedMetadataImpl feedMetadataImpl = new FeedMetadataImpl();
            if (FormatJson.COUNT.equals(strNextName)) {
                JsonFeedConsumer.readInlineCount(jsonReader, feedMetadataImpl);
                strNextName = jsonReader.nextName();
            }
            if (FormatJson.RESULTS.equals(strNextName)) {
                List<String> linksArray = readLinksArray(jsonReader);
                if (jsonReader.hasNext() && jsonReader.peek() == JsonToken.NAME) {
                    if (FormatJson.COUNT.equals(jsonReader.nextName())) {
                        JsonFeedConsumer.readInlineCount(jsonReader, feedMetadataImpl);
                    } else {
                        throw new EntityProviderException(EntityProviderException.INVALID_CONTENT.addContent(FormatJson.COUNT).addContent(strNextName));
                    }
                }
                while (i > 0) {
                    jsonReader.endObject();
                    i--;
                }
                jsonReader.peek();
                return linksArray;
            }
            throw new EntityProviderException(EntityProviderException.INVALID_CONTENT.addContent(FormatJson.RESULTS).addContent(strNextName));
        } catch (IOException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        } catch (IllegalStateException e2) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e2.getClass().getSimpleName()), e2);
        }
    }

    private List<String> readLinksArray(JsonReader jsonReader) throws IOException, EntityProviderException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            String strNextName = jsonReader.nextName();
            if ("uri".equals(strNextName) && jsonReader.peek() == JsonToken.STRING) {
                arrayList.add(jsonReader.nextString());
                jsonReader.endObject();
            } else {
                throw new EntityProviderException(EntityProviderException.INVALID_CONTENT.addContent("uri").addContent(strNextName));
            }
        }
        jsonReader.endArray();
        return arrayList;
    }
}
