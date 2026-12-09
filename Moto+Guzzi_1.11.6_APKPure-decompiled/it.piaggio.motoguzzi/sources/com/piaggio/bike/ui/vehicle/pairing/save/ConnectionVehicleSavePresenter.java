package com.piaggio.bike.ui.vehicle.pairing.save;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.appdoit.utils.image.XRImageUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ConnectionVehicleSavePresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0014\u001a\u00020\u0015J5\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00070\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/save/ConnectionVehicleSavePresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/vehicle/pairing/save/ConnectionVehicleSaveFragment;", DeviceRequestsHelper.DEVICE_INFO_MODEL, "Lcom/piaggio/bike/data/vehicle/VehicleModel;", VehicleService.EXTRA_VEHICLE_SERIAL, "", "<init>", "(Lcom/piaggio/bike/ui/vehicle/pairing/save/ConnectionVehicleSaveFragment;Lcom/piaggio/bike/data/vehicle/VehicleModel;Ljava/lang/String;)V", "TAG", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "user", "Lcom/piaggio/bike/database/entities/User;", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "mVehicleImageUri", "Landroid/net/Uri;", "start", "", "saveVehicle", "vehicleName", "engineSize", "year", "vin", "lastServiceCheck", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "onPhotoPicked", "Landroid/graphics/Bitmap;", "imageUri", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConnectionVehicleSavePresenter {
    private final String TAG;
    private Uri mVehicleImageUri;
    private final VehicleModel model;
    private final String serial;
    private final User user;
    private Vehicle vehicle;
    private final ConnectionVehicleSaveFragment view;

    public ConnectionVehicleSavePresenter(ConnectionVehicleSaveFragment view, VehicleModel model, String serial) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(serial, "serial");
        this.view = view;
        this.model = model;
        this.serial = serial;
        this.TAG = "ConnectionVehicleSavePresenter";
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null) {
            throw new IllegalStateException("user is null");
        }
        this.user = currentUser;
        Vehicle vehicle = new Vehicle(serial, currentUser.getId());
        vehicle.setModel(model.toString());
        vehicle.setEngine(model.getEngineSize());
        vehicle.setSerial(serial);
        vehicle.setBTPaired(true);
        this.vehicle = vehicle;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void start() {
        this.view.setupViews$app_motoguzziRelease(this.vehicle);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSavePresenter$saveVehicle$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionVehicleSavePresenter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSavePresenter$saveVehicle$1", f = "ConnectionVehicleSavePresenter.kt", i = {0}, l = {61}, m = "invokeSuspend", n = {"$this$launch"}, nl = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $engineSize;
        final /* synthetic */ Long $lastServiceCheck;
        final /* synthetic */ String $vehicleName;
        final /* synthetic */ String $vin;
        final /* synthetic */ String $year;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, String str3, String str4, Long l, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$vehicleName = str;
            this.$vin = str2;
            this.$engineSize = str3;
            this.$year = str4;
            this.$lastServiceCheck = l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ConnectionVehicleSavePresenter.this.new AnonymousClass1(this.$vehicleName, this.$vin, this.$engineSize, this.$year, this.$lastServiceCheck, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConnectionVehicleSavePresenter.this.view.showWaitDialog();
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new C00971(ConnectionVehicleSavePresenter.this, this.$vehicleName, this.$vin, this.$engineSize, this.$year, this.$lastServiceCheck, null), 2, null).await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (Intrinsics.areEqual(ConnectionVehicleSavePresenter.this.model.getEngineSizeUnit(), "kW") || (Intrinsics.areEqual(ConnectionVehicleSavePresenter.this.model.getEngineSizeUnit(), "cc") && Integer.parseInt(ConnectionVehicleSavePresenter.this.model.getEngineSize()) <= 150)) {
                PersistentPreferences.INSTANCE.setAvoidTollRoutes(true);
                PersistentPreferences.INSTANCE.setAvoidHighwayRoutes(true);
            }
            BaseFragment.dismissWaitDialog$default(ConnectionVehicleSavePresenter.this.view, 0L, 1, null);
            ConnectionVehicleSavePresenter.this.view.onVehicleSaved$app_motoguzziRelease();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSavePresenter$saveVehicle$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ConnectionVehicleSavePresenter.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/piaggio/bike/database/entities/Vehicle;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSavePresenter$saveVehicle$1$1", f = "ConnectionVehicleSavePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C00971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Vehicle>, Object> {
            final /* synthetic */ String $engineSize;
            final /* synthetic */ Long $lastServiceCheck;
            final /* synthetic */ String $vehicleName;
            final /* synthetic */ String $vin;
            final /* synthetic */ String $year;
            int label;
            final /* synthetic */ ConnectionVehicleSavePresenter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00971(ConnectionVehicleSavePresenter connectionVehicleSavePresenter, String str, String str2, String str3, String str4, Long l, Continuation<? super C00971> continuation) {
                super(2, continuation);
                this.this$0 = connectionVehicleSavePresenter;
                this.$vehicleName = str;
                this.$vin = str2;
                this.$engineSize = str3;
                this.$year = str4;
                this.$lastServiceCheck = l;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00971(this.this$0, this.$vehicleName, this.$vin, this.$engineSize, this.$year, this.$lastServiceCheck, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Vehicle> continuation) {
                return ((C00971) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Vehicle vehicle = this.this$0.vehicle;
                    ConnectionVehicleSavePresenter connectionVehicleSavePresenter = this.this$0;
                    String str = this.$vehicleName;
                    String str2 = this.$vin;
                    String str3 = this.$engineSize;
                    String str4 = this.$year;
                    Long l = this.$lastServiceCheck;
                    vehicle.setModel(connectionVehicleSavePresenter.model.toString());
                    vehicle.setSerial(connectionVehicleSavePresenter.serial);
                    vehicle.setName(str);
                    vehicle.setVin(str2);
                    vehicle.setUserId(connectionVehicleSavePresenter.user.getId());
                    vehicle.setModelId(connectionVehicleSavePresenter.model.getModelId());
                    vehicle.setEngine(str3);
                    vehicle.setModelYear(str4);
                    vehicle.setLastServiceDate(l);
                    vehicle.setHasNavigator(Boxing.boxBoolean(connectionVehicleSavePresenter.model.getHasNavigator()));
                    DataManager.INSTANCE.insertOrUpdateVehicle(vehicle, connectionVehicleSavePresenter.mVehicleImageUri);
                    return vehicle;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void saveVehicle(String vehicleName, String engineSize, String year, String vin, Long lastServiceCheck) {
        Intrinsics.checkNotNullParameter(vehicleName, "vehicleName");
        Intrinsics.checkNotNullParameter(engineSize, "engineSize");
        Intrinsics.checkNotNullParameter(year, "year");
        Intrinsics.checkNotNullParameter(vin, "vin");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain(), null, new AnonymousClass1(vehicleName, vin, engineSize, year, lastServiceCheck, null), 2, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSavePresenter$onPhotoPicked$2, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionVehicleSavePresenter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSavePresenter$onPhotoPicked$2", f = "ConnectionVehicleSavePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ Uri $imageUri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Uri uri, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$imageUri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConnectionVehicleSavePresenter.this.new AnonymousClass2(this.$imageUri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ConnectionVehicleSavePresenter.this.mVehicleImageUri = this.$imageUri;
            XRImageUtils xRImageUtils = XRImageUtils.INSTANCE;
            Context contextRequireContext = ConnectionVehicleSavePresenter.this.view.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            return xRImageUtils.createBitmapFromUri(contextRequireContext, this.$imageUri, Boxing.boxInt(1000), Boxing.boxInt(1000));
        }
    }

    public final Object onPhotoPicked(Uri uri, Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(CoroutineScopeKt.MainScope().getCoroutineContext().plus(Dispatchers.getDefault()), new AnonymousClass2(uri, null), continuation);
    }
}
