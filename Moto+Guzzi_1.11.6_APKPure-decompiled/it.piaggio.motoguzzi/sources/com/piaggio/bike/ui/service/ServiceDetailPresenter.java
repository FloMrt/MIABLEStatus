package com.piaggio.bike.ui.service;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.entities.ServiceProgram;
import com.piaggio.bike.data.model.Dealer;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.entities.Service;
import com.piaggio.bike.database.entities.Vehicle;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import timber.log.Timber;

/* JADX INFO: compiled from: ServiceDetailPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020*J\u0006\u0010,\u001a\u00020*J\u0016\u00100\u001a\u00020*2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0016J\u0006\u00104\u001a\u00020*J\u0006\u00105\u001a\u00020\u0016J\u0012\u00106\u001a\u00020*2\b\u00107\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u00108\u001a\u00020*H\u0002J\b\u00109\u001a\u00020*H\u0002J\b\u0010:\u001a\u00020*H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0018@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010$\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u000b0.j\b\u0012\u0004\u0012\u00020\u000b`/X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/piaggio/bike/ui/service/ServiceDetailPresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/service/ServiceDetailFragment;", "serviceProgram", "Lcom/piaggio/bike/data/entities/ServiceProgram;", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "<init>", "(Lcom/piaggio/bike/ui/service/ServiceDetailFragment;Lcom/piaggio/bike/data/entities/ServiceProgram;Lcom/piaggio/bike/database/entities/Vehicle;)V", "TAG", "", "kotlin.jvm.PlatformType", "mService", "Lcom/piaggio/bike/database/entities/Service;", "mMapper", "Lcom/google/gson/Gson;", "getMMapper", "()Lcom/google/gson/Gson;", "mMapper$delegate", "Lkotlin/Lazy;", "isUpdate", "", "value", "", "vehicleKm", "getVehicleKm", "()Ljava/lang/Long;", "setVehicleKm", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "serviceDate", "getServiceDate", "()J", "setServiceDate", "(J)V", "dealerName", "getDealerName", "()Ljava/lang/String;", "setDealerName", "(Ljava/lang/String;)V", "start", "", "stop", "saveService", "operationsSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "checkIntervention", "intervention", "Lcom/piaggio/bike/data/entities/ServiceProgram$Intervention;", "checked", "onSaveServiceClick", "allSelected", "updateList", "service", "updateServiceTitle", "updateGarageName", "checkSaveButton", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ServiceDetailPresenter {
    private final String TAG;
    private String dealerName;
    private boolean isUpdate;

    /* JADX INFO: renamed from: mMapper$delegate, reason: from kotlin metadata */
    private final Lazy mMapper;
    private Service mService;
    private final HashSet<String> operationsSet;
    private long serviceDate;
    private final ServiceProgram serviceProgram;
    private final Vehicle vehicle;
    private Long vehicleKm;
    private final ServiceDetailFragment view;

    public final void stop() {
    }

    public ServiceDetailPresenter(ServiceDetailFragment view, ServiceProgram serviceProgram, Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(serviceProgram, "serviceProgram");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        this.view = view;
        this.serviceProgram = serviceProgram;
        this.vehicle = vehicle;
        this.TAG = "ServiceDetailPresenter";
        this.mMapper = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.service.ServiceDetailPresenter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ServiceDetailPresenter.mMapper_delegate$lambda$0();
            }
        });
        this.serviceDate = System.currentTimeMillis();
        this.operationsSet = new HashSet<>();
    }

    private final Gson getMMapper() {
        return (Gson) this.mMapper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson mMapper_delegate$lambda$0() {
        return new GsonBuilder().create();
    }

    public final Long getVehicleKm() {
        return this.vehicleKm;
    }

    public final void setVehicleKm(Long l) {
        this.vehicleKm = l;
        checkSaveButton();
    }

    public final long getServiceDate() {
        return this.serviceDate;
    }

    public final void setServiceDate(long j) {
        this.serviceDate = j;
        checkSaveButton();
    }

    public final String getDealerName() {
        return this.dealerName;
    }

    public final void setDealerName(String str) {
        this.dealerName = str;
        checkSaveButton();
    }

    public final void start() {
        String companyName;
        Dealer.Properties properties;
        String preferredDealer = PersistentPreferences.INSTANCE.getPreferredDealer();
        if (preferredDealer.length() > 0) {
            Gson mMapper = getMMapper();
            Intrinsics.checkNotNullExpressionValue(mMapper, "<get-mMapper>(...)");
            Dealer dealer = (Dealer) mMapper.fromJson(preferredDealer, new TypeToken<Dealer>() { // from class: com.piaggio.bike.ui.service.ServiceDetailPresenter$start$$inlined$fromJson$1
            }.getType());
            if (dealer == null || (properties = dealer.getProperties()) == null || (companyName = properties.getCompanyName()) == null) {
                companyName = "";
            }
            setDealerName(companyName);
        }
        Service service = AppDatabase.INSTANCE.getINSTANCE().service().get(this.vehicle.getSerial(), this.vehicle.getUserId(), this.serviceProgram.getId());
        this.mService = service;
        if (service != null) {
            setVehicleKm(Long.valueOf(service.getKm()));
            setServiceDate(service.getDate());
            setDealerName(service.getDealerName());
        } else {
            Double lastServiceKm = this.vehicle.getLastServiceKm();
            if (lastServiceKm != null) {
                setVehicleKm(Long.valueOf((long) lastServiceKm.doubleValue()));
            }
            setServiceDate(System.currentTimeMillis());
        }
        updateList(this.mService);
        boolean z = this.mService != null;
        this.isUpdate = z;
        this.view.setSaveButton$app_motoguzziRelease(z);
        updateServiceTitle();
        updateGarageName();
    }

    public final void saveService() {
        Timber.INSTANCE.d("saveService", new Object[0]);
        String strOperationListAsString = Service.INSTANCE.operationListAsString(CollectionsKt.toList(this.operationsSet));
        String str = this.dealerName;
        long j = this.serviceDate;
        Long l = this.vehicleKm;
        long jLongValue = l != null ? l.longValue() : 0L;
        Service service = this.mService;
        if (service != null) {
            service.setOperations(strOperationListAsString);
            service.setDealerName(str);
            service.setDate(j);
            service.setKm(jLongValue);
        } else {
            service = new Service(this.vehicle.getSerial(), this.serviceProgram.getId(), this.vehicle.getUserId(), jLongValue, j, "", str, strOperationListAsString, null);
        }
        Timber.INSTANCE.d("saving service: " + service, new Object[0]);
        DataManager.INSTANCE.insertOrUpdateService(service);
        if (!this.isUpdate) {
            DataManager.INSTANCE.setVehicleLastService(Double.valueOf(Double.parseDouble(this.serviceProgram.getId())));
        }
        this.view.onServiceSaved$app_motoguzziRelease();
    }

    public final void checkIntervention(ServiceProgram.Intervention intervention, boolean checked) {
        Intrinsics.checkNotNullParameter(intervention, "intervention");
        if (checked) {
            this.operationsSet.add(intervention.getId());
        } else {
            this.operationsSet.remove(intervention.getId());
        }
    }

    public final void onSaveServiceClick() {
        this.view.showRegisterBottomSheetDialog$app_motoguzziRelease(this.vehicleKm, Long.valueOf(this.serviceDate), this.dealerName);
        checkSaveButton();
    }

    public final boolean allSelected() {
        return !this.operationsSet.isEmpty();
    }

    private final void updateList(Service service) {
        this.view.updateList$app_motoguzziRelease(this.serviceProgram.getInterventionList(), service);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0041  */
    private final void updateServiceTitle() {
        String title;
        Double doubleOrNull = StringsKt.toDoubleOrNull(this.serviceProgram.getTitle());
        if (doubleOrNull != null) {
            title = ((int) DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(doubleOrNull.doubleValue())) + " " + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol();
            if (title == null) {
                title = this.serviceProgram.getTitle();
            }
        } else {
            title = this.serviceProgram.getTitle();
        }
        ServiceDetailFragment serviceDetailFragment = this.view;
        String string = serviceDetailFragment.getString(R.string.service_detail_title, title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        serviceDetailFragment.updateServiceTitle$app_motoguzziRelease(string);
    }

    private final void updateGarageName() {
        this.view.updateGarageName$app_motoguzziRelease(this.dealerName);
    }

    private final void checkSaveButton() {
        this.view.saveButtonEnabled$app_motoguzziRelease(this.vehicleKm != null);
    }
}
