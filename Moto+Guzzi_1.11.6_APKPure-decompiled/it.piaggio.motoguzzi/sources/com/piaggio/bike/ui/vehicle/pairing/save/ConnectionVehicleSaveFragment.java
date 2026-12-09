package com.piaggio.bike.ui.vehicle.pairing.save;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.appdoit.utils.date.XRDatePicker;
import com.appdoit.utils.imagepicker.ImagePicker;
import com.appdoit.utils.imagepicker.OnImagePickedListener;
import com.appdoit.utils.view.UtilsKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.vehicle.IVehicleModel;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.FragmentVehiclePairingSaveBinding;
import com.piaggio.bike.ui.commons.WebViewActivity;
import com.piaggio.bike.ui.sos.tutorial.SosTutorialActivity;
import dagger.hilt.android.AndroidEntryPoint;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ConnectionVehicleSaveFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000245B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\"\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J-\u0010&\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u000e\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0(2\u0006\u0010)\u001a\u00020*H\u0016¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020\u0019H\u0002J\b\u0010-\u001a\u00020\u0019H\u0002J\u0015\u0010.\u001a\u00020\u00192\u0006\u0010/\u001a\u000200H\u0000¢\u0006\u0002\b1J\r\u00102\u001a\u00020\u0019H\u0000¢\u0006\u0002\b3R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u00066"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/save/ConnectionVehicleSaveFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentVehiclePairingSaveBinding;", "<init>", "()V", "presenter", "Lcom/piaggio/bike/ui/vehicle/pairing/save/ConnectionVehicleSavePresenter;", "mVehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "mSerial", "", "mImagePicker", "Lcom/appdoit/utils/imagepicker/ImagePicker;", "mLastServiceDate", "", "Ljava/lang/Long;", "mLastServiceDateFormatter", "Ljava/text/SimpleDateFormat;", "appPermissionManager", "Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "getAppPermissionManager", "()Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "setAppPermissionManager", "(Lcom/piaggio/bike/data/permissions/AppPermissionManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "addPhoto", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onSaveClick", "showLastServiceCheckDatePicker", "setupViews", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "setupViews$app_motoguzziRelease", "onVehicleSaved", "onVehicleSaved$app_motoguzziRelease", "Companion", "PickerListener", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class ConnectionVehicleSaveFragment extends Hilt_ConnectionVehicleSaveFragment<FragmentVehiclePairingSaveBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_MODEL = "MODEL";
    private static final String KEY_SERIAL = "SERIAL";

    @Inject
    public AppPermissionManager appPermissionManager;
    private ImagePicker mImagePicker;
    private Long mLastServiceDate;
    private final SimpleDateFormat mLastServiceDateFormatter;
    private String mSerial;
    private VehicleModel mVehicleModel;
    private ConnectionVehicleSavePresenter presenter;

    @JvmStatic
    public static final ConnectionVehicleSaveFragment newInstance(VehicleModel vehicleModel, String str) {
        return INSTANCE.newInstance(vehicleModel, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentVehiclePairingSaveBinding access$getViewBinding(ConnectionVehicleSaveFragment connectionVehicleSaveFragment) {
        return (FragmentVehiclePairingSaveBinding) connectionVehicleSaveFragment.getViewBinding();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionVehicleSaveFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentVehiclePairingSaveBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentVehiclePairingSaveBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentVehiclePairingSaveBinding;", 0);
        }

        public final FragmentVehiclePairingSaveBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentVehiclePairingSaveBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentVehiclePairingSaveBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public ConnectionVehicleSaveFragment() {
        super(AnonymousClass1.INSTANCE);
        this.mLastServiceDateFormatter = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
    }

    /* JADX INFO: compiled from: ConnectionVehicleSaveFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/save/ConnectionVehicleSaveFragment$Companion;", "", "<init>", "()V", "KEY_MODEL", "", "KEY_SERIAL", "newInstance", "Lcom/piaggio/bike/ui/vehicle/pairing/save/ConnectionVehicleSaveFragment;", DeviceRequestsHelper.DEVICE_INFO_MODEL, "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "pmp2Serial", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ConnectionVehicleSaveFragment newInstance(VehicleModel model, String pmp2Serial) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(pmp2Serial, "pmp2Serial");
            ConnectionVehicleSaveFragment connectionVehicleSaveFragment = new ConnectionVehicleSaveFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(ConnectionVehicleSaveFragment.KEY_MODEL, model);
            bundle.putString(ConnectionVehicleSaveFragment.KEY_SERIAL, pmp2Serial);
            connectionVehicleSaveFragment.setArguments(bundle);
            return connectionVehicleSaveFragment;
        }
    }

    public final AppPermissionManager getAppPermissionManager() {
        AppPermissionManager appPermissionManager = this.appPermissionManager;
        if (appPermissionManager != null) {
            return appPermissionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appPermissionManager");
        return null;
    }

    public final void setAppPermissionManager(AppPermissionManager appPermissionManager) {
        Intrinsics.checkNotNullParameter(appPermissionManager, "<set-?>");
        this.appPermissionManager = appPermissionManager;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Parcelable parcelable = arguments.getParcelable(KEY_MODEL);
            VehicleModel vehicleModel = parcelable instanceof VehicleModel ? (VehicleModel) parcelable : null;
            if (vehicleModel == null) {
                throw new IllegalArgumentException("model cannot be null");
            }
            this.mVehicleModel = vehicleModel;
            String string = arguments.getString(KEY_SERIAL);
            if (string != null) {
                this.mSerial = string;
                return;
            }
            throw new IllegalArgumentException("serial cannot be null");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        VehicleModel vehicleModel = this.mVehicleModel;
        VehicleModel vehicleModel2 = null;
        if (vehicleModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVehicleModel");
            vehicleModel = null;
        }
        String str = this.mSerial;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSerial");
            str = null;
        }
        ConnectionVehicleSavePresenter connectionVehicleSavePresenter = new ConnectionVehicleSavePresenter(this, vehicleModel, str);
        this.presenter = connectionVehicleSavePresenter;
        connectionVehicleSavePresenter.start();
        final TextInputEditText textInputEditText = ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveVehicleNameField;
        VehicleModel vehicleModel3 = this.mVehicleModel;
        if (vehicleModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVehicleModel");
            vehicleModel3 = null;
        }
        textInputEditText.setText(vehicleModel3.getModelName(), TextView.BufferType.EDITABLE);
        Intrinsics.checkNotNull(textInputEditText);
        textInputEditText.addTextChangedListener(new TextWatcher() { // from class: com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment$onViewCreated$lambda$0$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                if (String.valueOf(s).length() > 50) {
                    TextInputEditText textInputEditText2 = textInputEditText;
                    String strSubstring = String.valueOf(s).substring(0, 50);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    textInputEditText2.setText(strSubstring, TextView.BufferType.EDITABLE);
                }
            }
        });
        TextInputLayout textInputLayout = ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveEngineSizeFieldLayout;
        VehicleModel vehicleModel4 = this.mVehicleModel;
        if (vehicleModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVehicleModel");
            vehicleModel4 = null;
        }
        textInputLayout.setSuffixText(vehicleModel4.getEngineSizeUnit());
        TextInputEditText textInputEditText2 = ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveEngineSizeField;
        VehicleModel vehicleModel5 = this.mVehicleModel;
        if (vehicleModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVehicleModel");
            vehicleModel5 = null;
        }
        textInputEditText2.setText(vehicleModel5.getEngineSize(), TextView.BufferType.EDITABLE);
        TextInputEditText vehiclePairingSaveLastServiceCheckField = ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveLastServiceCheckField;
        Intrinsics.checkNotNullExpressionValue(vehiclePairingSaveLastServiceCheckField, "vehiclePairingSaveLastServiceCheckField");
        UtilsKt.lockEdit(vehiclePairingSaveLastServiceCheckField);
        ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveLastServiceCheckField.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.showLastServiceCheckDatePicker();
            }
        });
        ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveButtonSave.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.onSaveClick();
            }
        });
        ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveVehicleImage.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.addPhoto();
            }
        });
        VehicleModel vehicleModel6 = this.mVehicleModel;
        if (vehicleModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVehicleModel");
        } else {
            vehicleModel2 = vehicleModel6;
        }
        if (vehicleModel2.getHasNavigator() && !DataManager.INSTANCE.isChineseUser()) {
            ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveNavigatorTermsSwitch.formSwitchLabel.setText(getString(R.string.vehicle_pairing_save_navigator_terms));
            ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveNavigatorTermsSwitch.formSwitchSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment$$ExternalSyntheticLambda4
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    ConnectionVehicleSaveFragment.onViewCreated$lambda$4(this.f$0, compoundButton, z);
                }
            });
            ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveNavigatorTermsSwitch.formSwitchLabel.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ConnectionVehicleSaveFragment.onViewCreated$lambda$5(this.f$0, view2);
                }
            });
            ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveButtonSave.setEnabled(false);
            return;
        }
        ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveNavigatorTermsSwitch.getRoot().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onViewCreated$lambda$4(ConnectionVehicleSaveFragment connectionVehicleSaveFragment, CompoundButton buttonView, boolean z) {
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        ((FragmentVehiclePairingSaveBinding) connectionVehicleSaveFragment.getViewBinding()).vehiclePairingSaveButtonSave.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$5(ConnectionVehicleSaveFragment connectionVehicleSaveFragment, View view) {
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = connectionVehicleSaveFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String string = connectionVehicleSaveFragment.getString(R.string.url_navigator_terms);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        companion.start(contextRequireContext, string);
    }

    /* JADX INFO: compiled from: ConnectionVehicleSaveFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/save/ConnectionVehicleSaveFragment$PickerListener;", "Lcom/appdoit/utils/imagepicker/OnImagePickedListener;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/pairing/save/ConnectionVehicleSaveFragment;)V", "onImagePicked", "", "imageUri", "Landroid/net/Uri;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class PickerListener implements OnImagePickedListener {
        public PickerListener() {
        }

        @Override // com.appdoit.utils.imagepicker.OnImagePickedListener
        public void onImagePicked(Uri imageUri) {
            Intrinsics.checkNotNullParameter(imageUri, "imageUri");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain(), null, new ConnectionVehicleSaveFragment$PickerListener$onImagePicked$1(ConnectionVehicleSaveFragment.this, imageUri, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPhoto() {
        ImagePicker imagePicker = new ImagePicker(this, new PickerListener());
        imagePicker.choosePicture(true);
        this.mImagePicker = imagePicker;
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
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        ImagePicker imagePicker = this.mImagePicker;
        if (imagePicker != null) {
            imagePicker.handlePermission(requestCode, grantResults);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onSaveClick() {
        String strValueOf = String.valueOf(((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveVehicleNameField.getText());
        String strValueOf2 = String.valueOf(((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveEngineSizeField.getText());
        String strValueOf3 = String.valueOf(((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveVinField.getText());
        ConnectionVehicleSavePresenter connectionVehicleSavePresenter = this.presenter;
        if (connectionVehicleSavePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            connectionVehicleSavePresenter = null;
        }
        connectionVehicleSavePresenter.saveVehicle(strValueOf, strValueOf2, "", strValueOf3, this.mLastServiceDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLastServiceCheckDatePicker() {
        XRDatePicker xRDatePicker = XRDatePicker.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        XRDatePicker.openDatePicker$default(xRDatePicker, contextRequireContext, new Function1() { // from class: com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectionVehicleSaveFragment.showLastServiceCheckDatePicker$lambda$0(this.f$0, (Calendar) obj);
            }
        }, null, Long.valueOf(System.currentTimeMillis() - ((long) 1000)), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showLastServiceCheckDatePicker$lambda$0(ConnectionVehicleSaveFragment connectionVehicleSaveFragment, Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        connectionVehicleSaveFragment.mLastServiceDate = Long.valueOf(calendar.getTime().getTime());
        ((FragmentVehiclePairingSaveBinding) connectionVehicleSaveFragment.getViewBinding()).vehiclePairingSaveLastServiceCheckField.setText(connectionVehicleSaveFragment.mLastServiceDateFormatter.format(connectionVehicleSaveFragment.mLastServiceDate), TextView.BufferType.EDITABLE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setupViews$app_motoguzziRelease(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        ((FragmentVehiclePairingSaveBinding) getViewBinding()).vehiclePairingSaveModelValue.setText(vehicle.getModel());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
    public final void onVehicleSaved$app_motoguzziRelease() {
        if (PersistentPreferences.INSTANCE.getSosTutorialScreenShown()) {
            getAppPermissionManager().setNeedRequestPermissionAfterBikeRegister(true);
        } else {
            VehicleModel vehicleModel = this.mVehicleModel;
            if (vehicleModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVehicleModel");
                vehicleModel = null;
            }
            if (Intrinsics.areEqual((Object) vehicleModel.getFallDetection(), (Object) true)) {
                PersistentPreferences.INSTANCE.setSosTutorialScreenShown(true);
                SosTutorialActivity.Companion companion = SosTutorialActivity.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                companion.start(contextRequireContext);
            } else {
                getAppPermissionManager().setNeedRequestPermissionAfterBikeRegister(true);
            }
        }
        PersistentPreferences.INSTANCE.setLockUnlockWidgetDismiss(false);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        VehicleModel vehicleModel2 = this.mVehicleModel;
        if (vehicleModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVehicleModel");
            vehicleModel2 = null;
        }
        if (vehicleModel2.getDashboardModel() != IVehicleModel.DashboardModel.PMP3) {
            VehicleModel vehicleModel3 = this.mVehicleModel;
            if (vehicleModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVehicleModel");
                vehicleModel3 = null;
            }
            if (vehicleModel3.getDashboardModel() != IVehicleModel.DashboardModel.PMP4) {
                return;
            }
        }
        DataManager.INSTANCE.startConnectionService(null);
    }
}
