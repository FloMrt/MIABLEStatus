package com.gigya.android.sdk.schema;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaSchema {
    public GigyaDataSchema dataSchema;
    public GigyaPreferencesSchema preferencesSchema;
    public GigyaProfileSchema profileSchema;
    public GigyaSubscriptionSchema subscriptionsSchema;

    public static class GigyaDataSchema {
        public boolean dynamicSchema;
        public Map<String, DataSchema> fields;
    }

    public static class GigyaPreferencesSchema {
        public boolean dynamicSchema;
        public Map<String, PreferenceSchema> fields;
    }

    public static class GigyaProfileSchema {
        public boolean dynamicSchema;
        public Map<String, ProfileSchema> fields;
    }

    public static class GigyaSubscriptionSchema {
        public boolean dynamicSchema;
        public Map<String, SubscriptionSchema> fields;
    }
}
