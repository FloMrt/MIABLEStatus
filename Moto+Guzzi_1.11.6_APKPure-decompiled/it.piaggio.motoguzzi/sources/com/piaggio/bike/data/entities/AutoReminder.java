package com.piaggio.bike.data.entities;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\"\u001a\u00020\nJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010)\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u008a\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010.J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0083\u0004J\n\u00103\u001a\u00020\u000eHÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001f¨\u00065"}, d2 = {"Lcom/piaggio/bike/data/entities/AutoReminder;", "Ljava/io/Serializable;", "id", "", "vehicleModelIds", "", "name", "notes", "type", "offsetDueDate", "", "absoluteDueDate", "countryFilterList", "minMileage", "", "maxMileage", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "getVehicleModelIds", "()Ljava/util/List;", "getName", "getNotes", "getType", "getOffsetDueDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAbsoluteDueDate", "getCountryFilterList", "getMinMileage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxMileage", "calculateDueDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/piaggio/bike/data/entities/AutoReminder;", "equals", "", "other", "", "hashCode", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AutoReminder implements Serializable {

    @SerializedName("absolute_due_date")
    private final Long absoluteDueDate;

    @SerializedName("country_filter_list")
    private final List<String> countryFilterList;

    @SerializedName("id")
    private final String id;

    @SerializedName("max_mileage")
    private final Integer maxMileage;

    @SerializedName("min_mileage")
    private final Integer minMileage;

    @SerializedName("name")
    private final String name;

    @SerializedName("notes")
    private final String notes;

    @SerializedName("offset_due_date")
    private final Long offsetDueDate;

    @SerializedName("type")
    private final String type;

    @SerializedName("vehicle_model_ids")
    private final List<String> vehicleModelIds;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AutoReminder copy$default(AutoReminder autoReminder, String str, List list, String str2, String str3, String str4, Long l, Long l2, List list2, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = autoReminder.id;
        }
        if ((i & 2) != 0) {
            list = autoReminder.vehicleModelIds;
        }
        if ((i & 4) != 0) {
            str2 = autoReminder.name;
        }
        if ((i & 8) != 0) {
            str3 = autoReminder.notes;
        }
        if ((i & 16) != 0) {
            str4 = autoReminder.type;
        }
        if ((i & 32) != 0) {
            l = autoReminder.offsetDueDate;
        }
        if ((i & 64) != 0) {
            l2 = autoReminder.absoluteDueDate;
        }
        if ((i & 128) != 0) {
            list2 = autoReminder.countryFilterList;
        }
        if ((i & 256) != 0) {
            num = autoReminder.minMileage;
        }
        if ((i & 512) != 0) {
            num2 = autoReminder.maxMileage;
        }
        Integer num3 = num;
        Integer num4 = num2;
        Long l3 = l2;
        List list3 = list2;
        String str5 = str4;
        Long l4 = l;
        return autoReminder.copy(str, list, str2, str3, str5, l4, l3, list3, num3, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getMaxMileage() {
        return this.maxMileage;
    }

    public final List<String> component2() {
        return this.vehicleModelIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getOffsetDueDate() {
        return this.offsetDueDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getAbsoluteDueDate() {
        return this.absoluteDueDate;
    }

    public final List<String> component8() {
        return this.countryFilterList;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getMinMileage() {
        return this.minMileage;
    }

    public final AutoReminder copy(String id, List<String> vehicleModelIds, String name, String notes, String type, Long offsetDueDate, Long absoluteDueDate, List<String> countryFilterList, Integer minMileage, Integer maxMileage) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(type, "type");
        return new AutoReminder(id, vehicleModelIds, name, notes, type, offsetDueDate, absoluteDueDate, countryFilterList, minMileage, maxMileage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoReminder)) {
            return false;
        }
        AutoReminder autoReminder = (AutoReminder) other;
        return Intrinsics.areEqual(this.id, autoReminder.id) && Intrinsics.areEqual(this.vehicleModelIds, autoReminder.vehicleModelIds) && Intrinsics.areEqual(this.name, autoReminder.name) && Intrinsics.areEqual(this.notes, autoReminder.notes) && Intrinsics.areEqual(this.type, autoReminder.type) && Intrinsics.areEqual(this.offsetDueDate, autoReminder.offsetDueDate) && Intrinsics.areEqual(this.absoluteDueDate, autoReminder.absoluteDueDate) && Intrinsics.areEqual(this.countryFilterList, autoReminder.countryFilterList) && Intrinsics.areEqual(this.minMileage, autoReminder.minMileage) && Intrinsics.areEqual(this.maxMileage, autoReminder.maxMileage);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        List<String> list = this.vehicleModelIds;
        int iHashCode2 = (((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.name.hashCode()) * 31) + this.notes.hashCode()) * 31) + this.type.hashCode()) * 31;
        Long l = this.offsetDueDate;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.absoluteDueDate;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<String> list2 = this.countryFilterList;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.minMileage;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxMileage;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "AutoReminder(id=" + this.id + ", vehicleModelIds=" + this.vehicleModelIds + ", name=" + this.name + ", notes=" + this.notes + ", type=" + this.type + ", offsetDueDate=" + this.offsetDueDate + ", absoluteDueDate=" + this.absoluteDueDate + ", countryFilterList=" + this.countryFilterList + ", minMileage=" + this.minMileage + ", maxMileage=" + this.maxMileage + Constants.CLOSER;
    }

    public AutoReminder(String id, List<String> list, String name, String notes, String type, Long l, Long l2, List<String> list2, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.vehicleModelIds = list;
        this.name = name;
        this.notes = notes;
        this.type = type;
        this.offsetDueDate = l;
        this.absoluteDueDate = l2;
        this.countryFilterList = list2;
        this.minMileage = num;
        this.maxMileage = num2;
    }

    public final String getId() {
        return this.id;
    }

    public final List<String> getVehicleModelIds() {
        return this.vehicleModelIds;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getType() {
        return this.type;
    }

    public final Long getOffsetDueDate() {
        return this.offsetDueDate;
    }

    public final Long getAbsoluteDueDate() {
        return this.absoluteDueDate;
    }

    public final List<String> getCountryFilterList() {
        return this.countryFilterList;
    }

    public final Integer getMinMileage() {
        return this.minMileage;
    }

    public final Integer getMaxMileage() {
        return this.maxMileage;
    }

    public final long calculateDueDate() {
        if (this.offsetDueDate != null) {
            return System.currentTimeMillis() + (this.offsetDueDate.longValue() * ((long) 1000));
        }
        Long l = this.absoluteDueDate;
        if (l != null) {
            return l.longValue() * ((long) 1000);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        calendar.set(11, 12);
        calendar.set(12, 0);
        return calendar.getTimeInMillis();
    }
}
