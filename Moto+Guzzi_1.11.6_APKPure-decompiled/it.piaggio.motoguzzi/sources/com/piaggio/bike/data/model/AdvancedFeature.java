package com.piaggio.bike.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.appdoit.utils.data.VehicleUtilsKt;
import com.facebook.internal.ServerProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.database.entities.Vehicle;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;

/* JADX INFO: compiled from: AdvancedFeature.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0001<B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bJ\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020#J\u0015\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010%\u001a\u00020\b¢\u0006\u0002\u0010&J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\rHÆ\u0003Jr\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00101J\u0006\u00102\u001a\u00020\bJ\u0014\u00103\u001a\u00020#2\b\u00104\u001a\u0004\u0018\u000105HÖ\u0083\u0004J\n\u00106\u001a\u00020\bHÖ\u0081\u0004J\n\u00107\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006="}, d2 = {"Lcom/piaggio/bike/data/model/AdvancedFeature;", "Landroid/os/Parcelable;", "id", "", "name", "description", FirebaseAnalytics.Param.PRICE, "status", "", "bitmaskId", ServerProtocol.DIALOG_PARAM_STATE, "purchaseOn", "bitPositionList", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;ILjava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getName", "getDescription", "getPrice", "getStatus", "()I", "getBitmaskId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getState", "getPurchaseOn", "getBitPositionList", "()Ljava/util/List;", "featureStatus", "dbs", "updateVehicleIfNeeded", "", "noUnlocking", "", "setUnlockedFeature", "position", "(I)Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;ILjava/lang/String;Ljava/util/List;)Lcom/piaggio/bike/data/model/AdvancedFeature;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdvancedFeature implements Parcelable {
    public static final int STATE_LOCKED = 0;
    public static final int STATE_PURCHASED = 2;
    public static final int STATE_RESTORE = 1;
    public static final int STATE_UNLOCKED = 3;
    private final List<Integer> bitPositionList;
    private final Integer bitmaskId;
    private final String description;
    private final String id;
    private final String name;
    private final String price;
    private final String purchaseOn;
    private final int state;
    private final int status;
    public static final Parcelable.Creator<AdvancedFeature> CREATOR = new Creator();

    /* JADX INFO: compiled from: AdvancedFeature.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AdvancedFeature> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AdvancedFeature createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            int i2 = parcel.readInt();
            String string5 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i3 = parcel.readInt();
                arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(Integer.valueOf(parcel.readInt()));
                }
            }
            return new AdvancedFeature(string, string2, string3, string4, i, numValueOf, i2, string5, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AdvancedFeature[] newArray(int i) {
            return new AdvancedFeature[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdvancedFeature copy$default(AdvancedFeature advancedFeature, String str, String str2, String str3, String str4, int i, Integer num, int i2, String str5, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = advancedFeature.id;
        }
        if ((i3 & 2) != 0) {
            str2 = advancedFeature.name;
        }
        if ((i3 & 4) != 0) {
            str3 = advancedFeature.description;
        }
        if ((i3 & 8) != 0) {
            str4 = advancedFeature.price;
        }
        if ((i3 & 16) != 0) {
            i = advancedFeature.status;
        }
        if ((i3 & 32) != 0) {
            num = advancedFeature.bitmaskId;
        }
        if ((i3 & 64) != 0) {
            i2 = advancedFeature.state;
        }
        if ((i3 & 128) != 0) {
            str5 = advancedFeature.purchaseOn;
        }
        if ((i3 & 256) != 0) {
            list = advancedFeature.bitPositionList;
        }
        String str6 = str5;
        List list2 = list;
        Integer num2 = num;
        int i4 = i2;
        int i5 = i;
        String str7 = str3;
        return advancedFeature.copy(str, str2, str7, str4, i5, num2, i4, str6, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getBitmaskId() {
        return this.bitmaskId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPurchaseOn() {
        return this.purchaseOn;
    }

    public final List<Integer> component9() {
        return this.bitPositionList;
    }

    public final AdvancedFeature copy(String id, String name, String description, String price, int status, Integer bitmaskId, int state, String purchaseOn, List<Integer> bitPositionList) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(purchaseOn, "purchaseOn");
        return new AdvancedFeature(id, name, description, price, status, bitmaskId, state, purchaseOn, bitPositionList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvancedFeature)) {
            return false;
        }
        AdvancedFeature advancedFeature = (AdvancedFeature) other;
        return Intrinsics.areEqual(this.id, advancedFeature.id) && Intrinsics.areEqual(this.name, advancedFeature.name) && Intrinsics.areEqual(this.description, advancedFeature.description) && Intrinsics.areEqual(this.price, advancedFeature.price) && this.status == advancedFeature.status && Intrinsics.areEqual(this.bitmaskId, advancedFeature.bitmaskId) && this.state == advancedFeature.state && Intrinsics.areEqual(this.purchaseOn, advancedFeature.purchaseOn) && Intrinsics.areEqual(this.bitPositionList, advancedFeature.bitPositionList);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.price.hashCode()) * 31) + Integer.hashCode(this.status)) * 31;
        Integer num = this.bitmaskId;
        int iHashCode2 = (((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.state)) * 31) + this.purchaseOn.hashCode()) * 31;
        List<Integer> list = this.bitPositionList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "AdvancedFeature(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", price=" + this.price + ", status=" + this.status + ", bitmaskId=" + this.bitmaskId + ", state=" + this.state + ", purchaseOn=" + this.purchaseOn + ", bitPositionList=" + this.bitPositionList + Constants.CLOSER;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeString(this.description);
        dest.writeString(this.price);
        dest.writeInt(this.status);
        Integer num = this.bitmaskId;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeInt(this.state);
        dest.writeString(this.purchaseOn);
        List<Integer> list = this.bitPositionList;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<Integer> it2 = list.iterator();
        while (it2.hasNext()) {
            dest.writeInt(it2.next().intValue());
        }
    }

    public AdvancedFeature(String id, String name, String description, String price, int i, Integer num, int i2, String purchaseOn, List<Integer> list) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(purchaseOn, "purchaseOn");
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.status = i;
        this.bitmaskId = num;
        this.state = i2;
        this.purchaseOn = purchaseOn;
        this.bitPositionList = list;
    }

    public /* synthetic */ AdvancedFeature(String str, String str2, String str3, String str4, int i, Integer num, int i2, String str5, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i, (i3 & 32) != 0 ? null : num, i2, str5, (i3 & 256) != 0 ? null : list);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getPrice() {
        return this.price;
    }

    public final int getStatus() {
        return this.status;
    }

    public final Integer getBitmaskId() {
        return this.bitmaskId;
    }

    public final int getState() {
        return this.state;
    }

    public final String getPurchaseOn() {
        return this.purchaseOn;
    }

    public final List<Integer> getBitPositionList() {
        return this.bitPositionList;
    }

    public final int featureStatus(int dbs) {
        List<Integer> list = this.bitPositionList;
        if (list != null) {
            Iterator<Integer> it2 = list.iterator();
            boolean z = true;
            while (it2.hasNext()) {
                if (VehicleUtilsKt.getBitValue(dbs, Integer.valueOf(it2.next().intValue())) == 0) {
                    Timber.INSTANCE.d("Set bits enabled to false", new Object[0]);
                    z = false;
                }
            }
            if (z) {
                return 3;
            }
            return (z || this.status != 1) ? 0 : 2;
        }
        Integer num = this.bitmaskId;
        if (num != null) {
            int bitValue = VehicleUtilsKt.getBitValue(dbs, num);
            if (bitValue == 1) {
                return 3;
            }
            return (bitValue == 0 && this.status == 1) ? 2 : 0;
        }
        if (this.status != 1) {
            return 0;
        }
        updateVehicleIfNeeded();
        return 3;
    }

    public final void updateVehicleIfNeeded() {
        if (Intrinsics.areEqual(this.id, "aprilia_feature_race_pack")) {
            DataManager.INSTANCE.updateNonDashboardVehicleFeature("aprilia_feature_race_pack", 1);
        }
    }

    public final boolean noUnlocking() {
        return this.bitPositionList == null && this.bitmaskId == null;
    }

    public final Integer setUnlockedFeature(int position) {
        Integer dbs;
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        if (associatedVehicle == null || (dbs = associatedVehicle.getDbs()) == null) {
            return null;
        }
        dbs.intValue();
        Integer dbs2 = associatedVehicle.getDbs();
        Intrinsics.checkNotNull(dbs2);
        return Integer.valueOf(dbs2.intValue() | (1 >> position));
    }
}
