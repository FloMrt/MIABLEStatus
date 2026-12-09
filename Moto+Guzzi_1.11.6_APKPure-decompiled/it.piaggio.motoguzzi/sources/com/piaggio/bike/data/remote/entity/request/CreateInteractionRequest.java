package com.piaggio.bike.data.remote.entity.request;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateInteractionRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001*BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jc\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011¨\u0006+"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/request/CreateInteractionRequest;", "", "interactionContactId", "", "interactionContactOrigin", "interactionType", "interactionTimeStampUTC", "", "communicationMedium", "deviceType", "interactionInterests", "", "Lcom/piaggio/bike/data/remote/entity/request/CreateInteractionRequest$InteractionInterest;", "marketingArea", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getInteractionContactId", "()Ljava/lang/String;", "getInteractionContactOrigin", "getInteractionType", "getInteractionTimeStampUTC", "()J", "getCommunicationMedium", "getDeviceType", "getInteractionInterests", "()Ljava/util/List;", "getMarketingArea", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "InteractionInterest", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreateInteractionRequest {

    @SerializedName("CommunicationMedium")
    private final String communicationMedium;

    @SerializedName("DeviceType")
    private final String deviceType;

    @SerializedName("InteractionContactId")
    private final String interactionContactId;

    @SerializedName("InteractionContactOrigin")
    private final String interactionContactOrigin;

    @SerializedName("InteractionInterests")
    private final List<InteractionInterest> interactionInterests;

    @SerializedName("InteractionTimeStampUTC")
    private final long interactionTimeStampUTC;

    @SerializedName("InteractionType")
    private final String interactionType;

    @SerializedName("MarketingArea")
    private final String marketingArea;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateInteractionRequest copy$default(CreateInteractionRequest createInteractionRequest, String str, String str2, String str3, long j, String str4, String str5, List list, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createInteractionRequest.interactionContactId;
        }
        if ((i & 2) != 0) {
            str2 = createInteractionRequest.interactionContactOrigin;
        }
        if ((i & 4) != 0) {
            str3 = createInteractionRequest.interactionType;
        }
        if ((i & 8) != 0) {
            j = createInteractionRequest.interactionTimeStampUTC;
        }
        if ((i & 16) != 0) {
            str4 = createInteractionRequest.communicationMedium;
        }
        if ((i & 32) != 0) {
            str5 = createInteractionRequest.deviceType;
        }
        if ((i & 64) != 0) {
            list = createInteractionRequest.interactionInterests;
        }
        if ((i & 128) != 0) {
            str6 = createInteractionRequest.marketingArea;
        }
        long j2 = j;
        String str7 = str3;
        return createInteractionRequest.copy(str, str2, str7, j2, str4, str5, list, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInteractionContactId() {
        return this.interactionContactId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInteractionContactOrigin() {
        return this.interactionContactOrigin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInteractionType() {
        return this.interactionType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getInteractionTimeStampUTC() {
        return this.interactionTimeStampUTC;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCommunicationMedium() {
        return this.communicationMedium;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    public final List<InteractionInterest> component7() {
        return this.interactionInterests;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMarketingArea() {
        return this.marketingArea;
    }

    public final CreateInteractionRequest copy(String interactionContactId, String interactionContactOrigin, String interactionType, long interactionTimeStampUTC, String communicationMedium, String deviceType, List<InteractionInterest> interactionInterests, String marketingArea) {
        Intrinsics.checkNotNullParameter(interactionContactId, "interactionContactId");
        Intrinsics.checkNotNullParameter(interactionContactOrigin, "interactionContactOrigin");
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        Intrinsics.checkNotNullParameter(communicationMedium, "communicationMedium");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        return new CreateInteractionRequest(interactionContactId, interactionContactOrigin, interactionType, interactionTimeStampUTC, communicationMedium, deviceType, interactionInterests, marketingArea);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateInteractionRequest)) {
            return false;
        }
        CreateInteractionRequest createInteractionRequest = (CreateInteractionRequest) other;
        return Intrinsics.areEqual(this.interactionContactId, createInteractionRequest.interactionContactId) && Intrinsics.areEqual(this.interactionContactOrigin, createInteractionRequest.interactionContactOrigin) && Intrinsics.areEqual(this.interactionType, createInteractionRequest.interactionType) && this.interactionTimeStampUTC == createInteractionRequest.interactionTimeStampUTC && Intrinsics.areEqual(this.communicationMedium, createInteractionRequest.communicationMedium) && Intrinsics.areEqual(this.deviceType, createInteractionRequest.deviceType) && Intrinsics.areEqual(this.interactionInterests, createInteractionRequest.interactionInterests) && Intrinsics.areEqual(this.marketingArea, createInteractionRequest.marketingArea);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.interactionContactId.hashCode() * 31) + this.interactionContactOrigin.hashCode()) * 31) + this.interactionType.hashCode()) * 31) + Long.hashCode(this.interactionTimeStampUTC)) * 31) + this.communicationMedium.hashCode()) * 31) + this.deviceType.hashCode()) * 31;
        List<InteractionInterest> list = this.interactionInterests;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.marketingArea;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "CreateInteractionRequest(interactionContactId=" + this.interactionContactId + ", interactionContactOrigin=" + this.interactionContactOrigin + ", interactionType=" + this.interactionType + ", interactionTimeStampUTC=" + this.interactionTimeStampUTC + ", communicationMedium=" + this.communicationMedium + ", deviceType=" + this.deviceType + ", interactionInterests=" + this.interactionInterests + ", marketingArea=" + this.marketingArea + Constants.CLOSER;
    }

    public CreateInteractionRequest(String interactionContactId, String interactionContactOrigin, String interactionType, long j, String communicationMedium, String deviceType, List<InteractionInterest> list, String str) {
        Intrinsics.checkNotNullParameter(interactionContactId, "interactionContactId");
        Intrinsics.checkNotNullParameter(interactionContactOrigin, "interactionContactOrigin");
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        Intrinsics.checkNotNullParameter(communicationMedium, "communicationMedium");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        this.interactionContactId = interactionContactId;
        this.interactionContactOrigin = interactionContactOrigin;
        this.interactionType = interactionType;
        this.interactionTimeStampUTC = j;
        this.communicationMedium = communicationMedium;
        this.deviceType = deviceType;
        this.interactionInterests = list;
        this.marketingArea = str;
    }

    public /* synthetic */ CreateInteractionRequest(String str, String str2, String str3, long j, String str4, String str5, List list, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, str4, str5, (i & 64) != 0 ? null : list, (i & 128) != 0 ? null : str6);
    }

    public final String getInteractionContactId() {
        return this.interactionContactId;
    }

    public final String getInteractionContactOrigin() {
        return this.interactionContactOrigin;
    }

    public final String getInteractionType() {
        return this.interactionType;
    }

    public final long getInteractionTimeStampUTC() {
        return this.interactionTimeStampUTC;
    }

    public final String getCommunicationMedium() {
        return this.communicationMedium;
    }

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final List<InteractionInterest> getInteractionInterests() {
        return this.interactionInterests;
    }

    public final String getMarketingArea() {
        return this.marketingArea;
    }

    /* JADX INFO: compiled from: CreateInteractionRequest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/request/CreateInteractionRequest$InteractionInterest;", "", "itemOfInterest", "", "<init>", "(Ljava/lang/String;)V", "getItemOfInterest", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InteractionInterest {

        @SerializedName("ItemOfInterest")
        private final String itemOfInterest;

        public static /* synthetic */ InteractionInterest copy$default(InteractionInterest interactionInterest, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = interactionInterest.itemOfInterest;
            }
            return interactionInterest.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getItemOfInterest() {
            return this.itemOfInterest;
        }

        public final InteractionInterest copy(String itemOfInterest) {
            Intrinsics.checkNotNullParameter(itemOfInterest, "itemOfInterest");
            return new InteractionInterest(itemOfInterest);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InteractionInterest) && Intrinsics.areEqual(this.itemOfInterest, ((InteractionInterest) other).itemOfInterest);
        }

        public int hashCode() {
            return this.itemOfInterest.hashCode();
        }

        public String toString() {
            return "InteractionInterest(itemOfInterest=" + this.itemOfInterest + Constants.CLOSER;
        }

        public InteractionInterest(String itemOfInterest) {
            Intrinsics.checkNotNullParameter(itemOfInterest, "itemOfInterest");
            this.itemOfInterest = itemOfInterest;
        }

        public final String getItemOfInterest() {
            return this.itemOfInterest;
        }
    }
}
