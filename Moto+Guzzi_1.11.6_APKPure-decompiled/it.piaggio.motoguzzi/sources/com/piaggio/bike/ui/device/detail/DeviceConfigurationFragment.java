package com.piaggio.bike.ui.device.detail;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.IVehicleModel;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.FragmentDeviceConfigurationBinding;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceConfigurationFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001>B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0018\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0017J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0017J\b\u0010!\u001a\u00020\u0012H\u0016J\b\u0010\"\u001a\u00020\u0012H\u0016J\b\u0010#\u001a\u00020\u0012H\u0016J\u0018\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u000eH\u0016J\u0015\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u0007H\u0000¢\u0006\u0002\b*J\r\u0010+\u001a\u00020\u0012H\u0000¢\u0006\u0002\b,J\r\u0010-\u001a\u00020\u0012H\u0000¢\u0006\u0002\b.J\u001d\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u000eH\u0000¢\u0006\u0002\b2J\r\u00103\u001a\u00020\u0012H\u0000¢\u0006\u0002\b4J\r\u00105\u001a\u00020\u0012H\u0000¢\u0006\u0002\b6J\r\u00107\u001a\u00020\u0012H\u0000¢\u0006\u0002\b8J\u0018\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u000eH\u0002J\u001e\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010<2\u0006\u0010=\u001a\u00020\u000eH\u0002R\u0019\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/piaggio/bike/ui/device/detail/DeviceConfigurationFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentDeviceConfigurationBinding;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "presenter", "Lcom/piaggio/bike/ui/device/detail/DeviceConfigurationPresenter;", "mode", "", "MODE_PAIRED", "MODE_UNPAIRED", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "onCreateOptionsMenu", "menu", "Landroid/view/Menu;", "inflater", "Landroid/view/MenuInflater;", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "onStart", "onStop", "onDestroyView", "onCheckedChanged", "group", "Landroid/widget/RadioGroup;", "checkedId", "setupViews", "name", "setupViews$app_motoguzziRelease", "showPaired", "showPaired$app_motoguzziRelease", "showUnpaired", "showUnpaired$app_motoguzziRelease", "setStartingRole", "currentRole", "driver", "setStartingRole$app_motoguzziRelease", "onOkEvent", "onOkEvent$app_motoguzziRelease", "onErrorEvent", "onErrorEvent$app_motoguzziRelease", "onDisconnection", "onDisconnection$app_motoguzziRelease", "getCheckedIdFromRole", "role", "getRoleFromCheckedId", "Lkotlin/Pair;", "id", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceConfigurationFragment extends BaseViewBindingFragment<FragmentDeviceConfigurationBinding> implements RadioGroup.OnCheckedChangeListener {
    private final int MODE_PAIRED;
    private final int MODE_UNPAIRED;
    private final String TAG;
    private int mode;
    private DeviceConfigurationPresenter presenter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_DEVICE_NAME = "DEVICE_NAME";
    private static final String KEY_ASSOCIATED_TABLEROW = "ASSOCIATED_TABLEROW";
    private static final String KEY_NOT_ASSOCIATED_ENTRY = "NOT_ASSOCIATED_ENTRY";

    @JvmStatic
    public static final DeviceConfigurationFragment newInstance(String str, Integer num, Integer num2) {
        return INSTANCE.newInstance(str, num, num2);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.device.detail.DeviceConfigurationFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceConfigurationFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentDeviceConfigurationBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentDeviceConfigurationBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentDeviceConfigurationBinding;", 0);
        }

        public final FragmentDeviceConfigurationBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentDeviceConfigurationBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentDeviceConfigurationBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public DeviceConfigurationFragment() {
        super(AnonymousClass1.INSTANCE);
        this.TAG = "DeviceConfigurationFragment";
        this.MODE_PAIRED = 1;
        this.MODE_UNPAIRED = 2;
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX INFO: compiled from: DeviceConfigurationFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/ui/device/detail/DeviceConfigurationFragment$Companion;", "", "<init>", "()V", "KEY_DEVICE_NAME", "", "KEY_ASSOCIATED_TABLEROW", "KEY_NOT_ASSOCIATED_ENTRY", "newInstance", "Lcom/piaggio/bike/ui/device/detail/DeviceConfigurationFragment;", "name", "associatedTableRow", "", "notAssociatedEntryNumber", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/piaggio/bike/ui/device/detail/DeviceConfigurationFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final DeviceConfigurationFragment newInstance(String name, Integer associatedTableRow, Integer notAssociatedEntryNumber) {
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = new Bundle();
            bundle.putString(DeviceConfigurationFragment.KEY_DEVICE_NAME, name);
            bundle.putInt(DeviceConfigurationFragment.KEY_ASSOCIATED_TABLEROW, associatedTableRow != null ? associatedTableRow.intValue() : -1);
            bundle.putInt(DeviceConfigurationFragment.KEY_NOT_ASSOCIATED_ENTRY, notAssociatedEntryNumber != null ? notAssociatedEntryNumber.intValue() : -1);
            DeviceConfigurationFragment deviceConfigurationFragment = new DeviceConfigurationFragment();
            deviceConfigurationFragment.setArguments(bundle);
            return deviceConfigurationFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        List<IVehicleModel.BluetoothRoleType> bluetoothRoleList;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(KEY_DEVICE_NAME)) == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        int i = arguments2 != null ? arguments2.getInt(KEY_NOT_ASSOCIATED_ENTRY) : -1;
        Bundle arguments3 = getArguments();
        this.presenter = new DeviceConfigurationPresenter(this, string, i, arguments3 != null ? arguments3.getInt(KEY_ASSOCIATED_TABLEROW) : -1);
        getViewBinding().deviceConfigUnpairButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.device.detail.DeviceConfigurationFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DeviceConfigurationFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicleModel != null && (bluetoothRoleList = associatedVehicleModel.getBluetoothRoleList()) != null) {
            if (!bluetoothRoleList.contains(IVehicleModel.BluetoothRoleType.SMARTPHONE)) {
                getViewBinding().option1.setVisibility(8);
            }
            if (!bluetoothRoleList.contains(IVehicleModel.BluetoothRoleType.HANDSFREE_DRIVER)) {
                getViewBinding().option2.setVisibility(8);
            }
            if (!bluetoothRoleList.contains(IVehicleModel.BluetoothRoleType.HANDSFREE_PASSENGER)) {
                getViewBinding().option3.setVisibility(8);
            }
            if (!bluetoothRoleList.contains(IVehicleModel.BluetoothRoleType.APP_ONLY)) {
                getViewBinding().option4.setVisibility(8);
            }
        }
        DeviceConfigurationPresenter deviceConfigurationPresenter = this.presenter;
        if (deviceConfigurationPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            deviceConfigurationPresenter = null;
        }
        deviceConfigurationPresenter.start$app_motoguzziRelease();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(DeviceConfigurationFragment deviceConfigurationFragment, View view) {
        DeviceConfigurationPresenter deviceConfigurationPresenter = deviceConfigurationFragment.presenter;
        if (deviceConfigurationPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            deviceConfigurationPresenter = null;
        }
        deviceConfigurationPresenter.onUnpairClick$app_motoguzziRelease();
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        int i;
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i2 = this.mode;
        if (i2 == this.MODE_PAIRED) {
            i = R.menu.pmp2_device_configuration_menu_paired;
        } else {
            i = i2 == this.MODE_UNPAIRED ? R.menu.pmp2_device_configuration_menu_unpaired : -1;
        }
        if (i != -1) {
            inflater.inflate(i, menu);
        }
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        DeviceConfigurationPresenter deviceConfigurationPresenter = null;
        if (item.getItemId() == R.id.action_edit) {
            DeviceConfigurationPresenter deviceConfigurationPresenter2 = this.presenter;
            if (deviceConfigurationPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                deviceConfigurationPresenter = deviceConfigurationPresenter2;
            }
            deviceConfigurationPresenter.onEditClick$app_motoguzziRelease();
            return true;
        }
        if (item.getItemId() == R.id.action_pair) {
            DeviceConfigurationPresenter deviceConfigurationPresenter3 = this.presenter;
            if (deviceConfigurationPresenter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                deviceConfigurationPresenter = deviceConfigurationPresenter3;
            }
            deviceConfigurationPresenter.onPairClick$app_motoguzziRelease();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        DeviceConfigurationPresenter deviceConfigurationPresenter = this.presenter;
        if (deviceConfigurationPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            deviceConfigurationPresenter = null;
        }
        deviceConfigurationPresenter.registerEvents$app_motoguzziRelease();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        DeviceConfigurationPresenter deviceConfigurationPresenter = this.presenter;
        if (deviceConfigurationPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            deviceConfigurationPresenter = null;
        }
        deviceConfigurationPresenter.unregisterEvents$app_motoguzziRelease();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        Intrinsics.checkNotNullParameter(group, "group");
        DeviceConfigurationPresenter deviceConfigurationPresenter = this.presenter;
        if (deviceConfigurationPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            deviceConfigurationPresenter = null;
        }
        deviceConfigurationPresenter.onOptionChanged$app_motoguzziRelease(getRoleFromCheckedId(checkedId));
    }

    public final void setupViews$app_motoguzziRelease(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        getViewBinding().deviceConfigTitle.setText(name);
    }

    public final void showPaired$app_motoguzziRelease() {
        this.mode = this.MODE_PAIRED;
        getViewBinding().deviceConfigUnpairButton.setVisibility(0);
        FragmentActivity activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            baseActivity.invalidateOptionsMenu();
        }
    }

    public final void showUnpaired$app_motoguzziRelease() {
        this.mode = this.MODE_UNPAIRED;
        getViewBinding().deviceConfigUnpairButton.setVisibility(4);
        FragmentActivity activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            baseActivity.invalidateOptionsMenu();
        }
    }

    public final void setStartingRole$app_motoguzziRelease(int currentRole, int driver) {
        getViewBinding().deviceConfigRadioGroup.check(getCheckedIdFromRole(currentRole, driver));
        getViewBinding().deviceConfigRadioGroup.setOnCheckedChangeListener(this);
    }

    public final void onOkEvent$app_motoguzziRelease() {
        Log.d(this.TAG, "onOkEvent");
        Toast.makeText(getContext(), R.string.device_config_device_settings_completed, 0).show();
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
        requireActivity().getOnBackPressedDispatcher().onBackPressed();
    }

    public final void onErrorEvent$app_motoguzziRelease() {
        Log.d(this.TAG, "onErrorEvent");
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
        Toast.makeText(getContext(), R.string.device_config_device_settings_error, 0).show();
    }

    public final void onDisconnection$app_motoguzziRelease() {
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
    }

    private final int getCheckedIdFromRole(int role, int driver) {
        if (role == 0) {
            return R.id.option1;
        }
        if (role == 1) {
            if (driver == 0) {
                return R.id.option2;
            }
            if (driver == 1) {
                return R.id.option3;
            }
        }
        if (role == 5) {
            return R.id.option4;
        }
        return -1;
    }

    private final Pair<Integer, Integer> getRoleFromCheckedId(int id) {
        if (id == R.id.option1) {
            return new Pair<>(0, 0);
        }
        if (id == R.id.option2) {
            return new Pair<>(1, 0);
        }
        if (id == R.id.option3) {
            return new Pair<>(1, 1);
        }
        if (id == R.id.option4) {
            return new Pair<>(5, 0);
        }
        return null;
    }
}
