package com.piaggio.bike.ui.vehicle.configuration;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.appdoit.utils.UtilsKt;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.entities.TutorialItem;
import com.piaggio.bike.databinding.FragmentVehicleTutorialItemBinding;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: VehicleTutorialItemFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleTutorialItemFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentVehicleTutorialItemBinding;", "<init>", "()V", "tutorialItem", "Lcom/piaggio/bike/data/entities/TutorialItem;", "tutorialItemPosition", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleTutorialItemFragment extends BaseViewBindingFragment<FragmentVehicleTutorialItemBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_TUTORIAL_ITEM = "vehicle_tutorial_item";
    private static final String KEY_TUTORIAL_ITEM_POSITION = "vehicle_tutorial_item_position";
    private TutorialItem tutorialItem;
    private int tutorialItemPosition;

    @JvmStatic
    public static final VehicleTutorialItemFragment newInstance(TutorialItem tutorialItem, int i) {
        return INSTANCE.newInstance(tutorialItem, i);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.configuration.VehicleTutorialItemFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: VehicleTutorialItemFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentVehicleTutorialItemBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentVehicleTutorialItemBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentVehicleTutorialItemBinding;", 0);
        }

        public final FragmentVehicleTutorialItemBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentVehicleTutorialItemBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentVehicleTutorialItemBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public VehicleTutorialItemFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: VehicleTutorialItemFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleTutorialItemFragment$Companion;", "", "<init>", "()V", "KEY_TUTORIAL_ITEM", "", "KEY_TUTORIAL_ITEM_POSITION", "newInstance", "Lcom/piaggio/bike/ui/vehicle/configuration/VehicleTutorialItemFragment;", "tutorialItem", "Lcom/piaggio/bike/data/entities/TutorialItem;", "position", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final VehicleTutorialItemFragment newInstance(TutorialItem tutorialItem, int position) {
            Intrinsics.checkNotNullParameter(tutorialItem, "tutorialItem");
            VehicleTutorialItemFragment vehicleTutorialItemFragment = new VehicleTutorialItemFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(VehicleTutorialItemFragment.KEY_TUTORIAL_ITEM, tutorialItem);
            bundle.putInt(VehicleTutorialItemFragment.KEY_TUTORIAL_ITEM_POSITION, position);
            vehicleTutorialItemFragment.setArguments(bundle);
            return vehicleTutorialItemFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(KEY_TUTORIAL_ITEM) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.piaggio.bike.data.entities.TutorialItem");
        this.tutorialItem = (TutorialItem) serializable;
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable(KEY_TUTORIAL_ITEM_POSITION) : null;
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type kotlin.Int");
        this.tutorialItemPosition = ((Integer) serializable2).intValue();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        ImageView imageView = getViewBinding().imvTutorialItem;
        Context context = getContext();
        TutorialItem tutorialItem = this.tutorialItem;
        TutorialItem tutorialItem2 = null;
        if (tutorialItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tutorialItem");
            tutorialItem = null;
        }
        imageView.setImageResource(UtilsKt.getDrawableIdForName(context, tutorialItem.getImageAssetKey()));
        if (this.tutorialItemPosition == 0) {
            TextView textView = getViewBinding().tvTutorialTitleItem;
            Context context2 = getContext();
            TutorialItem tutorialItem3 = this.tutorialItem;
            if (tutorialItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tutorialItem");
                tutorialItem3 = null;
            }
            textView.setText(UtilsKt.getStringForId(context2, tutorialItem3.getTitleKey()));
        } else {
            TextView textView2 = getViewBinding().tvTutorialTitleItem;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Context context3 = getContext();
            TutorialItem tutorialItem4 = this.tutorialItem;
            if (tutorialItem4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tutorialItem");
                tutorialItem4 = null;
            }
            String str = String.format(UtilsKt.getStringForId(context3, tutorialItem4.getTitleKey()), Arrays.copyOf(new Object[]{String.valueOf(this.tutorialItemPosition)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView2.setText(str);
        }
        TextView textView3 = getViewBinding().tvTutorialDescriptionItem;
        Context context4 = getContext();
        TutorialItem tutorialItem5 = this.tutorialItem;
        if (tutorialItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tutorialItem");
        } else {
            tutorialItem2 = tutorialItem5;
        }
        textView3.setText(UtilsKt.getStringForId(context4, tutorialItem2.getContentKey()));
    }
}
