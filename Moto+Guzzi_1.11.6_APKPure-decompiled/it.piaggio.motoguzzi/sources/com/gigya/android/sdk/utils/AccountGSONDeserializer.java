package com.gigya.android.sdk.utils;

import com.gigya.android.sdk.GigyaDefinitions;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public class AccountGSONDeserializer<T> implements JsonDeserializer<T> {
    @Override // com.google.gson.JsonDeserializer
    public T deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonElement jsonElementDeepCopy = jsonElement.deepCopy();
        objectToArrayOnProfileField(jsonElement, jsonElementDeepCopy, GigyaDefinitions.AccountProfileExtraFields.CERTIFICATIONS);
        objectToArrayOnProfileField(jsonElement, jsonElementDeepCopy, GigyaDefinitions.AccountProfileExtraFields.EDUCATION);
        objectToArrayOnProfileField(jsonElement, jsonElementDeepCopy, GigyaDefinitions.AccountProfileExtraFields.FAVORITES);
        objectToArrayOnProfileField(jsonElement, jsonElementDeepCopy, GigyaDefinitions.AccountProfileExtraFields.LIKES);
        objectToArrayOnProfileField(jsonElement, jsonElementDeepCopy, GigyaDefinitions.AccountProfileExtraFields.PATENTS);
        objectToArrayOnProfileField(jsonElement, jsonElementDeepCopy, GigyaDefinitions.AccountProfileExtraFields.PHONES);
        objectToArrayOnProfileField(jsonElement, jsonElementDeepCopy, GigyaDefinitions.AccountProfileExtraFields.PUBLICATIONS);
        objectToArrayOnProfileField(jsonElement, jsonElementDeepCopy, GigyaDefinitions.AccountProfileExtraFields.SKILLS);
        objectToArrayOnProfileField(jsonElement, jsonElementDeepCopy, GigyaDefinitions.AccountProfileExtraFields.WORK);
        return (T) new Gson().fromJson(jsonElementDeepCopy, type);
    }

    private void objectToArrayOnProfileField(JsonElement jsonElement, JsonElement jsonElement2, String str) {
        JsonElement jsonElement3;
        JsonElement jsonElement4 = jsonElement.getAsJsonObject().get("profile");
        if (jsonElement4 == null || (jsonElement3 = jsonElement4.getAsJsonObject().get(str)) == null || !jsonElement3.isJsonObject()) {
            return;
        }
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(jsonElement3);
        jsonElement2.getAsJsonObject().get("profile").getAsJsonObject().add(str, jsonArray);
    }
}
