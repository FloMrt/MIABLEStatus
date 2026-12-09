package com.piaggio.bike.ui.home.header;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.appdoit.utils.image.XRImageUtils;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.BaseVehicleDataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.entities.Activity;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.database.livedata.ActivityLiveData;
import com.piaggio.bike.database.livedata.VehicleLiveData;
import com.piaggio.bike.databinding.FragmentHomeHeaderAssociatedBinding;
import com.piaggio.bike.databinding.ViewHomeVehicleInfoItemBinding;
import java.io.File;
import java.text.DecimalFormat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: HomeHeaderAssociatedFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001dH\u0016J\b\u0010!\u001a\u00020\u001dH\u0002J\u0016\u0010\"\u001a\u00020\u001d2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0010H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/piaggio/bike/ui/home/header/HomeHeaderAssociatedFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentHomeHeaderAssociatedBinding;", "<init>", "()V", "activityDataProvider", "Lcom/piaggio/bike/database/livedata/ActivityLiveData;", "activityLiveDataObserver", "Landroidx/lifecycle/Observer;", "", "Lcom/piaggio/bike/database/entities/Activity;", "activityLiveData", "Landroidx/lifecycle/LiveData;", "vehicleDataProvider", "Lcom/piaggio/bike/database/livedata/VehicleLiveData;", "vehicleLiveDataObserver", "Lcom/piaggio/bike/database/entities/Vehicle;", "vehicleLiveData", "distanceFormatter", "Ljava/text/DecimalFormat;", "getDistanceFormatter", "()Ljava/text/DecimalFormat;", "setDistanceFormatter", "(Ljava/text/DecimalFormat;)V", "avgConsumptionFormatter", "getAvgConsumptionFormatter", "setAvgConsumptionFormatter", "activityList", "onAttach", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "bindView", "setupLayout", "updateLiveData", "vehicle", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HomeHeaderAssociatedFragment extends BaseViewBindingFragment<FragmentHomeHeaderAssociatedBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ActivityLiveData activityDataProvider;
    private List<Activity> activityList;
    private LiveData<List<Activity>> activityLiveData;
    private Observer<List<Activity>> activityLiveDataObserver;
    private DecimalFormat avgConsumptionFormatter;
    private DecimalFormat distanceFormatter;
    private VehicleLiveData vehicleDataProvider;
    private LiveData<Vehicle> vehicleLiveData;
    private Observer<Vehicle> vehicleLiveDataObserver;

    @JvmStatic
    public static final HomeHeaderAssociatedFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.header.HomeHeaderAssociatedFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: HomeHeaderAssociatedFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentHomeHeaderAssociatedBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentHomeHeaderAssociatedBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentHomeHeaderAssociatedBinding;", 0);
        }

        public final FragmentHomeHeaderAssociatedBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentHomeHeaderAssociatedBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentHomeHeaderAssociatedBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public HomeHeaderAssociatedFragment() {
        super(AnonymousClass1.INSTANCE);
        this.distanceFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
        this.avgConsumptionFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
    }

    public final DecimalFormat getDistanceFormatter() {
        return this.distanceFormatter;
    }

    public final void setDistanceFormatter(DecimalFormat decimalFormat) {
        Intrinsics.checkNotNullParameter(decimalFormat, "<set-?>");
        this.distanceFormatter = decimalFormat;
    }

    public final DecimalFormat getAvgConsumptionFormatter() {
        return this.avgConsumptionFormatter;
    }

    public final void setAvgConsumptionFormatter(DecimalFormat decimalFormat) {
        Intrinsics.checkNotNullParameter(decimalFormat, "<set-?>");
        this.avgConsumptionFormatter = decimalFormat;
    }

    /* JADX INFO: compiled from: HomeHeaderAssociatedFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/home/header/HomeHeaderAssociatedFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/home/header/HomeHeaderAssociatedFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final HomeHeaderAssociatedFragment newInstance() {
            return new HomeHeaderAssociatedFragment();
        }
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        HomeHeaderAssociatedFragment homeHeaderAssociatedFragment = this;
        this.activityDataProvider = (ActivityLiveData) new ViewModelProvider(homeHeaderAssociatedFragment).get(ActivityLiveData.class);
        this.vehicleDataProvider = (VehicleLiveData) new ViewModelProvider(homeHeaderAssociatedFragment).get(VehicleLiveData.class);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        ImageView logo = getViewBinding().logo;
        Intrinsics.checkNotNullExpressionValue(logo, "logo");
        BaseFragment.spacingWithStatusBar$default(this, logo, true, 0, 4, null);
        setupLayout();
    }

    private final void setupLayout() {
        String id;
        String vehiclePictureResourceName;
        String modelName;
        TextView textView = getViewBinding().vehicleModel;
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        String str = "";
        textView.setText((associatedVehicleModel == null || (modelName = associatedVehicleModel.getModelName()) == null) ? "" : modelName);
        String associatedVehicleSerial = DataManager.INSTANCE.getAssociatedVehicleSerial();
        if (associatedVehicleSerial == null) {
            associatedVehicleSerial = "";
        }
        ActivityLiveData activityLiveData = this.activityDataProvider;
        VehicleLiveData vehicleLiveData = null;
        if (activityLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityDataProvider");
            activityLiveData = null;
        }
        LiveData<List<Activity>> allTripActivities = activityLiveData.getAllTripActivities(AppDatabase.INSTANCE.getINSTANCE().activity(), associatedVehicleSerial);
        Observer<List<Activity>> observer = new Observer() { // from class: com.piaggio.bike.ui.home.header.HomeHeaderAssociatedFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HomeHeaderAssociatedFragment.setupLayout$lambda$0$0(this.f$0, (List) obj);
            }
        };
        allTripActivities.observe(getViewLifecycleOwner(), observer);
        this.activityLiveDataObserver = observer;
        this.activityLiveData = allTripActivities;
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            id = "";
        }
        VehicleLiveData vehicleLiveData2 = this.vehicleDataProvider;
        if (vehicleLiveData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vehicleDataProvider");
        } else {
            vehicleLiveData = vehicleLiveData2;
        }
        LiveData<Vehicle> vehicle = vehicleLiveData.getVehicle(AppDatabase.INSTANCE.getINSTANCE().vehicle(), associatedVehicleSerial, id);
        Observer<Vehicle> observer2 = new Observer() { // from class: com.piaggio.bike.ui.home.header.HomeHeaderAssociatedFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HomeHeaderAssociatedFragment.setupLayout$lambda$1$0(this.f$0, (Vehicle) obj);
            }
        };
        vehicle.observe(getViewLifecycleOwner(), observer2);
        this.vehicleLiveDataObserver = observer2;
        this.vehicleLiveData = vehicle;
        ViewHomeVehicleInfoItemBinding viewHomeVehicleInfoItemBinding = getViewBinding().vehicleKilometers;
        viewHomeVehicleInfoItemBinding.icon.setImageResource(R.drawable.ic_distance);
        viewHomeVehicleInfoItemBinding.label.setText(getString(R.string.home_widget_authenticated_info_distance_vehicle));
        viewHomeVehicleInfoItemBinding.labelUnit.setText(DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol());
        ViewHomeVehicleInfoItemBinding viewHomeVehicleInfoItemBinding2 = getViewBinding().appKilometers;
        viewHomeVehicleInfoItemBinding2.icon.setImageResource(R.drawable.ic_distance);
        viewHomeVehicleInfoItemBinding2.label.setText(getString(R.string.home_widget_authenticated_info_distance_app));
        viewHomeVehicleInfoItemBinding2.labelUnit.setText(DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol());
        ViewHomeVehicleInfoItemBinding viewHomeVehicleInfoItemBinding3 = getViewBinding().avgConsumption;
        viewHomeVehicleInfoItemBinding3.icon.setImageResource(R.drawable.ic_avg_cons);
        viewHomeVehicleInfoItemBinding3.label.setText(getString(R.string.home_widget_authenticated_info_average_consumption));
        viewHomeVehicleInfoItemBinding3.labelUnit.setText(DataManager.INSTANCE.getVehicleDataManager().getFuelConsumptionUnit().getSymbol());
        File associatedVehiclePhotoFile = DataManager.INSTANCE.getAssociatedVehiclePhotoFile();
        if (associatedVehiclePhotoFile != null) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(associatedVehiclePhotoFile.getAbsolutePath());
            Bitmap bitmapExtractThumbnail = ThumbnailUtils.extractThumbnail(bitmapDecodeFile, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight());
            ImageView imageView = getViewBinding().vehicleImage;
            XRImageUtils xRImageUtils = XRImageUtils.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Intrinsics.checkNotNull(bitmapExtractThumbnail);
            imageView.setImageDrawable(xRImageUtils.createRoundedDrawable(contextRequireContext, bitmapExtractThumbnail));
            return;
        }
        VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicleModel2 != null && (vehiclePictureResourceName = associatedVehicleModel2.getVehiclePictureResourceName()) != null) {
            str = vehiclePictureResourceName;
        }
        XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        int drawableResourceIdFromName = xRResourcesUtils.getDrawableResourceIdFromName(contextRequireContext2, str);
        XRImageUtils xRImageUtils2 = XRImageUtils.INSTANCE;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        Bitmap bitmapDecodeSampledBitmapFromResource = xRImageUtils2.decodeSampledBitmapFromResource(resources, drawableResourceIdFromName, 400, 400);
        int iMin = Math.min(bitmapDecodeSampledBitmapFromResource.getWidth(), bitmapDecodeSampledBitmapFromResource.getHeight());
        Bitmap bitmapExtractThumbnail2 = ThumbnailUtils.extractThumbnail(bitmapDecodeSampledBitmapFromResource, iMin, iMin);
        ImageView imageView2 = getViewBinding().vehicleImage;
        XRImageUtils xRImageUtils3 = XRImageUtils.INSTANCE;
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        Intrinsics.checkNotNull(bitmapExtractThumbnail2);
        imageView2.setImageDrawable(xRImageUtils3.createRoundedDrawable(contextRequireContext3, bitmapExtractThumbnail2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLayout$lambda$0$0(HomeHeaderAssociatedFragment homeHeaderAssociatedFragment, List activityList) {
        Intrinsics.checkNotNullParameter(activityList, "activityList");
        homeHeaderAssociatedFragment.activityList = activityList;
        homeHeaderAssociatedFragment.updateLiveData((List<Activity>) activityList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLayout$lambda$1$0(HomeHeaderAssociatedFragment homeHeaderAssociatedFragment, Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        homeHeaderAssociatedFragment.updateLiveData(vehicle);
    }

    private final void updateLiveData(List<Activity> activityList) {
        double consumedLiters;
        double updatedValue;
        if (activityList.size() > 0) {
            consumedLiters = 0.0d;
            updatedValue = 0.0d;
            for (Activity activity : activityList) {
                updatedValue += activity.getUpdatedValue();
                consumedLiters += activity.getConsumedLiters();
            }
        } else {
            consumedLiters = 0.0d;
            updatedValue = 0.0d;
        }
        double d = consumedLiters > 0.0d ? updatedValue / consumedLiters : 0.0d;
        double dDistanceFromMetricToCurrentUnit = DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(updatedValue);
        double dFuelConsumptionFromMetricToCurrentUnit = DataManager.INSTANCE.getVehicleDataManager().fuelConsumptionFromMetricToCurrentUnit(d);
        ViewHomeVehicleInfoItemBinding viewHomeVehicleInfoItemBinding = getViewBinding().appKilometers;
        viewHomeVehicleInfoItemBinding.value.setText(this.distanceFormatter.format(dDistanceFromMetricToCurrentUnit));
        viewHomeVehicleInfoItemBinding.labelUnit.setText(DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol());
        ViewHomeVehicleInfoItemBinding viewHomeVehicleInfoItemBinding2 = getViewBinding().avgConsumption;
        viewHomeVehicleInfoItemBinding2.value.setText(this.avgConsumptionFormatter.format(dFuelConsumptionFromMetricToCurrentUnit));
        viewHomeVehicleInfoItemBinding2.labelUnit.setText(DataManager.INSTANCE.getVehicleDataManager().getFuelConsumptionUnit().getSymbol());
    }

    private final void updateLiveData(Vehicle vehicle) {
        TextView textView = getViewBinding().vehicleName;
        String name = vehicle.getName();
        if (name == null) {
            name = "";
        }
        textView.setText(name);
        ViewHomeVehicleInfoItemBinding viewHomeVehicleInfoItemBinding = getViewBinding().vehicleKilometers;
        TextView textView2 = viewHomeVehicleInfoItemBinding.value;
        BaseVehicleDataManager vehicleDataManager = DataManager.INSTANCE.getVehicleDataManager();
        Double totalMileage = vehicle.getTotalMileage();
        textView2.setText(String.valueOf(MathKt.roundToInt(vehicleDataManager.distanceFromMetricToCurrentUnit(totalMileage != null ? totalMileage.doubleValue() : 0.0d))));
        viewHomeVehicleInfoItemBinding.labelUnit.setText(DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol());
        List<Activity> list = this.activityList;
        if (list != null) {
            updateLiveData(list);
        }
    }
}
