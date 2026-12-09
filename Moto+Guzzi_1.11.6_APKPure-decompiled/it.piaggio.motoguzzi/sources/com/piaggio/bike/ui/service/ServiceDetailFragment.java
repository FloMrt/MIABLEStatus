package com.piaggio.bike.ui.service;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.os.BundleKt;
import androidx.core.view.ViewGroupKt;
import com.appdoit.utils.date.XRDatePicker;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.appdoit.utils.view.UtilsKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.textfield.TextInputEditText;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.entities.ServiceProgram;
import com.piaggio.bike.data.model.Dealer;
import com.piaggio.bike.database.entities.Service;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.FragmentServiceDetailBinding;
import com.piaggio.bike.databinding.FragmentServiceDetailBottomsheetSaveBinding;
import com.piaggio.bike.databinding.FragmentServiceDetailListItemBinding;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorActivity;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ServiceDetailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \\2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\\B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\"\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0017J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0015\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#H\u0000¢\u0006\u0002\b$J\u0017\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010#H\u0000¢\u0006\u0002\b'J%\u0010(\u001a\u00020\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\b\u0010,\u001a\u0004\u0018\u00010-H\u0000¢\u0006\u0002\b.J\u001f\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020+2\b\u00103\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0002\u00104J\u0015\u00105\u001a\u00020\n2\u0006\u00106\u001a\u000200H\u0000¢\u0006\u0002\b7J\u0015\u00108\u001a\u00020\n2\u0006\u00109\u001a\u000200H\u0000¢\u0006\u0002\b:J-\u0010G\u001a\u00020\n2\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010I2\b\u0010K\u001a\u0004\u0018\u00010#H\u0000¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020\nH\u0000¢\u0006\u0002\bOJ\u0018\u0010P\u001a\u00020\n2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0017J\u0010\u0010U\u001a\u0002002\u0006\u0010V\u001a\u00020\bH\u0017J\u0010\u0010W\u001a\u00020\n2\u0006\u0010V\u001a\u00020\bH\u0002J\u0010\u0010X\u001a\u00020\n2\u0006\u0010Y\u001a\u000200H\u0002J\u0018\u0010X\u001a\u00020\n2\u0006\u0010Z\u001a\u00020[2\u0006\u0010Y\u001a\u000200H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0017\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010/\u001a\u000200X\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010;\u001a\u0004\u0018\u00010<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010A\u001a\u0004\u0018\u00010BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006]"}, d2 = {"Lcom/piaggio/bike/ui/service/ServiceDetailFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentServiceDetailBinding;", "<init>", "()V", "presenter", "Lcom/piaggio/bike/ui/service/ServiceDetailPresenter;", "selectOrDeselectItem", "Landroid/view/MenuItem;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "onDestroyView", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "mDateFormatter", "Ljava/text/DateFormat;", "kotlin.jvm.PlatformType", "getMDateFormatter", "()Ljava/text/DateFormat;", "mDateFormatter$delegate", "Lkotlin/Lazy;", "showDatePicker", "editText", "Landroid/widget/EditText;", "updateServiceTitle", "title", "", "updateServiceTitle$app_motoguzziRelease", "updateGarageName", "garageName", "updateGarageName$app_motoguzziRelease", "updateList", "interventionList", "", "Lcom/piaggio/bike/data/entities/ServiceProgram$Intervention;", "service", "Lcom/piaggio/bike/database/entities/Service;", "updateList$app_motoguzziRelease", "defaultInterventionChecked", "", "addInterventionItemView", "intervention", "done", "(Lcom/piaggio/bike/data/entities/ServiceProgram$Intervention;Ljava/lang/Boolean;)V", "setSaveButton", "isUpdate", "setSaveButton$app_motoguzziRelease", "saveButtonEnabled", "enabled", "saveButtonEnabled$app_motoguzziRelease", "bottomSheetDialog", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "getBottomSheetDialog", "()Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "setBottomSheetDialog", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "bottomSheetView", "Lcom/piaggio/bike/databinding/FragmentServiceDetailBottomsheetSaveBinding;", "getBottomSheetView", "()Lcom/piaggio/bike/databinding/FragmentServiceDetailBottomsheetSaveBinding;", "setBottomSheetView", "(Lcom/piaggio/bike/databinding/FragmentServiceDetailBottomsheetSaveBinding;)V", "showRegisterBottomSheetDialog", "vehicleKm", "", "serviceDate", "dealerName", "showRegisterBottomSheetDialog$app_motoguzziRelease", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "onServiceSaved", "onServiceSaved$app_motoguzziRelease", "onCreateOptionsMenu", "menu", "Landroid/view/Menu;", "inflater", "Landroid/view/MenuInflater;", "onOptionsItemSelected", "item", "switchSelection", "setAllSelected", "selected", "container", "Landroid/widget/LinearLayout;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ServiceDetailFragment extends BaseViewBindingFragment<FragmentServiceDetailBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_SERVICE_PROGRAM = "serviceProgram";
    private static final String KEY_VEHICLE = "vehicle";
    private BottomSheetDialog bottomSheetDialog;
    private FragmentServiceDetailBottomsheetSaveBinding bottomSheetView;
    private final boolean defaultInterventionChecked;

    /* JADX INFO: renamed from: mDateFormatter$delegate, reason: from kotlin metadata */
    private final Lazy mDateFormatter;
    private ServiceDetailPresenter presenter;
    private MenuItem selectOrDeselectItem;

    @JvmStatic
    public static final ServiceDetailFragment newInstance(ServiceProgram serviceProgram, Vehicle vehicle) {
        return INSTANCE.newInstance(serviceProgram, vehicle);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.service.ServiceDetailFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: ServiceDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentServiceDetailBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentServiceDetailBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentServiceDetailBinding;", 0);
        }

        public final FragmentServiceDetailBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentServiceDetailBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentServiceDetailBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public ServiceDetailFragment() {
        super(AnonymousClass1.INSTANCE);
        this.mDateFormatter = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.service.ServiceDetailFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ServiceDetailFragment.mDateFormatter_delegate$lambda$0(this.f$0);
            }
        });
        this.defaultInterventionChecked = true;
    }

    /* JADX INFO: compiled from: ServiceDetailFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/ui/service/ServiceDetailFragment$Companion;", "", "<init>", "()V", "KEY_SERVICE_PROGRAM", "", "KEY_VEHICLE", "newInstance", "Lcom/piaggio/bike/ui/service/ServiceDetailFragment;", ServiceDetailFragment.KEY_SERVICE_PROGRAM, "Lcom/piaggio/bike/data/entities/ServiceProgram;", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ServiceDetailFragment newInstance(ServiceProgram serviceProgram, Vehicle vehicle) {
            Intrinsics.checkNotNullParameter(serviceProgram, "serviceProgram");
            Intrinsics.checkNotNullParameter(vehicle, "vehicle");
            ServiceDetailFragment serviceDetailFragment = new ServiceDetailFragment();
            serviceDetailFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(ServiceDetailFragment.KEY_SERVICE_PROGRAM, serviceProgram), TuplesKt.to("vehicle", vehicle)));
            return serviceDetailFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(KEY_SERVICE_PROGRAM) : null;
        ServiceProgram serviceProgram = serializable instanceof ServiceProgram ? (ServiceProgram) serializable : null;
        if (serviceProgram == null) {
            throw new IllegalArgumentException("Cannot retrieve Service argument");
        }
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("vehicle") : null;
        Vehicle vehicle = serializable2 instanceof Vehicle ? (Vehicle) serializable2 : null;
        if (vehicle == null) {
            throw new IllegalArgumentException("Cannot retrieve vehicle argument");
        }
        ServiceDetailPresenter serviceDetailPresenter = new ServiceDetailPresenter(this, serviceProgram, vehicle);
        this.presenter = serviceDetailPresenter;
        serviceDetailPresenter.start();
        getViewBinding().serviceDetailContinueButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.service.ServiceDetailFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ServiceDetailFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ServiceDetailFragment serviceDetailFragment, View view) {
        ServiceDetailPresenter serviceDetailPresenter = serviceDetailFragment.presenter;
        if (serviceDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            serviceDetailPresenter = null;
        }
        serviceDetailPresenter.onSaveServiceClick();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ServiceDetailPresenter serviceDetailPresenter = this.presenter;
        if (serviceDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            serviceDetailPresenter = null;
        }
        serviceDetailPresenter.stop();
        super.onDestroyView();
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Dealer.Properties properties;
        String companyName;
        TextInputEditText textInputEditText;
        if (requestCode == 44523 && resultCode == -1) {
            ServiceDetailPresenter serviceDetailPresenter = null;
            Serializable serializableExtra = data != null ? data.getSerializableExtra(DealerLocatorActivity.RESULT_EXTRA_DEALER) : null;
            Dealer dealer = serializableExtra instanceof Dealer ? (Dealer) serializableExtra : null;
            if (dealer == null || (properties = dealer.getProperties()) == null || (companyName = properties.getCompanyName()) == null) {
                return;
            }
            ServiceDetailPresenter serviceDetailPresenter2 = this.presenter;
            if (serviceDetailPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                serviceDetailPresenter = serviceDetailPresenter2;
            }
            serviceDetailPresenter.setDealerName(companyName);
            FragmentServiceDetailBottomsheetSaveBinding fragmentServiceDetailBottomsheetSaveBinding = this.bottomSheetView;
            if (fragmentServiceDetailBottomsheetSaveBinding == null || (textInputEditText = fragmentServiceDetailBottomsheetSaveBinding.serviceDetailSaveBottomSheetServiceField) == null) {
                return;
            }
            textInputEditText.setText(companyName, TextView.BufferType.EDITABLE);
        }
    }

    private final DateFormat getMDateFormatter() {
        return (DateFormat) this.mDateFormatter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateFormat mDateFormatter_delegate$lambda$0(ServiceDetailFragment serviceDetailFragment) {
        return android.text.format.DateFormat.getLongDateFormat(serviceDetailFragment.requireContext());
    }

    private final void showDatePicker(final EditText editText) {
        XRDatePicker xRDatePicker = XRDatePicker.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        XRDatePicker.openDatePicker$default(xRDatePicker, contextRequireContext, new Function1() { // from class: com.piaggio.bike.ui.service.ServiceDetailFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ServiceDetailFragment.showDatePicker$lambda$0(this.f$0, editText, (Calendar) obj);
            }
        }, null, Long.valueOf(System.currentTimeMillis() - ((long) 1000)), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDatePicker$lambda$0(ServiceDetailFragment serviceDetailFragment, EditText editText, Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        ServiceDetailPresenter serviceDetailPresenter = serviceDetailFragment.presenter;
        if (serviceDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            serviceDetailPresenter = null;
        }
        serviceDetailPresenter.setServiceDate(calendar.getTime().getTime());
        editText.setText(serviceDetailFragment.getMDateFormatter().format(calendar.getTime()), TextView.BufferType.EDITABLE);
        return Unit.INSTANCE;
    }

    public final void updateServiceTitle$app_motoguzziRelease(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getViewBinding().serviceDetailTitle.setText(title);
    }

    public final void updateGarageName$app_motoguzziRelease(String garageName) {
        getViewBinding().serviceDetailGarageBox.setVisibility(garageName != null ? 0 : 8);
        getViewBinding().serviceDetailGarageValue.setText(garageName);
    }

    public final void updateList$app_motoguzziRelease(List<ServiceProgram.Intervention> interventionList, Service service) {
        Intrinsics.checkNotNullParameter(interventionList, "interventionList");
        getViewBinding().serviceDetailInspectionContainer.removeAllViews();
        getViewBinding().serviceDetailReplaceContainer.removeAllViews();
        getViewBinding().serviceDetailAdjustmentContainer.removeAllViews();
        getViewBinding().serviceDetailLubricationContainer.removeAllViews();
        getViewBinding().serviceDetailCleaningContainer.removeAllViews();
        HashSet<String> hashSetOperationStringAsSet = service != null ? Service.INSTANCE.operationStringAsSet(service.getOperations()) : null;
        for (ServiceProgram.Intervention intervention : interventionList) {
            addInterventionItemView(intervention, hashSetOperationStringAsSet != null ? Boolean.valueOf(hashSetOperationStringAsSet.contains(intervention.getId())) : null);
        }
        int i = getViewBinding().serviceDetailReplaceContainer.getChildCount() == 0 ? 8 : 0;
        getViewBinding().serviceDetailReplaceContainer.setVisibility(i);
        getViewBinding().serviceDetailReplaceHeader.setVisibility(i);
        int i2 = getViewBinding().serviceDetailInspectionContainer.getChildCount() == 0 ? 8 : 0;
        getViewBinding().serviceDetailInspectionContainer.setVisibility(i2);
        getViewBinding().serviceDetailInspectionHeader.setVisibility(i2);
        int i3 = getViewBinding().serviceDetailAdjustmentContainer.getChildCount() == 0 ? 8 : 0;
        getViewBinding().serviceDetailAdjustmentContainer.setVisibility(i3);
        getViewBinding().serviceDetailAdjustmentHeader.setVisibility(i3);
        int i4 = getViewBinding().serviceDetailLubricationContainer.getChildCount() == 0 ? 8 : 0;
        getViewBinding().serviceDetailLubricationContainer.setVisibility(i4);
        getViewBinding().serviceDetailLubricationHeader.setVisibility(i4);
        int i5 = getViewBinding().serviceDetailCleaningContainer.getChildCount() != 0 ? 0 : 8;
        getViewBinding().serviceDetailCleaningContainer.setVisibility(i5);
        getViewBinding().serviceDetailCleaningHeader.setVisibility(i5);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
    private final void addInterventionItemView(final ServiceProgram.Intervention intervention, Boolean done) {
        LinearLayout linearLayout;
        FragmentServiceDetailListItemBinding fragmentServiceDetailListItemBindingInflate;
        boolean zBooleanValue;
        ServiceDetailPresenter serviceDetailPresenter;
        boolean zBooleanValue2;
        String type = intervention.getType();
        int iHashCode = type.hashCode();
        if (iHashCode == 65) {
            if (type.equals("A")) {
                linearLayout = getViewBinding().serviceDetailAdjustmentContainer;
                Intrinsics.checkNotNull(linearLayout);
                fragmentServiceDetailListItemBindingInflate = FragmentServiceDetailListItemBinding.inflate(getLayoutInflater(), linearLayout, false);
                MaterialCheckBox materialCheckBox = fragmentServiceDetailListItemBindingInflate.interventionCheckbox;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                materialCheckBox.setText(intervention.getTitle(contextRequireContext));
                MaterialCheckBox materialCheckBox2 = fragmentServiceDetailListItemBindingInflate.interventionCheckbox;
                if (done != null) {
                    zBooleanValue = done.booleanValue();
                } else {
                    zBooleanValue = this.defaultInterventionChecked;
                }
                materialCheckBox2.setChecked(zBooleanValue);
                serviceDetailPresenter = this.presenter;
                if (serviceDetailPresenter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    serviceDetailPresenter = null;
                }
                if (done != null) {
                    zBooleanValue2 = done.booleanValue();
                } else {
                    zBooleanValue2 = this.defaultInterventionChecked;
                }
                serviceDetailPresenter.checkIntervention(intervention, zBooleanValue2);
                fragmentServiceDetailListItemBindingInflate.interventionCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.piaggio.bike.ui.service.ServiceDetailFragment$$ExternalSyntheticLambda0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        ServiceDetailFragment.addInterventionItemView$lambda$0$0(this.f$0, intervention, compoundButton, z);
                    }
                });
                if (intervention.getNoteId().length() == 0) {
                    fragmentServiceDetailListItemBindingInflate.interventionNotes.setVisibility(8);
                } else {
                    fragmentServiceDetailListItemBindingInflate.interventionNotes.setVisibility(0);
                    TextView textView = fragmentServiceDetailListItemBindingInflate.interventionNotes;
                    XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
                    Context contextRequireContext2 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    textView.setText(xRResourcesUtils.getStringResourceByName(contextRequireContext2, intervention.getNoteId(), intervention.getNoteId()));
                }
                fragmentServiceDetailListItemBindingInflate.getRoot().setTag(fragmentServiceDetailListItemBindingInflate);
                linearLayout.addView(fragmentServiceDetailListItemBindingInflate.getRoot());
                return;
            }
            throw new IllegalStateException("Unhandled Inspection type " + intervention.getType());
        }
        if (iHashCode == 67) {
            if (type.equals(ServiceProgram.Intervention.CLEANING)) {
                linearLayout = getViewBinding().serviceDetailCleaningContainer;
                Intrinsics.checkNotNull(linearLayout);
                fragmentServiceDetailListItemBindingInflate = FragmentServiceDetailListItemBinding.inflate(getLayoutInflater(), linearLayout, false);
                MaterialCheckBox materialCheckBox3 = fragmentServiceDetailListItemBindingInflate.interventionCheckbox;
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                materialCheckBox3.setText(intervention.getTitle(contextRequireContext3));
                MaterialCheckBox materialCheckBox4 = fragmentServiceDetailListItemBindingInflate.interventionCheckbox;
                if (done != null) {
                    zBooleanValue = done.booleanValue();
                } else {
                    zBooleanValue = this.defaultInterventionChecked;
                }
                materialCheckBox4.setChecked(zBooleanValue);
                serviceDetailPresenter = this.presenter;
                if (serviceDetailPresenter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    serviceDetailPresenter = null;
                }
                if (done != null) {
                    zBooleanValue2 = done.booleanValue();
                } else {
                    zBooleanValue2 = this.defaultInterventionChecked;
                }
                serviceDetailPresenter.checkIntervention(intervention, zBooleanValue2);
                fragmentServiceDetailListItemBindingInflate.interventionCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.piaggio.bike.ui.service.ServiceDetailFragment$$ExternalSyntheticLambda0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        ServiceDetailFragment.addInterventionItemView$lambda$0$0(this.f$0, intervention, compoundButton, z);
                    }
                });
                if (intervention.getNoteId().length() == 0) {
                    fragmentServiceDetailListItemBindingInflate.interventionNotes.setVisibility(8);
                } else {
                    fragmentServiceDetailListItemBindingInflate.interventionNotes.setVisibility(0);
                    TextView textView2 = fragmentServiceDetailListItemBindingInflate.interventionNotes;
                    XRResourcesUtils xRResourcesUtils2 = XRResourcesUtils.INSTANCE;
                    Context contextRequireContext4 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                    textView2.setText(xRResourcesUtils2.getStringResourceByName(contextRequireContext4, intervention.getNoteId(), intervention.getNoteId()));
                }
                fragmentServiceDetailListItemBindingInflate.getRoot().setTag(fragmentServiceDetailListItemBindingInflate);
                linearLayout.addView(fragmentServiceDetailListItemBindingInflate.getRoot());
                return;
            }
            throw new IllegalStateException("Unhandled Inspection type " + intervention.getType());
        }
        if (iHashCode == 73) {
            if (type.equals(ServiceProgram.Intervention.INSPECTION)) {
                linearLayout = getViewBinding().serviceDetailInspectionContainer;
                Intrinsics.checkNotNull(linearLayout);
                fragmentServiceDetailListItemBindingInflate = FragmentServiceDetailListItemBinding.inflate(getLayoutInflater(), linearLayout, false);
                MaterialCheckBox materialCheckBox5 = fragmentServiceDetailListItemBindingInflate.interventionCheckbox;
                Context contextRequireContext5 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                materialCheckBox5.setText(intervention.getTitle(contextRequireContext5));
                MaterialCheckBox materialCheckBox6 = fragmentServiceDetailListItemBindingInflate.interventionCheckbox;
                if (done != null) {
                    zBooleanValue = done.booleanValue();
                } else {
                    zBooleanValue = this.defaultInterventionChecked;
                }
                materialCheckBox6.setChecked(zBooleanValue);
                serviceDetailPresenter = this.presenter;
                if (serviceDetailPresenter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    serviceDetailPresenter = null;
                }
                if (done != null) {
                    zBooleanValue2 = done.booleanValue();
                } else {
                    zBooleanValue2 = this.defaultInterventionChecked;
                }
                serviceDetailPresenter.checkIntervention(intervention, zBooleanValue2);
                fragmentServiceDetailListItemBindingInflate.interventionCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.piaggio.bike.ui.service.ServiceDetailFragment$$ExternalSyntheticLambda0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        ServiceDetailFragment.addInterventionItemView$lambda$0$0(this.f$0, intervention, compoundButton, z);
                    }
                });
                if (intervention.getNoteId().length() == 0) {
                    fragmentServiceDetailListItemBindingInflate.interventionNotes.setVisibility(8);
                } else {
                    fragmentServiceDetailListItemBindingInflate.interventionNotes.setVisibility(0);
                    TextView textView3 = fragmentServiceDetailListItemBindingInflate.interventionNotes;
                    XRResourcesUtils xRResourcesUtils3 = XRResourcesUtils.INSTANCE;
                    Context contextRequireContext6 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
                    textView3.setText(xRResourcesUtils3.getStringResourceByName(contextRequireContext6, intervention.getNoteId(), intervention.getNoteId()));
                }
                fragmentServiceDetailListItemBindingInflate.getRoot().setTag(fragmentServiceDetailListItemBindingInflate);
                linearLayout.addView(fragmentServiceDetailListItemBindingInflate.getRoot());
                return;
            }
            throw new IllegalStateException("Unhandled Inspection type " + intervention.getType());
        }
        if (iHashCode == 76) {
            if (type.equals(ServiceProgram.Intervention.LUBRICATION)) {
                linearLayout = getViewBinding().serviceDetailLubricationContainer;
                Intrinsics.checkNotNull(linearLayout);
                fragmentServiceDetailListItemBindingInflate = FragmentServiceDetailListItemBinding.inflate(getLayoutInflater(), linearLayout, false);
                MaterialCheckBox materialCheckBox7 = fragmentServiceDetailListItemBindingInflate.interventionCheckbox;
                Context contextRequireContext7 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
                materialCheckBox7.setText(intervention.getTitle(contextRequireContext7));
                MaterialCheckBox materialCheckBox8 = fragmentServiceDetailListItemBindingInflate.interventionCheckbox;
                if (done != null) {
                    zBooleanValue = done.booleanValue();
                } else {
                    zBooleanValue = this.defaultInterventionChecked;
                }
                materialCheckBox8.setChecked(zBooleanValue);
                serviceDetailPresenter = this.presenter;
                if (serviceDetailPresenter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    serviceDetailPresenter = null;
                }
                if (done != null) {
                    zBooleanValue2 = done.booleanValue();
                } else {
                    zBooleanValue2 = this.defaultInterventionChecked;
                }
                serviceDetailPresenter.checkIntervention(intervention, zBooleanValue2);
                fragmentServiceDetailListItemBindingInflate.interventionCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.piaggio.bike.ui.service.ServiceDetailFragment$$ExternalSyntheticLambda0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        ServiceDetailFragment.addInterventionItemView$lambda$0$0(this.f$0, intervention, compoundButton, z);
                    }
                });
                if (intervention.getNoteId().length() == 0) {
                    fragmentServiceDetailListItemBindingInflate.interventionNotes.setVisibility(8);
                } else {
                    fragmentServiceDetailListItemBindingInflate.interventionNotes.setVisibility(0);
                    TextView textView4 = fragmentServiceDetailListItemBindingInflate.interventionNotes;
                    XRResourcesUtils xRResourcesUtils4 = XRResourcesUtils.INSTANCE;
                    Context contextRequireContext8 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
                    textView4.setText(xRResourcesUtils4.getStringResourceByName(contextRequireContext8, intervention.getNoteId(), intervention.getNoteId()));
                }
                fragmentServiceDetailListItemBindingInflate.getRoot().setTag(fragmentServiceDetailListItemBindingInflate);
                linearLayout.addView(fragmentServiceDetailListItemBindingInflate.getRoot());
                return;
            }
            throw new IllegalStateException("Unhandled Inspection type " + intervention.getType());
        }
        if (iHashCode == 82 && type.equals(ServiceProgram.Intervention.REPLACING)) {
            linearLayout = getViewBinding().serviceDetailReplaceContainer;
            Intrinsics.checkNotNull(linearLayout);
            fragmentServiceDetailListItemBindingInflate = FragmentServiceDetailListItemBinding.inflate(getLayoutInflater(), linearLayout, false);
            MaterialCheckBox materialCheckBox9 = fragmentServiceDetailListItemBindingInflate.interventionCheckbox;
            Context contextRequireContext9 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext9, "requireContext(...)");
            materialCheckBox9.setText(intervention.getTitle(contextRequireContext9));
            MaterialCheckBox materialCheckBox10 = fragmentServiceDetailListItemBindingInflate.interventionCheckbox;
            if (done != null) {
                zBooleanValue = done.booleanValue();
            } else {
                zBooleanValue = this.defaultInterventionChecked;
            }
            materialCheckBox10.setChecked(zBooleanValue);
            serviceDetailPresenter = this.presenter;
            if (serviceDetailPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                serviceDetailPresenter = null;
            }
            if (done != null) {
                zBooleanValue2 = done.booleanValue();
            } else {
                zBooleanValue2 = this.defaultInterventionChecked;
            }
            serviceDetailPresenter.checkIntervention(intervention, zBooleanValue2);
            fragmentServiceDetailListItemBindingInflate.interventionCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.piaggio.bike.ui.service.ServiceDetailFragment$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    ServiceDetailFragment.addInterventionItemView$lambda$0$0(this.f$0, intervention, compoundButton, z);
                }
            });
            if (intervention.getNoteId().length() == 0) {
                fragmentServiceDetailListItemBindingInflate.interventionNotes.setVisibility(8);
            } else {
                fragmentServiceDetailListItemBindingInflate.interventionNotes.setVisibility(0);
                TextView textView5 = fragmentServiceDetailListItemBindingInflate.interventionNotes;
                XRResourcesUtils xRResourcesUtils5 = XRResourcesUtils.INSTANCE;
                Context contextRequireContext10 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext10, "requireContext(...)");
                textView5.setText(xRResourcesUtils5.getStringResourceByName(contextRequireContext10, intervention.getNoteId(), intervention.getNoteId()));
            }
            fragmentServiceDetailListItemBindingInflate.getRoot().setTag(fragmentServiceDetailListItemBindingInflate);
            linearLayout.addView(fragmentServiceDetailListItemBindingInflate.getRoot());
            return;
        }
        throw new IllegalStateException("Unhandled Inspection type " + intervention.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addInterventionItemView$lambda$0$0(ServiceDetailFragment serviceDetailFragment, ServiceProgram.Intervention intervention, CompoundButton buttonView, boolean z) {
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        ServiceDetailPresenter serviceDetailPresenter = serviceDetailFragment.presenter;
        ServiceDetailPresenter serviceDetailPresenter2 = null;
        if (serviceDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            serviceDetailPresenter = null;
        }
        serviceDetailPresenter.checkIntervention(intervention, z);
        ServiceDetailPresenter serviceDetailPresenter3 = serviceDetailFragment.presenter;
        if (serviceDetailPresenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            serviceDetailPresenter2 = serviceDetailPresenter3;
        }
        if (serviceDetailPresenter2.allSelected()) {
            MenuItem menuItem = serviceDetailFragment.selectOrDeselectItem;
            if (menuItem != null) {
                menuItem.setTitle(serviceDetailFragment.getString(R.string.service_detail_deselect_all));
                return;
            }
            return;
        }
        MenuItem menuItem2 = serviceDetailFragment.selectOrDeselectItem;
        if (menuItem2 != null) {
            menuItem2.setTitle(serviceDetailFragment.getString(R.string.service_detail_select_all));
        }
    }

    public final void setSaveButton$app_motoguzziRelease(boolean isUpdate) {
        String string;
        MaterialButton materialButton = getViewBinding().serviceDetailContinueButton;
        if (isUpdate) {
            string = getString(R.string.service_detail_update_button);
        } else {
            string = getString(R.string.service_detail_continue_button);
        }
        materialButton.setText(string);
    }

    public final void saveButtonEnabled$app_motoguzziRelease(boolean enabled) {
        MaterialButton materialButton;
        FragmentServiceDetailBottomsheetSaveBinding fragmentServiceDetailBottomsheetSaveBinding = this.bottomSheetView;
        if (fragmentServiceDetailBottomsheetSaveBinding == null || (materialButton = fragmentServiceDetailBottomsheetSaveBinding.serviceDetailSaveBottomSheetSaveButton) == null) {
            return;
        }
        materialButton.setEnabled(enabled);
    }

    public final BottomSheetDialog getBottomSheetDialog() {
        return this.bottomSheetDialog;
    }

    public final void setBottomSheetDialog(BottomSheetDialog bottomSheetDialog) {
        this.bottomSheetDialog = bottomSheetDialog;
    }

    public final FragmentServiceDetailBottomsheetSaveBinding getBottomSheetView() {
        return this.bottomSheetView;
    }

    public final void setBottomSheetView(FragmentServiceDetailBottomsheetSaveBinding fragmentServiceDetailBottomsheetSaveBinding) {
        this.bottomSheetView = fragmentServiceDetailBottomsheetSaveBinding;
    }

    public final void showRegisterBottomSheetDialog$app_motoguzziRelease(Long vehicleKm, Long serviceDate, String dealerName) {
        LayoutInflater layoutInflater = getLayoutInflater();
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        final FragmentServiceDetailBottomsheetSaveBinding fragmentServiceDetailBottomsheetSaveBindingInflate = FragmentServiceDetailBottomsheetSaveBinding.inflate(layoutInflater, (ViewGroup) view, false);
        Intrinsics.checkNotNullExpressionValue(fragmentServiceDetailBottomsheetSaveBindingInflate, "inflate(...)");
        TextInputEditText serviceDetailSaveBottomSheetDateField = fragmentServiceDetailBottomsheetSaveBindingInflate.serviceDetailSaveBottomSheetDateField;
        Intrinsics.checkNotNullExpressionValue(serviceDetailSaveBottomSheetDateField, "serviceDetailSaveBottomSheetDateField");
        UtilsKt.lockEdit(serviceDetailSaveBottomSheetDateField);
        fragmentServiceDetailBottomsheetSaveBindingInflate.serviceDetailSaveBottomSheetDateField.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.service.ServiceDetailFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ServiceDetailFragment.showRegisterBottomSheetDialog$lambda$0(this.f$0, fragmentServiceDetailBottomsheetSaveBindingInflate, view2);
            }
        });
        TextInputEditText serviceDetailSaveBottomSheetKmField = fragmentServiceDetailBottomsheetSaveBindingInflate.serviceDetailSaveBottomSheetKmField;
        Intrinsics.checkNotNullExpressionValue(serviceDetailSaveBottomSheetKmField, "serviceDetailSaveBottomSheetKmField");
        serviceDetailSaveBottomSheetKmField.addTextChangedListener(new TextWatcher() { // from class: com.piaggio.bike.ui.service.ServiceDetailFragment$showRegisterBottomSheetDialog$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                Long longOrNull = StringsKt.toLongOrNull(String.valueOf(text));
                if (longOrNull != null) {
                    long jLongValue = longOrNull.longValue();
                    ServiceDetailPresenter serviceDetailPresenter = this.this$0.presenter;
                    if (serviceDetailPresenter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        serviceDetailPresenter = null;
                    }
                    serviceDetailPresenter.setVehicleKm(Long.valueOf(jLongValue));
                }
            }
        });
        TextInputEditText serviceDetailSaveBottomSheetServiceField = fragmentServiceDetailBottomsheetSaveBindingInflate.serviceDetailSaveBottomSheetServiceField;
        Intrinsics.checkNotNullExpressionValue(serviceDetailSaveBottomSheetServiceField, "serviceDetailSaveBottomSheetServiceField");
        UtilsKt.lockEdit(serviceDetailSaveBottomSheetServiceField);
        fragmentServiceDetailBottomsheetSaveBindingInflate.serviceDetailSaveBottomSheetServiceField.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.service.ServiceDetailFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ServiceDetailFragment.showRegisterBottomSheetDialog$lambda$2(this.f$0, view2);
            }
        });
        fragmentServiceDetailBottomsheetSaveBindingInflate.serviceDetailSaveBottomSheetSaveButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.service.ServiceDetailFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ServiceDetailFragment.showRegisterBottomSheetDialog$lambda$3(this.f$0, view2);
            }
        });
        if (vehicleKm != null) {
            fragmentServiceDetailBottomsheetSaveBindingInflate.serviceDetailSaveBottomSheetKmField.setText(String.valueOf(vehicleKm.longValue()), TextView.BufferType.EDITABLE);
        }
        if (serviceDate != null) {
            fragmentServiceDetailBottomsheetSaveBindingInflate.serviceDetailSaveBottomSheetDateField.setText(getMDateFormatter().format(Long.valueOf(serviceDate.longValue())), TextView.BufferType.EDITABLE);
        }
        if (dealerName != null) {
            fragmentServiceDetailBottomsheetSaveBindingInflate.serviceDetailSaveBottomSheetServiceField.setText(dealerName, TextView.BufferType.EDITABLE);
        }
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        bottomSheetDialog.setContentView(fragmentServiceDetailBottomsheetSaveBindingInflate.getRoot());
        bottomSheetDialog.show();
        this.bottomSheetDialog = bottomSheetDialog;
        this.bottomSheetView = fragmentServiceDetailBottomsheetSaveBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRegisterBottomSheetDialog$lambda$0(ServiceDetailFragment serviceDetailFragment, FragmentServiceDetailBottomsheetSaveBinding fragmentServiceDetailBottomsheetSaveBinding, View view) {
        TextInputEditText serviceDetailSaveBottomSheetDateField = fragmentServiceDetailBottomsheetSaveBinding.serviceDetailSaveBottomSheetDateField;
        Intrinsics.checkNotNullExpressionValue(serviceDetailSaveBottomSheetDateField, "serviceDetailSaveBottomSheetDateField");
        serviceDetailFragment.showDatePicker(serviceDetailSaveBottomSheetDateField);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRegisterBottomSheetDialog$lambda$2(ServiceDetailFragment serviceDetailFragment, View view) {
        DealerLocatorActivity.INSTANCE.startForResultSelectDealer(serviceDetailFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRegisterBottomSheetDialog$lambda$3(ServiceDetailFragment serviceDetailFragment, View view) {
        ServiceDetailPresenter serviceDetailPresenter = serviceDetailFragment.presenter;
        if (serviceDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            serviceDetailPresenter = null;
        }
        serviceDetailPresenter.saveService();
        BottomSheetDialog bottomSheetDialog = serviceDetailFragment.bottomSheetDialog;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
    }

    public final void onServiceSaved$app_motoguzziRelease() {
        requireActivity().getOnBackPressedDispatcher().onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(R.menu.fragment_service_detail_menu, menu);
        this.selectOrDeselectItem = menu.findItem(R.id.selectOrDeselect);
        ServiceDetailPresenter serviceDetailPresenter = this.presenter;
        if (serviceDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            serviceDetailPresenter = null;
        }
        if (serviceDetailPresenter.allSelected()) {
            MenuItem menuItem = this.selectOrDeselectItem;
            if (menuItem != null) {
                menuItem.setTitle(getString(R.string.service_detail_deselect_all));
                return;
            }
            return;
        }
        MenuItem menuItem2 = this.selectOrDeselectItem;
        if (menuItem2 != null) {
            menuItem2.setTitle(getString(R.string.service_detail_select_all));
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R.id.selectOrDeselect) {
            switchSelection(item);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private final void switchSelection(MenuItem item) {
        ServiceDetailPresenter serviceDetailPresenter = this.presenter;
        if (serviceDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            serviceDetailPresenter = null;
        }
        if (serviceDetailPresenter.allSelected()) {
            setAllSelected(false);
            item.setTitle(getString(R.string.service_detail_select_all));
        } else {
            setAllSelected(true);
            item.setTitle(getString(R.string.service_detail_deselect_all));
        }
    }

    private final void setAllSelected(boolean selected) {
        LinearLayout serviceDetailInspectionContainer = getViewBinding().serviceDetailInspectionContainer;
        Intrinsics.checkNotNullExpressionValue(serviceDetailInspectionContainer, "serviceDetailInspectionContainer");
        setAllSelected(serviceDetailInspectionContainer, selected);
        LinearLayout serviceDetailReplaceContainer = getViewBinding().serviceDetailReplaceContainer;
        Intrinsics.checkNotNullExpressionValue(serviceDetailReplaceContainer, "serviceDetailReplaceContainer");
        setAllSelected(serviceDetailReplaceContainer, selected);
        LinearLayout serviceDetailAdjustmentContainer = getViewBinding().serviceDetailAdjustmentContainer;
        Intrinsics.checkNotNullExpressionValue(serviceDetailAdjustmentContainer, "serviceDetailAdjustmentContainer");
        setAllSelected(serviceDetailAdjustmentContainer, selected);
        LinearLayout serviceDetailLubricationContainer = getViewBinding().serviceDetailLubricationContainer;
        Intrinsics.checkNotNullExpressionValue(serviceDetailLubricationContainer, "serviceDetailLubricationContainer");
        setAllSelected(serviceDetailLubricationContainer, selected);
        LinearLayout serviceDetailCleaningContainer = getViewBinding().serviceDetailCleaningContainer;
        Intrinsics.checkNotNullExpressionValue(serviceDetailCleaningContainer, "serviceDetailCleaningContainer");
        setAllSelected(serviceDetailCleaningContainer, selected);
    }

    private final void setAllSelected(LinearLayout container, boolean selected) {
        for (View view : ViewGroupKt.getChildren(container)) {
            if (view.getTag() instanceof FragmentServiceDetailListItemBinding) {
                Object tag = view.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.piaggio.bike.databinding.FragmentServiceDetailListItemBinding");
                ((FragmentServiceDetailListItemBinding) tag).interventionCheckbox.setChecked(selected);
            }
        }
    }
}
