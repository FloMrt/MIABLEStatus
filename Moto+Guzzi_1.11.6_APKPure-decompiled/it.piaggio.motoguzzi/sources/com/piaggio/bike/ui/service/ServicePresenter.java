package com.piaggio.bike.ui.service;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.entities.ServiceProgram;
import com.piaggio.bike.data.model.Dealer;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.vehicle.BaseVehicleDataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.ServiceDao;
import com.piaggio.bike.database.entities.Service;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorActivity;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.olingo.odata2.core.batch.v2.BatchLineReader;
import timber.log.Timber;

/* JADX INFO: compiled from: ServicePresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J*\u0010\u001a\u001a\u00020\u00142\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010&\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR#\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006'"}, d2 = {"Lcom/piaggio/bike/ui/service/ServicePresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/service/ServiceFragment;", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "<init>", "(Lcom/piaggio/bike/ui/service/ServiceFragment;Lcom/piaggio/bike/database/entities/Vehicle;)V", "getVehicle", "()Lcom/piaggio/bike/database/entities/Vehicle;", "setVehicle", "(Lcom/piaggio/bike/database/entities/Vehicle;)V", "mMapper", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getMMapper", "()Lcom/google/gson/Gson;", "mMapper$delegate", "Lkotlin/Lazy;", "start", "", "stop", "setDealerAsFavourite", DealerLocatorActivity.RESULT_EXTRA_DEALER, "Lcom/piaggio/bike/data/model/Dealer;", "updateNextService", "updateList", "serviceMap", "", "", "Lcom/piaggio/bike/database/entities/Service;", "serviceProgramList", "", "Lcom/piaggio/bike/data/entities/ServiceProgram;", "updateMaintenanceData", "operationsDoneCount", "", "updateVehicleData", "updateFavouriteDealer", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ServicePresenter {

    /* JADX INFO: renamed from: mMapper$delegate, reason: from kotlin metadata */
    private final Lazy mMapper;
    private Vehicle vehicle;
    private final ServiceFragment view;

    public final void stop() {
    }

    public ServicePresenter(ServiceFragment view, Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        this.view = view;
        this.vehicle = vehicle;
        this.mMapper = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.service.ServicePresenter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ServicePresenter.mMapper_delegate$lambda$0();
            }
        });
    }

    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    public final void setVehicle(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "<set-?>");
        this.vehicle = vehicle;
    }

    private final Gson getMMapper() {
        return (Gson) this.mMapper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson mMapper_delegate$lambda$0() {
        return new GsonBuilder().create();
    }

    public final void start() {
        String id;
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        if (associatedVehicle != null) {
            this.vehicle = associatedVehicle;
        }
        ServiceDao serviceDaoService = AppDatabase.INSTANCE.getINSTANCE().service();
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            id = "";
        }
        List<Service> all = serviceDaoService.getAll(id, this.vehicle.getSerial());
        HashMap map = new HashMap();
        int size = 0;
        for (Service service : all) {
            HashSet<String> hashSetOperationStringAsSet = Service.INSTANCE.operationStringAsSet(service.getOperations());
            map.put(service.getPlanId(), service);
            size += hashSetOperationStringAsSet.size();
        }
        VehicleModel vehicleModel = DataManager.INSTANCE.getVehicleModel(this.vehicle);
        int servicesFileRawResourceId = vehicleModel != null ? vehicleModel.getServicesFileRawResourceId() : 0;
        if (servicesFileRawResourceId != 0) {
            InputStream inputStreamOpenRawResource = this.view.requireContext().getResources().openRawResource(servicesFileRawResourceId);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                Gson mMapper = getMMapper();
                Intrinsics.checkNotNullExpressionValue(mMapper, "<get-mMapper>(...)");
                List<ServiceProgram> list = (List) mMapper.fromJson(text, new TypeToken<List<? extends ServiceProgram>>() { // from class: com.piaggio.bike.ui.service.ServicePresenter$start$$inlined$fromJson$1
                }.getType());
                Intrinsics.checkNotNull(list);
                updateList(map, list);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }
        updateMaintenanceData(size);
        updateFavouriteDealer();
        updateVehicleData(this.vehicle);
        updateNextService(this.vehicle);
    }

    public final void setDealerAsFavourite(Dealer dealer) {
        Intrinsics.checkNotNullParameter(dealer, "dealer");
        String json = getMMapper().toJson(dealer);
        PersistentPreferences persistentPreferences = PersistentPreferences.INSTANCE;
        Intrinsics.checkNotNull(json);
        persistentPreferences.setPreferredDealer(json);
        updateFavouriteDealer();
    }

    private final void updateNextService(Vehicle vehicle) {
        String strValueOf;
        VehicleModel vehicleModel = DataManager.INSTANCE.getVehicleModel(vehicle);
        if (vehicleModel == null || !vehicleModel.getTotalMileageFromOdometer()) {
            this.view.updateNextService$app_motoguzziRelease(null);
            return;
        }
        String serial = vehicle.getSerial();
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        if (Intrinsics.areEqual(serial, associatedVehicle != null ? associatedVehicle.getSerial() : null)) {
            BaseVehicleDataManager vehicleDataManager = DataManager.INSTANCE.getVehicleDataManager();
            VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
            Intrinsics.checkNotNull(associatedVehicleModel);
            Double kilometersToNextService = vehicleDataManager.getKilometersToNextService(vehicle, associatedVehicleModel);
            Integer numValueOf = kilometersToNextService != null ? Integer.valueOf((int) DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(kilometersToNextService.doubleValue())) : null;
            ServiceFragment serviceFragment = this.view;
            if (numValueOf == null || (strValueOf = String.valueOf(numValueOf.intValue())) == null) {
                strValueOf = BatchLineReader.DOUBLE_DASH;
            }
            serviceFragment.updateNextService$app_motoguzziRelease(strValueOf + " " + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol());
        }
    }

    private final void updateList(Map<String, Service> serviceMap, List<ServiceProgram> serviceProgramList) {
        this.view.updateList$app_motoguzziRelease(serviceProgramList, serviceMap);
    }

    private final void updateMaintenanceData(int operationsDoneCount) {
        this.view.updateOperationsCount$app_motoguzziRelease(operationsDoneCount);
    }

    private final void updateVehicleData(Vehicle vehicle) {
        ServiceFragment serviceFragment = this.view;
        String name = vehicle.getName();
        if (name == null) {
            name = "";
        }
        serviceFragment.updateVehicleData$app_motoguzziRelease(name);
    }

    private final void updateFavouriteDealer() {
        String preferredDealer = PersistentPreferences.INSTANCE.getPreferredDealer();
        if (preferredDealer.length() > 0) {
            try {
                Gson mMapper = getMMapper();
                Intrinsics.checkNotNullExpressionValue(mMapper, "<get-mMapper>(...)");
                Dealer dealer = (Dealer) mMapper.fromJson(preferredDealer, new TypeToken<Dealer>() { // from class: com.piaggio.bike.ui.service.ServicePresenter$updateFavouriteDealer$$inlined$fromJson$1
                }.getType());
                this.view.updateFavouriteDealer$app_motoguzziRelease(dealer.getProperties().getCompanyName(), dealer.getProperties().getAddress() + ", " + dealer.getProperties().getCity());
            } catch (Exception e) {
                Timber.INSTANCE.e(e);
            }
        }
    }
}
