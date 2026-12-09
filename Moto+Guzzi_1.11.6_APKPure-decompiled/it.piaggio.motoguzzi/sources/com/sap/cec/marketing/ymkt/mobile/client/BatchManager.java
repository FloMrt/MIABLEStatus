package com.sap.cec.marketing.ymkt.mobile.client;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sap.cec.marketing.ymkt.mobile.additionalid.model.AdditionalId;
import com.sap.cec.marketing.ymkt.mobile.contact.model.Contact;
import com.sap.cec.marketing.ymkt.mobile.interactions.model.BaseInteraction;
import com.sap.cec.marketing.ymkt.mobile.marketingpermission.model.MarketingPermission;
import com.sap.cec.marketing.ymkt.mobile.responsehandler.ResponseHandler;
import com.sap.cec.marketing.ymkt.mobile.util.TimeStampFormatterUtil;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.ws.rs.HttpMethod;
import org.apache.commons.io.IOUtils;
import org.apache.http.HttpResponse;
import org.apache.olingo.odata2.api.batch.BatchException;
import org.apache.olingo.odata2.api.client.batch.BatchChangeSetPart;
import org.apache.olingo.odata2.api.client.batch.BatchSingleResponse;
import org.apache.olingo.odata2.api.ep.EntityProvider;

/* JADX INFO: loaded from: classes4.dex */
class BatchManager {
    private Gson gson = new Gson();

    BatchManager() {
    }

    BatchChangeSetPart getContactCreationChangeRequest(Contact contact, HashMap<String, String> map) throws UnsupportedEncodingException {
        return BatchChangeSetPart.method(HttpMethod.PUT).uri("ContactOriginData(ContactID='" + URLEncoder.encode(contact.getContactID(), "UTF-8") + "',ContactOrigin='" + contact.getContactOrigin() + "')").body(getContactJson(contact, map)).headers(getChangeSetHeaders()).build();
    }

    String getContactJson(Contact contact, HashMap<String, String> map) {
        JsonObject jsonObject = (JsonObject) this.gson.toJsonTree(contact);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            jsonObject.addProperty(entry.getKey(), entry.getValue());
        }
        return this.gson.toJson((JsonElement) jsonObject);
    }

    BatchChangeSetPart getAdditionalIdChangeRequest(AdditionalId additionalId) throws UnsupportedEncodingException {
        return BatchChangeSetPart.method(HttpMethod.PUT).uri("AdditionalIDs(ContactID='" + URLEncoder.encode(additionalId.getContactID(), "UTF-8") + "',ContactOrigin='" + additionalId.getContactOrigin() + "',InteractionContactAdditionalOrigin='" + additionalId.getInteractionContactAdditionalOrigin() + "',InteractionContactAdditionalExternalID='" + additionalId.getInteractionContactAdditionalExternalID() + "')").body("{}").headers(getChangeSetHeaders()).build();
    }

    BatchChangeSetPart getMarketingPermissionsChangeRequest(MarketingPermission marketingPermission) throws UnsupportedEncodingException {
        return BatchChangeSetPart.method(HttpMethod.PUT).uri("MarketingPermissions(ContactID='" + URLEncoder.encode(marketingPermission.getContactID(), "UTF-8") + "',ContactOrigin='" + marketingPermission.getContactOrigin() + "',ContactPermissionID='" + URLEncoder.encode(marketingPermission.getContactPermissionID(), "UTF-8") + "',ContactPermissionOrigin='" + marketingPermission.getContactPermissionOrigin() + "',MarketingArea='" + marketingPermission.getMarketingArea() + "',CommunicationMedium='" + marketingPermission.getCommunicationMedium() + "',CommunicationCategory='" + marketingPermission.getCommunicationCategory() + "')").body(this.gson.toJson(marketingPermission)).headers(getChangeSetHeaders()).build();
    }

    Map<String, String> getChangeSetHeaders() {
        HashMap map = new HashMap();
        map.put("Accept", "application/json");
        map.put("Sap-Cuan-RequestTimestamp", TimeStampFormatterUtil.formatCuanTimestamp(new Date()));
        map.put("Sap-Cuan-SourceSystemType", "HYBRIS");
        map.put("Sap-Cuan-SourceSystemId", "HYBRIS");
        map.put("Content-Type", "application/json");
        return map;
    }

    BatchChangeSetPart getInteractionChangeRequest(BaseInteraction baseInteraction) {
        return BatchChangeSetPart.method(HttpMethod.POST).uri("Interactions").body(this.gson.toJson(baseInteraction)).headers(getChangeSetHeaders()).build();
    }

    ResponseHandler handleBatchResponse(HttpResponse httpResponse) {
        ResponseHandler responseHandler = new ResponseHandler();
        try {
            responseHandler.setResponseStatus(httpResponse.getStatusLine().getStatusCode());
            String string = IOUtils.toString(httpResponse.getEntity().getContent(), StandardCharsets.UTF_8);
            responseHandler.setResponseBody(string);
            for (BatchSingleResponse batchSingleResponse : EntityProvider.parseBatchResponse(IOUtils.toInputStream(string, StandardCharsets.UTF_8), httpResponse.getFirstHeader("Content-Type").getValue())) {
                if (!batchSingleResponse.getStatusCode().startsWith(ExifInterface.GPS_MEASUREMENT_2D)) {
                    responseHandler.setResponseStatus(Integer.parseInt(batchSingleResponse.getStatusCode()));
                    return responseHandler;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (BatchException e2) {
            e2.printStackTrace();
        }
        return responseHandler;
    }
}
