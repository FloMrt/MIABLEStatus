package com.piaggio.bike.ui.vehicle.features.catalog;

import com.android.billingclient.api.ProductDetails;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.piaggio.bike.data.model.AdvancedFeature;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureCatalogContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract;", "", "Event", "State", "SideEffect", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeatureCatalogContract {

    /* JADX INFO: compiled from: FeatureCatalogContract.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$Event;", "", "CheckDashboardStatus", "SetupWithProductDetail", "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$Event$CheckDashboardStatus;", "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$Event$SetupWithProductDetail;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: FeatureCatalogContract.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011JV\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$Event$CheckDashboardStatus;", "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$Event;", "vin", "", DeviceRequestsHelper.DEVICE_INFO_MODEL, "submodel", "", "status", "installedHardware", "", "idmodelv", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/util/List;Ljava/lang/Integer;)V", "getVin", "()Ljava/lang/String;", "getModel", "getSubmodel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "()I", "getInstalledHardware", "()Ljava/util/List;", "getIdmodelv", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/util/List;Ljava/lang/Integer;)Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$Event$CheckDashboardStatus;", "equals", "", "other", "", "hashCode", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class CheckDashboardStatus implements Event {
            private final Integer idmodelv;
            private final List<String> installedHardware;
            private final String model;
            private final int status;
            private final Integer submodel;
            private final String vin;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CheckDashboardStatus copy$default(CheckDashboardStatus checkDashboardStatus, String str, String str2, Integer num, int i, List list, Integer num2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = checkDashboardStatus.vin;
                }
                if ((i2 & 2) != 0) {
                    str2 = checkDashboardStatus.model;
                }
                if ((i2 & 4) != 0) {
                    num = checkDashboardStatus.submodel;
                }
                if ((i2 & 8) != 0) {
                    i = checkDashboardStatus.status;
                }
                if ((i2 & 16) != 0) {
                    list = checkDashboardStatus.installedHardware;
                }
                if ((i2 & 32) != 0) {
                    num2 = checkDashboardStatus.idmodelv;
                }
                List list2 = list;
                Integer num3 = num2;
                return checkDashboardStatus.copy(str, str2, num, i, list2, num3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getVin() {
                return this.vin;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getModel() {
                return this.model;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Integer getSubmodel() {
                return this.submodel;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getStatus() {
                return this.status;
            }

            public final List<String> component5() {
                return this.installedHardware;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final Integer getIdmodelv() {
                return this.idmodelv;
            }

            public final CheckDashboardStatus copy(String vin, String model, Integer submodel, int status, List<String> installedHardware, Integer idmodelv) {
                Intrinsics.checkNotNullParameter(vin, "vin");
                Intrinsics.checkNotNullParameter(model, "model");
                return new CheckDashboardStatus(vin, model, submodel, status, installedHardware, idmodelv);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CheckDashboardStatus)) {
                    return false;
                }
                CheckDashboardStatus checkDashboardStatus = (CheckDashboardStatus) other;
                return Intrinsics.areEqual(this.vin, checkDashboardStatus.vin) && Intrinsics.areEqual(this.model, checkDashboardStatus.model) && Intrinsics.areEqual(this.submodel, checkDashboardStatus.submodel) && this.status == checkDashboardStatus.status && Intrinsics.areEqual(this.installedHardware, checkDashboardStatus.installedHardware) && Intrinsics.areEqual(this.idmodelv, checkDashboardStatus.idmodelv);
            }

            public int hashCode() {
                int iHashCode = ((this.vin.hashCode() * 31) + this.model.hashCode()) * 31;
                Integer num = this.submodel;
                int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.status)) * 31;
                List<String> list = this.installedHardware;
                int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
                Integer num2 = this.idmodelv;
                return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
            }

            public String toString() {
                return "CheckDashboardStatus(vin=" + this.vin + ", model=" + this.model + ", submodel=" + this.submodel + ", status=" + this.status + ", installedHardware=" + this.installedHardware + ", idmodelv=" + this.idmodelv + Constants.CLOSER;
            }

            public CheckDashboardStatus(String vin, String model, Integer num, int i, List<String> list, Integer num2) {
                Intrinsics.checkNotNullParameter(vin, "vin");
                Intrinsics.checkNotNullParameter(model, "model");
                this.vin = vin;
                this.model = model;
                this.submodel = num;
                this.status = i;
                this.installedHardware = list;
                this.idmodelv = num2;
            }

            public /* synthetic */ CheckDashboardStatus(String str, String str2, Integer num, int i, List list, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, num, i, (i2 & 16) != 0 ? null : list, num2);
            }

            public final String getVin() {
                return this.vin;
            }

            public final String getModel() {
                return this.model;
            }

            public final Integer getSubmodel() {
                return this.submodel;
            }

            public final int getStatus() {
                return this.status;
            }

            public final List<String> getInstalledHardware() {
                return this.installedHardware;
            }

            public final Integer getIdmodelv() {
                return this.idmodelv;
            }
        }

        /* JADX INFO: compiled from: FeatureCatalogContract.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$Event$SetupWithProductDetail;", "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$Event;", "productDetailsList", "", "Lcom/android/billingclient/api/ProductDetails;", "<init>", "(Ljava/util/List;)V", "getProductDetailsList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class SetupWithProductDetail implements Event {
            private final List<ProductDetails> productDetailsList;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SetupWithProductDetail copy$default(SetupWithProductDetail setupWithProductDetail, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = setupWithProductDetail.productDetailsList;
                }
                return setupWithProductDetail.copy(list);
            }

            public final List<ProductDetails> component1() {
                return this.productDetailsList;
            }

            public final SetupWithProductDetail copy(List<ProductDetails> productDetailsList) {
                Intrinsics.checkNotNullParameter(productDetailsList, "productDetailsList");
                return new SetupWithProductDetail(productDetailsList);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SetupWithProductDetail) && Intrinsics.areEqual(this.productDetailsList, ((SetupWithProductDetail) other).productDetailsList);
            }

            public int hashCode() {
                return this.productDetailsList.hashCode();
            }

            public String toString() {
                return "SetupWithProductDetail(productDetailsList=" + this.productDetailsList + Constants.CLOSER;
            }

            public SetupWithProductDetail(List<ProductDetails> productDetailsList) {
                Intrinsics.checkNotNullParameter(productDetailsList, "productDetailsList");
                this.productDetailsList = productDetailsList;
            }

            public final List<ProductDetails> getProductDetailsList() {
                return this.productDetailsList;
            }
        }
    }

    /* JADX INFO: compiled from: FeatureCatalogContract.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$State;", "", "loading", "", "productIds", "", "", "advancedFeatures", "Lcom/piaggio/bike/data/model/AdvancedFeature;", "<init>", "(ZLjava/util/List;Ljava/util/List;)V", "getLoading", "()Z", "getProductIds", "()Ljava/util/List;", "getAdvancedFeatures", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final List<AdvancedFeature> advancedFeatures;
        private final boolean loading;
        private final List<String> productIds;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, boolean z, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = state.loading;
            }
            if ((i & 2) != 0) {
                list = state.productIds;
            }
            if ((i & 4) != 0) {
                list2 = state.advancedFeatures;
            }
            return state.copy(z, list, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        public final List<String> component2() {
            return this.productIds;
        }

        public final List<AdvancedFeature> component3() {
            return this.advancedFeatures;
        }

        public final State copy(boolean loading, List<String> productIds, List<AdvancedFeature> advancedFeatures) {
            Intrinsics.checkNotNullParameter(productIds, "productIds");
            Intrinsics.checkNotNullParameter(advancedFeatures, "advancedFeatures");
            return new State(loading, productIds, advancedFeatures);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.loading == state.loading && Intrinsics.areEqual(this.productIds, state.productIds) && Intrinsics.areEqual(this.advancedFeatures, state.advancedFeatures);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.loading) * 31) + this.productIds.hashCode()) * 31) + this.advancedFeatures.hashCode();
        }

        public String toString() {
            return "State(loading=" + this.loading + ", productIds=" + this.productIds + ", advancedFeatures=" + this.advancedFeatures + Constants.CLOSER;
        }

        public State(boolean z, List<String> productIds, List<AdvancedFeature> advancedFeatures) {
            Intrinsics.checkNotNullParameter(productIds, "productIds");
            Intrinsics.checkNotNullParameter(advancedFeatures, "advancedFeatures");
            this.loading = z;
            this.productIds = productIds;
            this.advancedFeatures = advancedFeatures;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final List<String> getProductIds() {
            return this.productIds;
        }

        public final List<AdvancedFeature> getAdvancedFeatures() {
            return this.advancedFeatures;
        }

        /* JADX INFO: compiled from: FeatureCatalogContract.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$State$Companion;", "", "<init>", "()V", "idle", "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$State;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final State idle() {
                return new State(false, CollectionsKt.emptyList(), CollectionsKt.emptyList());
            }
        }
    }

    /* JADX INFO: compiled from: FeatureCatalogContract.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$SideEffect;", "", "FailToLoadAdvancedFeatures", "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$SideEffect$FailToLoadAdvancedFeatures;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface SideEffect {

        /* JADX INFO: compiled from: FeatureCatalogContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$SideEffect$FailToLoadAdvancedFeatures;", "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$SideEffect;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class FailToLoadAdvancedFeatures implements SideEffect {
            public static final FailToLoadAdvancedFeatures INSTANCE = new FailToLoadAdvancedFeatures();

            private FailToLoadAdvancedFeatures() {
            }
        }
    }
}
