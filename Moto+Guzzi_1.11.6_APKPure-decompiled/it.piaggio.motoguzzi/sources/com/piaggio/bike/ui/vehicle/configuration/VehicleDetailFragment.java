package com.piaggio.bike.ui.vehicle.configuration;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.appdoit.utils.date.XRDatePicker;
import com.appdoit.utils.image.XRImageUtils;
import com.appdoit.utils.imagepicker.ImagePicker;
import com.appdoit.utils.imagepicker.OnImagePickedListener;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.appdoit.utils.view.UtilsKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.textfield.TextInputEditText;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.BaseVehicleDataManager;
import com.piaggio.bike.data.vehicle.DistanceUnit;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.FragmentVehicleDetailBinding;
import com.piaggio.bike.databinding.ViewUserProfileTextFieldBinding;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.File;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.apache.olingo.odata2.core.batch.v2.BatchLineReader;

/* JADX INFO: compiled from: VehicleDetailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003789B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010 \u001a\u00020\u0017H\u0016J\b\u0010!\u001a\u00020\u0017H\u0002J\b\u0010\"\u001a\u00020\u0017H\u0002J\b\u0010#\u001a\u00020\u0017H\u0016J\b\u0010$\u001a\u00020\u0017H\u0002J\b\u0010%\u001a\u00020\u0017H\u0002J\b\u0010&\u001a\u00020\u0017H\u0002J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010*J\"\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J-\u00101\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-2\u000e\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u0015032\u0006\u00104\u001a\u000205H\u0016¢\u0006\u0002\u00106R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleDetailFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentVehicleDetailBinding;", "<init>", "()V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/ui/vehicle/configuration/VehicleDetailFragment$Listener;", "mLastServiceFormatter", "Ljava/text/SimpleDateFormat;", "mLastService", "", "Ljava/lang/Long;", "mImagePicker", "Lcom/appdoit/utils/imagepicker/ImagePicker;", "mVehiclePhotoUri", "Landroid/net/Uri;", "mVehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "mVehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "mVehicleModelName", "", "onAttach", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "onResume", "setupLayout", "showLastServiceDatePicker", "onDetach", "actionSaveVehicle", "actionDeleteVehicle", "actionUpdateVehiclePhoto", "onPhotoPicked", "Landroid/graphics/Bitmap;", "imageUri", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "Listener", "Companion", "PickerListener", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleDetailFragment extends BaseViewBindingFragment<FragmentVehicleDetailBinding> {
    private static final String ARG_VEHICLE = "vehicle";
    private static final String ARG_VEHICLE_MODEL = "vehicleModel";
    private static final String ARG_VEHICLE_MODEL_NAME = "vehicleModelName";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Listener listener;
    private ImagePicker mImagePicker;
    private Long mLastService;
    private final SimpleDateFormat mLastServiceFormatter;
    private Vehicle mVehicle;
    private VehicleModel mVehicleModel;
    private String mVehicleModelName;
    private Uri mVehiclePhotoUri;

    /* JADX INFO: compiled from: VehicleDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleDetailFragment$Listener;", "", "onSaveVehicle", "", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "vehiclePhotoUri", "Landroid/net/Uri;", "onDeleteVehicle", "onGoToVehicleService", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onDeleteVehicle(Vehicle vehicle);

        void onGoToVehicleService(Vehicle vehicle);

        void onSaveVehicle(Vehicle vehicle, Uri vehiclePhotoUri);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$onPhotoPicked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VehicleDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment", f = "VehicleDetailFragment.kt", i = {0}, l = {429}, m = "onPhotoPicked", n = {"imageUri"}, nl = {438}, s = {"L$0"}, v = 2)
    static final class C05341 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05341(Continuation<? super C05341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VehicleDetailFragment.this.onPhotoPicked(null, this);
        }
    }

    @JvmStatic
    public static final VehicleDetailFragment newInstance(Vehicle vehicle) {
        return INSTANCE.newInstance(vehicle);
    }

    @JvmStatic
    public static final VehicleDetailFragment newInstance(String str) {
        return INSTANCE.newInstance(str);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: VehicleDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentVehicleDetailBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentVehicleDetailBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentVehicleDetailBinding;", 0);
        }

        public final FragmentVehicleDetailBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentVehicleDetailBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentVehicleDetailBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public static final /* synthetic */ FragmentVehicleDetailBinding access$getViewBinding(VehicleDetailFragment vehicleDetailFragment) {
        return vehicleDetailFragment.getViewBinding();
    }

    public VehicleDetailFragment() {
        super(AnonymousClass1.INSTANCE);
        this.mLastServiceFormatter = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
    }

    /* JADX INFO: compiled from: VehicleDetailFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleDetailFragment$Companion;", "", "<init>", "()V", "ARG_VEHICLE", "", "ARG_VEHICLE_MODEL", "ARG_VEHICLE_MODEL_NAME", "newInstance", "Lcom/piaggio/bike/ui/vehicle/configuration/VehicleDetailFragment;", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "vehicleName", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final VehicleDetailFragment newInstance(Vehicle vehicle) {
            Intrinsics.checkNotNullParameter(vehicle, "vehicle");
            VehicleDetailFragment vehicleDetailFragment = new VehicleDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("vehicle", vehicle);
            vehicleDetailFragment.setArguments(bundle);
            return vehicleDetailFragment;
        }

        @JvmStatic
        public final VehicleDetailFragment newInstance(String vehicleName) {
            Intrinsics.checkNotNullParameter(vehicleName, "vehicleName");
            VehicleDetailFragment vehicleDetailFragment = new VehicleDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putString("vehicleModelName", vehicleName);
            vehicleDetailFragment.setArguments(bundle);
            return vehicleDetailFragment;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof Listener) {
            this.listener = (Listener) context;
            return;
        }
        throw new RuntimeException(context + " must implement " + Listener.class.getName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("vehicle");
            this.mVehicle = serializable instanceof Vehicle ? (Vehicle) serializable : null;
            this.mVehicleModel = (VehicleModel) arguments.getParcelable(ARG_VEHICLE_MODEL);
            this.mVehicleModelName = arguments.getString("vehicleModelName");
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupLayout();
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.mVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        setupLayout();
    }

    /* JADX WARN: Code duplicated, block: B:73:0x02cf  */
    private final void setupLayout() {
        String engineSizeUnit;
        int iIntValue;
        String strValueOf;
        Long lastServiceDate;
        boolean z;
        String vin;
        String modelYear;
        String engine;
        String name;
        Vehicle vehicle = this.mVehicle;
        if ((vehicle != null ? vehicle.getModelId() : null) == null) {
            getViewBinding().vehicleDetailServiceBoxLayout.setVisibility(8);
        }
        VehicleModel vehicleModel = DataManager.INSTANCE.getVehicleModel(this.mVehicle);
        if (vehicleModel == null || !vehicleModel.getTotalMileageFromOdometer()) {
            getViewBinding().vehicleDetailKmToNextService.setVisibility(8);
            getViewBinding().vehicleDetailKmToNextServiceLabel.setVisibility(8);
            getViewBinding().vehicleDetailBoxSeparator.setVisibility(8);
        }
        Vehicle vehicle2 = this.mVehicle;
        if (vehicle2 != null) {
            Long lastServiceDate2 = vehicle2.getLastServiceDate();
            if (lastServiceDate2 != null) {
                this.mLastService = Long.valueOf(lastServiceDate2.longValue());
            }
            String model = vehicle2.getModel();
            if (model != null) {
                getViewBinding().vehicleDetailVehicleModelName.setText(model);
            }
        }
        VehicleModel vehicleModel2 = this.mVehicleModel;
        if (vehicleModel2 != null) {
            getViewBinding().vehicleDetailVehicleModelName.setText(vehicleModel2.getModelName());
            getViewBinding().vehicleDetailFieldModel.textFieldValue.setText(vehicleModel2.getModelName(), TextView.BufferType.EDITABLE);
            TextInputEditText textFieldValue = getViewBinding().vehicleDetailFieldModel.textFieldValue;
            Intrinsics.checkNotNullExpressionValue(textFieldValue, "textFieldValue");
            UtilsKt.lockEdit(textFieldValue);
            getViewBinding().vehicleDetailFieldEngine.textFieldValue.setText(vehicleModel2.getEngineSize(), TextView.BufferType.EDITABLE);
            TextInputEditText textFieldValue2 = getViewBinding().vehicleDetailFieldEngine.textFieldValue;
            Intrinsics.checkNotNullExpressionValue(textFieldValue2, "textFieldValue");
            UtilsKt.lockEdit(textFieldValue2);
            getViewBinding().vehicleDetailServiceBoxLayout.setVisibility(8);
        }
        String str = this.mVehicleModelName;
        if (str != null) {
            String str2 = str;
            getViewBinding().vehicleDetailVehicleModelName.setText(str2);
            getViewBinding().vehicleDetailFieldModel.textFieldValue.setText(str2, TextView.BufferType.EDITABLE);
            TextInputEditText textFieldValue3 = getViewBinding().vehicleDetailFieldModel.textFieldValue;
            Intrinsics.checkNotNullExpressionValue(textFieldValue3, "textFieldValue");
            UtilsKt.lockEdit(textFieldValue3);
            getViewBinding().vehicleDetailServiceBoxLayout.setVisibility(8);
        }
        final ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding = getViewBinding().vehicleDetailFieldName;
        viewUserProfileTextFieldBinding.textFieldLabel.setText(getString(R.string.vehicle_detail_name_label));
        viewUserProfileTextFieldBinding.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_form_model, 0, 0, 0);
        viewUserProfileTextFieldBinding.textFieldValue.setInputType(8192);
        viewUserProfileTextFieldBinding.textFieldValue.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(50)});
        TextInputEditText textFieldValue4 = viewUserProfileTextFieldBinding.textFieldValue;
        Intrinsics.checkNotNullExpressionValue(textFieldValue4, "textFieldValue");
        textFieldValue4.addTextChangedListener(new TextWatcher() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$setupLayout$lambda$3$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                if (String.valueOf(s).length() > 50) {
                    TextInputEditText textInputEditText = viewUserProfileTextFieldBinding.textFieldValue;
                    String strSubstring = String.valueOf(s).substring(0, 50);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    textInputEditText.setText(strSubstring, TextView.BufferType.EDITABLE);
                }
            }
        });
        Vehicle vehicle3 = this.mVehicle;
        if (vehicle3 != null && (name = vehicle3.getName()) != null) {
            viewUserProfileTextFieldBinding.textFieldValue.setText(name, TextView.BufferType.EDITABLE);
        }
        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding2 = getViewBinding().vehicleDetailFieldModel;
        viewUserProfileTextFieldBinding2.textFieldLabel.setText(getString(R.string.vehicle_detail_model_label));
        viewUserProfileTextFieldBinding2.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_form_model, 0, 0, 0);
        viewUserProfileTextFieldBinding2.textFieldValue.setInputType(8192);
        Vehicle vehicle4 = this.mVehicle;
        if (vehicle4 != null) {
            viewUserProfileTextFieldBinding2.textFieldValue.setEnabled(!vehicle4.getIsBTPaired());
            viewUserProfileTextFieldBinding2.textFieldValue.setText(vehicle4.getModel(), TextView.BufferType.EDITABLE);
        }
        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding3 = getViewBinding().vehicleDetailFieldEngine;
        Vehicle vehicle5 = this.mVehicle;
        if (vehicle5 == null || !vehicle5.getIsBTPaired()) {
            engineSizeUnit = "cc/kW";
        } else {
            VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (associatedVehicleModel == null || (engineSizeUnit = associatedVehicleModel.getEngineSizeUnit()) == null) {
                engineSizeUnit = "";
            }
        }
        viewUserProfileTextFieldBinding3.textFieldLabel.setText(getString(R.string.vehicle_detail_engine_label) + " (" + engineSizeUnit + Constants.CLOSER);
        viewUserProfileTextFieldBinding3.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_form_engine, 0, 0, 0);
        viewUserProfileTextFieldBinding3.textFieldValue.setInputType(2);
        Vehicle vehicle6 = this.mVehicle;
        if (vehicle6 != null && (engine = vehicle6.getEngine()) != null) {
            viewUserProfileTextFieldBinding3.textFieldValue.setText(engine, TextView.BufferType.EDITABLE);
        }
        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding4 = getViewBinding().vehicleDetailFieldYear;
        viewUserProfileTextFieldBinding4.textFieldLabel.setText(getString(R.string.vehicle_detail_year_label));
        viewUserProfileTextFieldBinding4.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_form_calendar, 0, 0, 0);
        viewUserProfileTextFieldBinding4.textFieldValue.setInputType(2);
        Vehicle vehicle7 = this.mVehicle;
        if (vehicle7 != null && (modelYear = vehicle7.getModelYear()) != null) {
            viewUserProfileTextFieldBinding4.textFieldValue.setText(modelYear, TextView.BufferType.EDITABLE);
        }
        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding5 = getViewBinding().vehicleDetailFieldVin;
        viewUserProfileTextFieldBinding5.textFieldLabel.setText(getString(R.string.vehicle_detail_vin_label));
        viewUserProfileTextFieldBinding5.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_form_frame, 0, 0, 0);
        viewUserProfileTextFieldBinding5.textFieldValue.setInputType(4096);
        Vehicle vehicle8 = this.mVehicle;
        if (vehicle8 != null && (vin = vehicle8.getVin()) != null) {
            viewUserProfileTextFieldBinding5.textFieldValue.setText(vin, TextView.BufferType.EDITABLE);
        }
        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding6 = getViewBinding().vehicleDetailFieldTotalMileage;
        viewUserProfileTextFieldBinding6.textFieldLabel.setText(getString(R.string.vehicle_detail_total_mileage_label));
        viewUserProfileTextFieldBinding6.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_form_mileage, 0, 0, 0);
        viewUserProfileTextFieldBinding6.textFieldValue.setInputType(2);
        Vehicle vehicle9 = this.mVehicle;
        if (vehicle9 != null) {
            TextInputEditText textInputEditText = viewUserProfileTextFieldBinding6.textFieldValue;
            if (vehicle9.getIsBTPaired()) {
                VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
                if (associatedVehicleModel2 != null ? associatedVehicleModel2.getTotalMileageFromOdometer() : false) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = true;
            }
            textInputEditText.setEnabled(z);
            Double totalMileage = vehicle9.getTotalMileage();
            if (totalMileage != null) {
                viewUserProfileTextFieldBinding6.textFieldValue.setText(String.valueOf(MathKt.roundToInt(DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(totalMileage.doubleValue()))), TextView.BufferType.EDITABLE);
            }
        }
        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding7 = getViewBinding().vehicleDetailFieldLastServiceCheckDate;
        viewUserProfileTextFieldBinding7.textFieldLabel.setText(getString(R.string.vehicle_detail_last_service_label));
        viewUserProfileTextFieldBinding7.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_last_service, 0, 0, 0);
        Vehicle vehicle10 = this.mVehicle;
        if (vehicle10 != null && (lastServiceDate = vehicle10.getLastServiceDate()) != null) {
            long jLongValue = lastServiceDate.longValue();
            SimpleDateFormat simpleDateFormat = this.mLastServiceFormatter;
            Date date = new Date();
            date.setTime(jLongValue);
            String str3 = simpleDateFormat.format(date);
            if (str3 != null) {
                viewUserProfileTextFieldBinding7.textFieldValue.setText(str3, TextView.BufferType.EDITABLE);
            }
        }
        TextInputEditText textFieldValue5 = viewUserProfileTextFieldBinding7.textFieldValue;
        Intrinsics.checkNotNullExpressionValue(textFieldValue5, "textFieldValue");
        UtilsKt.lockEdit(textFieldValue5);
        viewUserProfileTextFieldBinding7.textFieldValue.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showLastServiceDatePicker();
            }
        });
        getViewBinding().vehicleDetailSaveButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.actionSaveVehicle();
            }
        });
        getViewBinding().vehicleDetailDeleteButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.actionDeleteVehicle();
            }
        });
        getViewBinding().vehicleDetailPhoto.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.actionUpdateVehiclePhoto();
            }
        });
        getViewBinding().vehicleDetailPhotoUpdateButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.actionUpdateVehiclePhoto();
            }
        });
        File vehiclePhotoFile = DataManager.INSTANCE.getVehiclePhotoFile(this.mVehicle);
        if (vehiclePhotoFile != null) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(vehiclePhotoFile.getAbsolutePath());
            int iMin = Math.min(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight());
            getViewBinding().vehicleDetailPhoto.setImageBitmap(ThumbnailUtils.extractThumbnail(bitmapDecodeFile, iMin, iMin));
            getViewBinding().vehicleDetailPhotoPlaceholder.setVisibility(8);
        } else {
            XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Vehicle vehicle11 = this.mVehicle;
            Integer numValueOf = Integer.valueOf(xRResourcesUtils.getDrawableResourceIdFromName(contextRequireContext, "ph_" + (vehicle11 != null ? vehicle11.getModelId() : null)));
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = R.drawable.ph_vehicle;
            }
            getViewBinding().vehicleDetailPhoto.setImageResource(iIntValue);
            getViewBinding().vehicleDetailPhoto.setAlpha(0.65f);
            getViewBinding().vehicleDetailPhotoPlaceholder.setVisibility(0);
        }
        getViewBinding().vehicleDetailGoToService.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VehicleDetailFragment.setupLayout$lambda$16(this.f$0, view);
            }
        });
        Vehicle vehicle12 = this.mVehicle;
        if (vehicle12 != null) {
            String serial = vehicle12.getSerial();
            Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
            if (Intrinsics.areEqual(serial, associatedVehicle != null ? associatedVehicle.getSerial() : null)) {
                BaseVehicleDataManager vehicleDataManager = DataManager.INSTANCE.getVehicleDataManager();
                VehicleModel associatedVehicleModel3 = DataManager.INSTANCE.getAssociatedVehicleModel();
                Intrinsics.checkNotNull(associatedVehicleModel3);
                Double kilometersToNextService = vehicleDataManager.getKilometersToNextService(vehicle12, associatedVehicleModel3);
                Integer numValueOf2 = kilometersToNextService != null ? Integer.valueOf((int) DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(kilometersToNextService.doubleValue())) : null;
                TextView textView = getViewBinding().vehicleDetailKmToNextService;
                if (numValueOf2 == null || (strValueOf = String.valueOf(numValueOf2.intValue())) == null) {
                    strValueOf = BatchLineReader.DOUBLE_DASH;
                }
                textView.setText(strValueOf + " " + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLayout$lambda$16(VehicleDetailFragment vehicleDetailFragment, View view) {
        Listener listener = vehicleDetailFragment.listener;
        if (listener != null) {
            listener.onGoToVehicleService(vehicleDetailFragment.mVehicle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLastServiceDatePicker() {
        XRDatePicker xRDatePicker = XRDatePicker.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        XRDatePicker.openDatePicker$default(xRDatePicker, contextRequireContext, new Function1() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleDetailFragment.showLastServiceDatePicker$lambda$0(this.f$0, (Calendar) obj);
            }
        }, null, Long.valueOf(System.currentTimeMillis() - ((long) 1000)), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLastServiceDatePicker$lambda$0(VehicleDetailFragment vehicleDetailFragment, Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        vehicleDetailFragment.mLastService = Long.valueOf(calendar.getTime().getTime());
        vehicleDetailFragment.getViewBinding().vehicleDetailFieldLastServiceCheckDate.textFieldValue.setText(vehicleDetailFragment.mLastServiceFormatter.format(calendar.getTime()), TextView.BufferType.EDITABLE);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void actionSaveVehicle() {
        Double doubleOrNull;
        VehicleModel associatedVehicleModel;
        String id;
        Vehicle vehicle = this.mVehicle;
        if (vehicle == null) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            if (currentUser == null || (id = currentUser.getId()) == null) {
                id = "";
            }
            vehicle = new Vehicle(strValueOf, id);
        }
        vehicle.setName(String.valueOf(getViewBinding().vehicleDetailFieldName.textFieldValue.getText()));
        if (!vehicle.getIsBTPaired()) {
            vehicle.setModel(String.valueOf(getViewBinding().vehicleDetailFieldModel.textFieldValue.getText()));
        }
        vehicle.setEngine(String.valueOf(getViewBinding().vehicleDetailFieldEngine.textFieldValue.getText()));
        vehicle.setModelYear(String.valueOf(getViewBinding().vehicleDetailFieldYear.textFieldValue.getText()));
        vehicle.setVin(String.valueOf(getViewBinding().vehicleDetailFieldVin.textFieldValue.getText()));
        if ((!vehicle.getIsBTPaired() || (associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel()) == null || !associatedVehicleModel.getTotalMileageFromOdometer()) && (doubleOrNull = StringsKt.toDoubleOrNull(String.valueOf(getViewBinding().vehicleDetailFieldTotalMileage.textFieldValue.getText()))) != null) {
            double dDoubleValue = doubleOrNull.doubleValue();
            vehicle.setTotalMileage(DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit() == DistanceUnit.METRIC ? Double.valueOf(dDoubleValue) : Double.valueOf(DistanceUnit.INSTANCE.fromImperialToMetric(dDoubleValue)));
        }
        Long l = this.mLastService;
        if (l != null) {
            vehicle.setLastServiceDate(Long.valueOf(l.longValue()));
        }
        this.mVehicle = vehicle;
        Listener listener = this.listener;
        if (listener != null) {
            listener.onSaveVehicle(vehicle, this.mVehiclePhotoUri);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void actionDeleteVehicle() {
        Listener listener;
        Vehicle vehicle = this.mVehicle;
        if (vehicle == null || (listener = this.listener) == null) {
            return;
        }
        listener.onDeleteVehicle(vehicle);
    }

    /* JADX INFO: compiled from: VehicleDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleDetailFragment$PickerListener;", "Lcom/appdoit/utils/imagepicker/OnImagePickedListener;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/configuration/VehicleDetailFragment;)V", "onImagePicked", "", "imageUri", "Landroid/net/Uri;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class PickerListener implements OnImagePickedListener {
        public PickerListener() {
        }

        @Override // com.appdoit.utils.imagepicker.OnImagePickedListener
        public void onImagePicked(Uri imageUri) {
            Intrinsics.checkNotNullParameter(imageUri, "imageUri");
            VehicleDetailFragment.this.mVehiclePhotoUri = imageUri;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain(), null, new VehicleDetailFragment$PickerListener$onImagePicked$1(VehicleDetailFragment.this, imageUri, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void actionUpdateVehiclePhoto() {
        ImagePicker imagePicker = new ImagePicker(this, new PickerListener());
        imagePicker.choosePicture(true);
        this.mImagePicker = imagePicker;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$onPhotoPicked$2, reason: invalid class name */
    /* JADX INFO: compiled from: VehicleDetailFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$onPhotoPicked$2", f = "VehicleDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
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
            return VehicleDetailFragment.this.new AnonymousClass2(this.$imageUri, continuation);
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
            XRImageUtils xRImageUtils = XRImageUtils.INSTANCE;
            Context contextRequireContext = VehicleDetailFragment.this.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Bitmap bitmapCreateBitmapFromUri = xRImageUtils.createBitmapFromUri(contextRequireContext, this.$imageUri, Boxing.boxInt(VehicleDetailFragment.access$getViewBinding(VehicleDetailFragment.this).vehicleDetailPhoto.getWidth()), Boxing.boxInt(VehicleDetailFragment.access$getViewBinding(VehicleDetailFragment.this).vehicleDetailPhoto.getHeight()));
            int iCoerceAtMost = RangesKt.coerceAtMost(bitmapCreateBitmapFromUri.getWidth(), bitmapCreateBitmapFromUri.getHeight());
            return ThumbnailUtils.extractThumbnail(bitmapCreateBitmapFromUri, iCoerceAtMost, iCoerceAtMost);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object onPhotoPicked(Uri uri, Continuation<? super Bitmap> continuation) {
        C05341 c05341;
        if (continuation instanceof C05341) {
            c05341 = (C05341) continuation;
            if ((c05341.label & Integer.MIN_VALUE) != 0) {
                c05341.label -= Integer.MIN_VALUE;
            } else {
                c05341 = new C05341(continuation);
            }
        } else {
            c05341 = new C05341(continuation);
        }
        Object objWithContext = c05341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05341.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineContext coroutineContextPlus = CoroutineScopeKt.MainScope().getCoroutineContext().plus(Dispatchers.getDefault());
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(uri, null);
            c05341.L$0 = SpillingKt.nullOutSpilledVariable(uri);
            c05341.label = 1;
            objWithContext = BuildersKt.withContext(coroutineContextPlus, anonymousClass2, c05341);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        ImagePicker imagePicker = this.mImagePicker;
        if (imagePicker != null) {
            imagePicker.handleActivityResult(resultCode, requestCode, data);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        ImagePicker imagePicker = this.mImagePicker;
        if (imagePicker != null) {
            imagePicker.handlePermission(requestCode, grantResults);
        }
    }
}
