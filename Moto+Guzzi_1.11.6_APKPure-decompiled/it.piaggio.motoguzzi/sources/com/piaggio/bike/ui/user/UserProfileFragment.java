package com.piaggio.bike.ui.user;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.appdoit.utils.date.XRDatePicker;
import com.appdoit.utils.device.XRLocaleUtils;
import com.appdoit.utils.image.XRImageUtils;
import com.appdoit.utils.imagepicker.ImagePicker;
import com.appdoit.utils.imagepicker.OnImagePickedListener;
import com.appdoit.utils.string.StringExtensionsKt;
import com.appdoit.utils.view.UtilsKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.BuildConfig;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.authentication.AuthenticationManager;
import com.piaggio.bike.data.authentication.GigyaManager;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.data.events.AppStatusEvent;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.databinding.FormSwitchBinding;
import com.piaggio.bike.databinding.FragmentEmptyStateBinding;
import com.piaggio.bike.databinding.FragmentUserProfileBinding;
import com.piaggio.bike.databinding.ViewUserProfileTextFieldBinding;
import com.piaggio.bike.ui.authentication.activity.AuthenticationActivity;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.WebViewActivity;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: UserProfileFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 @2\u00020\u0001:\u0002@AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010!\u001a\u00020\u0016H\u0016J\b\u0010\"\u001a\u00020\u0016H\u0002J\b\u0010#\u001a\u00020\u0016H\u0002J\b\u0010$\u001a\u00020\u0016H\u0016J\b\u0010%\u001a\u00020\u0016H\u0016J\b\u0010&\u001a\u00020\u0016H\u0002J\b\u0010'\u001a\u00020\u0016H\u0002J\u0006\u0010(\u001a\u00020\u0016J\u0006\u0010)\u001a\u00020\u0016J\u0006\u0010*\u001a\u00020\u0016J\u0006\u0010+\u001a\u00020\u0016J\b\u0010,\u001a\u00020\u0016H\u0002J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u00100J\"\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u000106H\u0017J-\u00107\u001a\u00020\u00162\u0006\u00102\u001a\u0002032\u000e\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u0010092\u0006\u0010:\u001a\u00020;H\u0017¢\u0006\u0002\u0010<J\u0010\u0010=\u001a\u00020\u00162\u0006\u0010>\u001a\u00020?H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/piaggio/bike/ui/user/UserProfileFragment;", "Lcom/piaggio/bike/base/BaseFragment;", "<init>", "()V", "binding", "Lcom/piaggio/bike/databinding/FragmentUserProfileBinding;", "emptyBinding", "Lcom/piaggio/bike/databinding/FragmentEmptyStateBinding;", "appStatus", "Lcom/piaggio/bike/data/DataManager$AppStatus;", "mBirthdayFormatter", "Ljava/text/SimpleDateFormat;", "mBirthday", "", "Ljava/lang/Long;", "mCountryCode", "", "mImagePicker", "Lcom/appdoit/utils/imagepicker/ImagePicker;", "mUserPhotoUri", "Landroid/net/Uri;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "onDestroyView", "setupLayout", "showBirthdayDatePicker", "onDestroy", "internalReload", "actionSaveProfile", "actionSaveChineseProfile", "showCountrySelectionDialog", "onUpdateSuccess", "onUpdatedError", "onValidationError", "actionUpdateUserPhoto", "onPhotoPicked", "Landroid/graphics/Bitmap;", "imageUri", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onAppStatusChange", "appStatusEvent", "Lcom/piaggio/bike/data/events/AppStatusEvent;", "Companion", "PickerListener", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserProfileFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DataManager.AppStatus appStatus;
    private FragmentUserProfileBinding binding;
    private FragmentEmptyStateBinding emptyBinding;
    private Long mBirthday;
    private final SimpleDateFormat mBirthdayFormatter = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
    private String mCountryCode = "";
    private ImagePicker mImagePicker;
    private Uri mUserPhotoUri;

    /* JADX INFO: compiled from: UserProfileFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DataManager.AppStatus.values().length];
            try {
                iArr[DataManager.AppStatus.GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final UserProfileFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: compiled from: UserProfileFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/user/UserProfileFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/user/UserProfileFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final UserProfileFragment newInstance() {
            return new UserProfileFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DataManager.AppStatus appStatus = DataManager.INSTANCE.getAppStatus();
        this.appStatus = appStatus;
        if (appStatus == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appStatus");
            appStatus = null;
        }
        if (WhenMappings.$EnumSwitchMapping$0[appStatus.ordinal()] == 1) {
            FragmentEmptyStateBinding fragmentEmptyStateBindingInflate = FragmentEmptyStateBinding.inflate(getLayoutInflater(), container, false);
            fragmentEmptyStateBindingInflate.emptyStateTitle.setText(getString(R.string.empty_state_profile_guest_title));
            fragmentEmptyStateBindingInflate.emptyStateDescription.setText(getString(R.string.empty_state_profile_guest_description));
            fragmentEmptyStateBindingInflate.emptyStateAction.setText(getString(R.string.empty_state_profile_guest_action_button));
            fragmentEmptyStateBindingInflate.emptyStateAction.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.user.UserProfileFragment$$ExternalSyntheticLambda11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserProfileFragment.onCreateView$lambda$0$0(this.f$0, view);
                }
            });
            AppBarLayout root = fragmentEmptyStateBindingInflate.toolbarLayout.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            BaseFragment.spacingWithStatusBar$default(this, root, false, 0, 6, null);
            this.emptyBinding = fragmentEmptyStateBindingInflate;
            Intrinsics.checkNotNull(fragmentEmptyStateBindingInflate);
            LinearLayout root2 = fragmentEmptyStateBindingInflate.getRoot();
            Intrinsics.checkNotNull(root2);
            return root2;
        }
        FragmentUserProfileBinding fragmentUserProfileBindingInflate = FragmentUserProfileBinding.inflate(inflater, container, false);
        this.binding = fragmentUserProfileBindingInflate;
        Intrinsics.checkNotNull(fragmentUserProfileBindingInflate);
        RelativeLayout userProfileHeader = fragmentUserProfileBindingInflate.userProfileHeader;
        Intrinsics.checkNotNullExpressionValue(userProfileHeader, "userProfileHeader");
        BaseFragment.spacingWithStatusBar$default(this, userProfileHeader, false, 0, 6, null);
        setupLayout();
        FragmentUserProfileBinding fragmentUserProfileBinding = this.binding;
        Intrinsics.checkNotNull(fragmentUserProfileBinding);
        NestedScrollView root3 = fragmentUserProfileBinding.getRoot();
        Intrinsics.checkNotNull(root3);
        return root3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0(UserProfileFragment userProfileFragment, View view) {
        AuthenticationActivity.Companion companion = AuthenticationActivity.INSTANCE;
        Context contextRequireContext = userProfileFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext);
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        ImageButton imageButton;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "profile");
        FragmentUserProfileBinding fragmentUserProfileBinding = this.binding;
        if (fragmentUserProfileBinding == null || (imageButton = fragmentUserProfileBinding.btnBack) == null) {
            return;
        }
        imageButton.setVisibility(Intrinsics.areEqual(getString(R.string.brand), "VESPA") ? 0 : 8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.binding = null;
        this.emptyBinding = null;
        super.onDestroyView();
    }

    private final void setupLayout() {
        NestedScrollView root;
        FragmentUserProfileBinding fragmentUserProfileBinding = this.binding;
        if (fragmentUserProfileBinding == null || (root = fragmentUserProfileBinding.getRoot()) == null) {
            return;
        }
        root.post(new Runnable() { // from class: com.piaggio.bike.ui.user.UserProfileFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                UserProfileFragment.setupLayout$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLayout$lambda$0(final UserProfileFragment userProfileFragment) {
        FragmentUserProfileBinding fragmentUserProfileBinding = userProfileFragment.binding;
        if (fragmentUserProfileBinding != null) {
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            if (currentUser != null) {
                userProfileFragment.mBirthday = currentUser.getBirthday();
                String countryCode = currentUser.getCountryCode();
                if (countryCode == null) {
                    countryCode = "";
                }
                userProfileFragment.mCountryCode = countryCode;
                fragmentUserProfileBinding.username.setText(currentUser.getName());
                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding = fragmentUserProfileBinding.fieldName;
                viewUserProfileTextFieldBinding.textFieldLabel.setText(userProfileFragment.getString(R.string.user_profile_name_label));
                viewUserProfileTextFieldBinding.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_name, 0, 0, 0);
                viewUserProfileTextFieldBinding.textFieldValue.setInputType(8192);
                viewUserProfileTextFieldBinding.textFieldValue.setText(currentUser.getName(), TextView.BufferType.EDITABLE);
                TextInputEditText textFieldValue = viewUserProfileTextFieldBinding.textFieldValue;
                Intrinsics.checkNotNullExpressionValue(textFieldValue, "textFieldValue");
                UtilsKt.lockEdit(textFieldValue);
                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding2 = fragmentUserProfileBinding.fieldSurname;
                viewUserProfileTextFieldBinding2.textFieldLabel.setText(userProfileFragment.getString(R.string.user_profile_surname_label));
                viewUserProfileTextFieldBinding2.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_name, 0, 0, 0);
                viewUserProfileTextFieldBinding2.textFieldValue.setInputType(8192);
                viewUserProfileTextFieldBinding2.textFieldValue.setText(currentUser.getLastName(), TextView.BufferType.EDITABLE);
                TextInputEditText textFieldValue2 = viewUserProfileTextFieldBinding2.textFieldValue;
                Intrinsics.checkNotNullExpressionValue(textFieldValue2, "textFieldValue");
                UtilsKt.lockEdit(textFieldValue2);
                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding3 = fragmentUserProfileBinding.fieldBirthday;
                viewUserProfileTextFieldBinding3.textFieldLabel.setText(userProfileFragment.getString(R.string.user_profile_birthday_label));
                viewUserProfileTextFieldBinding3.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_birth, 0, 0, 0);
                Long birthday = currentUser.getBirthday();
                if (birthday != null) {
                    long jLongValue = birthday.longValue();
                    TextInputEditText textInputEditText = viewUserProfileTextFieldBinding3.textFieldValue;
                    SimpleDateFormat simpleDateFormat = userProfileFragment.mBirthdayFormatter;
                    Date date = new Date();
                    date.setTime(jLongValue);
                    Unit unit = Unit.INSTANCE;
                    textInputEditText.setText(simpleDateFormat.format(date), TextView.BufferType.EDITABLE);
                }
                TextInputEditText textFieldValue3 = viewUserProfileTextFieldBinding3.textFieldValue;
                Intrinsics.checkNotNullExpressionValue(textFieldValue3, "textFieldValue");
                UtilsKt.lockEdit(textFieldValue3);
                viewUserProfileTextFieldBinding3.textFieldValue.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.user.UserProfileFragment$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.showBirthdayDatePicker();
                    }
                });
                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding4 = fragmentUserProfileBinding.fieldNickname;
                viewUserProfileTextFieldBinding4.textFieldLabel.setText(userProfileFragment.getString(R.string.user_profile_nickname_label));
                viewUserProfileTextFieldBinding4.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_name, 0, 0, 0);
                viewUserProfileTextFieldBinding4.textFieldValue.setInputType(16384);
                viewUserProfileTextFieldBinding4.textFieldValue.setText(currentUser.getNickname(), TextView.BufferType.EDITABLE);
                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding5 = fragmentUserProfileBinding.fieldMail;
                viewUserProfileTextFieldBinding5.textFieldLabel.setText(userProfileFragment.getString(R.string.user_profile_email_label));
                viewUserProfileTextFieldBinding5.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_email, 0, 0, 0);
                viewUserProfileTextFieldBinding5.textFieldValue.setInputType(32);
                viewUserProfileTextFieldBinding5.textFieldValue.setText(currentUser.getEmail(), TextView.BufferType.EDITABLE);
                TextInputEditText textFieldValue4 = viewUserProfileTextFieldBinding5.textFieldValue;
                Intrinsics.checkNotNullExpressionValue(textFieldValue4, "textFieldValue");
                UtilsKt.lockEdit(textFieldValue4);
                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding6 = fragmentUserProfileBinding.fieldCountry;
                viewUserProfileTextFieldBinding6.textFieldLabel.setText(userProfileFragment.getString(R.string.user_profile_country_label));
                viewUserProfileTextFieldBinding6.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_nation, 0, 0, 0);
                viewUserProfileTextFieldBinding6.textFieldValue.setInputType(8192);
                TextInputEditText textInputEditText2 = viewUserProfileTextFieldBinding6.textFieldValue;
                XRLocaleUtils xRLocaleUtils = XRLocaleUtils.INSTANCE;
                Context contextRequireContext = userProfileFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                textInputEditText2.setText(xRLocaleUtils.getCountryNameFromCountryCode(contextRequireContext, currentUser.getCountryCode()), TextView.BufferType.EDITABLE);
                TextInputEditText textFieldValue5 = viewUserProfileTextFieldBinding6.textFieldValue;
                Intrinsics.checkNotNullExpressionValue(textFieldValue5, "textFieldValue");
                UtilsKt.lockEdit(textFieldValue5);
                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding7 = fragmentUserProfileBinding.fieldZipcode;
                viewUserProfileTextFieldBinding7.textFieldLabel.setText(userProfileFragment.getString(R.string.user_profile_zip_code_label));
                viewUserProfileTextFieldBinding7.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_nation, 0, 0, 0);
                viewUserProfileTextFieldBinding7.textFieldValue.setInputType(2);
                viewUserProfileTextFieldBinding7.textFieldValue.setText(currentUser.getZipCode(), TextView.BufferType.EDITABLE);
                String zipCode = currentUser.getZipCode();
                if (zipCode != null && zipCode.length() != 0) {
                    TextInputEditText textFieldValue6 = viewUserProfileTextFieldBinding7.textFieldValue;
                    Intrinsics.checkNotNullExpressionValue(textFieldValue6, "textFieldValue");
                    UtilsKt.lockEdit(textFieldValue6);
                }
                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding8 = fragmentUserProfileBinding.fieldPhone;
                viewUserProfileTextFieldBinding8.textFieldLabel.setText(userProfileFragment.getString(R.string.user_profile_phone_label));
                viewUserProfileTextFieldBinding8.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_phone, 0, 0, 0);
                viewUserProfileTextFieldBinding8.textFieldValue.setInputType(3);
                viewUserProfileTextFieldBinding8.textFieldValue.setText(currentUser.getPhoneNumber(), TextView.BufferType.EDITABLE);
                ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding9 = fragmentUserProfileBinding.fieldDrivingLicense;
                viewUserProfileTextFieldBinding9.textFieldLabel.setText(userProfileFragment.getString(R.string.user_profile_driving_license_label));
                viewUserProfileTextFieldBinding9.textFieldLabel.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_license, 0, 0, 0);
                viewUserProfileTextFieldBinding9.textFieldValue.setInputType(4096);
                viewUserProfileTextFieldBinding9.textFieldValue.setText(currentUser.getDriverLicense(), TextView.BufferType.EDITABLE);
                boolean zIsChineseUser = DataManager.INSTANCE.isChineseUser();
                FormSwitchBinding formSwitchBinding = fragmentUserProfileBinding.fieldMarketingAgreement;
                LinearLayout root = formSwitchBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                root.setVisibility(zIsChineseUser ? 0 : 8);
                formSwitchBinding.formSwitchLabel.setText(userProfileFragment.getText(R.string.user_profile_marketing_agreementlabel));
                formSwitchBinding.formSwitchSwitch.setChecked(currentUser.getHasMarketingConsent());
                TextView textView = fragmentUserProfileBinding.userProfileManagePreferences;
                Intrinsics.checkNotNull(textView);
                textView.setVisibility(zIsChineseUser ? 8 : 0);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.user.UserProfileFragment$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UserProfileFragment.setupLayout$lambda$0$0$0$10$0(this.f$0, view);
                    }
                });
            }
            fragmentUserProfileBinding.userProfileSaveButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.user.UserProfileFragment$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserProfileFragment.setupLayout$lambda$0$0$1(this.f$0, view);
                }
            });
            fragmentUserProfileBinding.userProfilePhoto.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.user.UserProfileFragment$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.actionUpdateUserPhoto();
                }
            });
            fragmentUserProfileBinding.userProfilePhotoUpdateButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.user.UserProfileFragment$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.actionUpdateUserPhoto();
                }
            });
            fragmentUserProfileBinding.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.user.UserProfileFragment$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserProfileFragment.setupLayout$lambda$0$0$4(this.f$0, view);
                }
            });
            fragmentUserProfileBinding.imvProfileTrash.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.user.UserProfileFragment$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserProfileFragment.setupLayout$lambda$0$0$5(this.f$0, view);
                }
            });
            File userProfilePhotoFile = DataManager.INSTANCE.getUserProfilePhotoFile(DataManager.INSTANCE.getCurrentUser());
            if (userProfilePhotoFile != null) {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(userProfilePhotoFile.getAbsolutePath());
                int iCoerceAtMost = RangesKt.coerceAtMost(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight());
                Bitmap bitmapExtractThumbnail = ThumbnailUtils.extractThumbnail(bitmapDecodeFile, iCoerceAtMost, iCoerceAtMost);
                ImageView imageView = fragmentUserProfileBinding.userProfilePhoto;
                XRImageUtils xRImageUtils = XRImageUtils.INSTANCE;
                Context contextRequireContext2 = userProfileFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                Intrinsics.checkNotNull(bitmapExtractThumbnail);
                imageView.setImageDrawable(xRImageUtils.createRoundedDrawable(contextRequireContext2, bitmapExtractThumbnail));
                ImageView imageView2 = fragmentUserProfileBinding.userProfilePhotoBackground;
                XRImageUtils xRImageUtils2 = XRImageUtils.INSTANCE;
                Context contextRequireContext3 = userProfileFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                Intrinsics.checkNotNull(bitmapDecodeFile);
                imageView2.setImageBitmap(xRImageUtils2.blur(contextRequireContext3, bitmapDecodeFile, 0.25f, 25.0f));
                fragmentUserProfileBinding.userProfileAddPhotoLabel.setVisibility(8);
                return;
            }
            fragmentUserProfileBinding.userProfilePhoto.setImageResource(R.drawable.bg_user_profile_photo_placeholder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLayout$lambda$0$0$0$10$0(UserProfileFragment userProfileFragment, View view) {
        String string = Uri.parse(BuildConfig.PREFERENCE_CENTER_URL).buildUpon().appendQueryParameter("lang", Locale.getDefault().getLanguage()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = userProfileFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLayout$lambda$0$0$1(UserProfileFragment userProfileFragment, View view) {
        if (!DataManager.INSTANCE.isChineseUser()) {
            userProfileFragment.actionSaveProfile();
        } else {
            userProfileFragment.actionSaveChineseProfile();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLayout$lambda$0$0$4(UserProfileFragment userProfileFragment, View view) {
        userProfileFragment.getParentFragmentManager().popBackStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLayout$lambda$0$0$5(UserProfileFragment userProfileFragment, View view) {
        FragmentActivity activity = userProfileFragment.getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            ActivityExtensionKt.replaceFragment$default(appCompatActivity, R.id.home_content, DeleteAccountFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, true, 124, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBirthdayDatePicker() {
        XRDatePicker xRDatePicker = XRDatePicker.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        XRDatePicker.openDatePicker$default(xRDatePicker, contextRequireContext, new Function1() { // from class: com.piaggio.bike.ui.user.UserProfileFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserProfileFragment.showBirthdayDatePicker$lambda$0(this.f$0, (Calendar) obj);
            }
        }, null, Long.valueOf(System.currentTimeMillis() - ((long) 1000)), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showBirthdayDatePicker$lambda$0(UserProfileFragment userProfileFragment, Calendar calendar) {
        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding;
        TextInputEditText textInputEditText;
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        userProfileFragment.mBirthday = Long.valueOf(calendar.getTime().getTime());
        FragmentUserProfileBinding fragmentUserProfileBinding = userProfileFragment.binding;
        if (fragmentUserProfileBinding != null && (viewUserProfileTextFieldBinding = fragmentUserProfileBinding.fieldBirthday) != null && (textInputEditText = viewUserProfileTextFieldBinding.textFieldValue) != null) {
            textInputEditText.setText(userProfileFragment.mBirthdayFormatter.format(calendar.getTime()), TextView.BufferType.EDITABLE);
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // com.piaggio.bike.base.BaseFragment
    public void internalReload() {
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = appCompatActivity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commit();
            FragmentTransaction fragmentTransactionBeginTransaction2 = appCompatActivity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction2.add(R.id.home_content, INSTANCE.newInstance());
            fragmentTransactionBeginTransaction2.commit();
        }
    }

    private final void actionSaveProfile() {
        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding;
        TextInputEditText textInputEditText;
        FragmentUserProfileBinding fragmentUserProfileBinding = this.binding;
        String strValueOf = String.valueOf((fragmentUserProfileBinding == null || (viewUserProfileTextFieldBinding = fragmentUserProfileBinding.fieldPhone) == null || (textInputEditText = viewUserProfileTextFieldBinding.textFieldValue) == null) ? null : textInputEditText.getText());
        if (strValueOf.length() > 0 && !StringExtensionsKt.isPhoneNumberValid(strValueOf)) {
            BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
            onValidationError();
            return;
        }
        showWaitDialog();
        GigyaManager.GigyaUser gigyaUser = new GigyaManager.GigyaUser();
        FragmentUserProfileBinding fragmentUserProfileBinding2 = this.binding;
        if (fragmentUserProfileBinding2 != null) {
            gigyaUser.setFirstname(String.valueOf(fragmentUserProfileBinding2.fieldName.textFieldValue.getText()));
            gigyaUser.setLastname(String.valueOf(fragmentUserProfileBinding2.fieldSurname.textFieldValue.getText()));
            gigyaUser.setBirthDay(this.mBirthday);
            gigyaUser.setNickName(String.valueOf(fragmentUserProfileBinding2.fieldNickname.textFieldValue.getText()));
            gigyaUser.setCountryCode(this.mCountryCode);
            gigyaUser.setPhoneNumber(String.valueOf(fragmentUserProfileBinding2.fieldPhone.textFieldValue.getText()));
            gigyaUser.setZipCode(String.valueOf(fragmentUserProfileBinding2.fieldZipcode.textFieldValue.getText()));
            gigyaUser.setDrivingLicense(String.valueOf(fragmentUserProfileBinding2.fieldDrivingLicense.textFieldValue.getText()));
            gigyaUser.setPrivacyPolicyChecked(true);
        }
        AuthenticationManager.INSTANCE.updateUserProfile(gigyaUser, this.mUserPhotoUri, new GigyaManager.OnUserAccountUpdateResult() { // from class: com.piaggio.bike.ui.user.UserProfileFragment.actionSaveProfile.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountUpdateResult
            public void onSuccess() {
                UserProfileFragment.this.dismissWaitDialog(150L);
                UserProfileFragment.this.onUpdateSuccess();
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountUpdateResult
            public void onError() {
                UserProfileFragment.this.dismissWaitDialog(150L);
                UserProfileFragment.this.onUpdatedError();
            }
        });
    }

    private final void actionSaveChineseProfile() {
        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding;
        TextInputEditText textInputEditText;
        FragmentUserProfileBinding fragmentUserProfileBinding = this.binding;
        String strValueOf = String.valueOf((fragmentUserProfileBinding == null || (viewUserProfileTextFieldBinding = fragmentUserProfileBinding.fieldPhone) == null || (textInputEditText = viewUserProfileTextFieldBinding.textFieldValue) == null) ? null : textInputEditText.getText());
        if (strValueOf.length() > 0 && !StringExtensionsKt.isPhoneNumberValid(strValueOf)) {
            BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
            onValidationError();
            return;
        }
        FragmentUserProfileBinding fragmentUserProfileBinding2 = this.binding;
        if (fragmentUserProfileBinding2 != null) {
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            if (currentUser != null) {
                currentUser.setName(String.valueOf(fragmentUserProfileBinding2.fieldName.textFieldValue.getText()));
                currentUser.setLastName(String.valueOf(fragmentUserProfileBinding2.fieldSurname.textFieldValue.getText()));
                currentUser.setBirthday(this.mBirthday);
                currentUser.setNickname(String.valueOf(fragmentUserProfileBinding2.fieldNickname.textFieldValue.getText()));
                currentUser.setCountryCode(this.mCountryCode);
                currentUser.setZipCode(String.valueOf(fragmentUserProfileBinding2.fieldZipcode.textFieldValue.getText()));
                currentUser.setPhoneNumber(String.valueOf(fragmentUserProfileBinding2.fieldPhone.textFieldValue.getText()));
                currentUser.setDriverLicense(String.valueOf(fragmentUserProfileBinding2.fieldDrivingLicense.textFieldValue.getText()));
                currentUser.setHasMarketingConsent(fragmentUserProfileBinding2.fieldMarketingAgreement.formSwitchSwitch.isChecked());
                AuthenticationManager.INSTANCE.updateChineseUser(currentUser, this.mUserPhotoUri);
                onUpdateSuccess();
                return;
            }
            onUpdatedError();
        }
    }

    public final void showCountrySelectionDialog() {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(requireContext());
        materialAlertDialogBuilder.setTitle(R.string.user_profile_select_country_title_dialog);
        final ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.view_dialog_list_item);
        arrayAdapter.addAll(DataManager.INSTANCE.getCountryListFromDevice());
        materialAlertDialogBuilder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.user.UserProfileFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        materialAlertDialogBuilder.setAdapter((ListAdapter) arrayAdapter, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.user.UserProfileFragment$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                UserProfileFragment.showCountrySelectionDialog$lambda$1(arrayAdapter, this, dialogInterface, i);
            }
        });
        materialAlertDialogBuilder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCountrySelectionDialog$lambda$1(ArrayAdapter arrayAdapter, UserProfileFragment userProfileFragment, DialogInterface dialogInterface, int i) {
        ViewUserProfileTextFieldBinding viewUserProfileTextFieldBinding;
        TextInputEditText textInputEditText;
        Country country = (Country) arrayAdapter.getItem(i);
        if (country != null) {
            userProfileFragment.mCountryCode = country.getCode();
            FragmentUserProfileBinding fragmentUserProfileBinding = userProfileFragment.binding;
            if (fragmentUserProfileBinding == null || (viewUserProfileTextFieldBinding = fragmentUserProfileBinding.fieldCountry) == null || (textInputEditText = viewUserProfileTextFieldBinding.textFieldValue) == null) {
                return;
            }
            textInputEditText.setText(country.getName(), TextView.BufferType.EDITABLE);
        }
    }

    public final void onUpdateSuccess() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.dialog_title_info);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.user_profile_update_success_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        showCustomDialog(dialogSettings);
    }

    public final void onUpdatedError() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.ERROR);
        String string = getString(R.string.dialog_title_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.user_profile_update_error_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        showCustomDialog(dialogSettings);
    }

    public final void onValidationError() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.ERROR);
        String string = getString(R.string.dialog_title_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.sos_add_contact_error_invalid_phone);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: compiled from: UserProfileFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/user/UserProfileFragment$PickerListener;", "Lcom/appdoit/utils/imagepicker/OnImagePickedListener;", "<init>", "(Lcom/piaggio/bike/ui/user/UserProfileFragment;)V", "onImagePicked", "", "imageUri", "Landroid/net/Uri;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class PickerListener implements OnImagePickedListener {
        public PickerListener() {
        }

        @Override // com.appdoit.utils.imagepicker.OnImagePickedListener
        public void onImagePicked(Uri imageUri) {
            Intrinsics.checkNotNullParameter(imageUri, "imageUri");
            UserProfileFragment.this.mUserPhotoUri = imageUri;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain(), null, new UserProfileFragment$PickerListener$onImagePicked$1(UserProfileFragment.this, imageUri, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void actionUpdateUserPhoto() {
        ImagePicker imagePicker = new ImagePicker(this, new PickerListener());
        imagePicker.choosePicture(true);
        this.mImagePicker = imagePicker;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.user.UserProfileFragment$onPhotoPicked$2, reason: invalid class name */
    /* JADX INFO: compiled from: UserProfileFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.user.UserProfileFragment$onPhotoPicked$2", f = "UserProfileFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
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
            return UserProfileFragment.this.new AnonymousClass2(this.$imageUri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ImageView imageView;
            ImageView imageView2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            XRImageUtils xRImageUtils = XRImageUtils.INSTANCE;
            Context contextRequireContext = UserProfileFragment.this.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Uri uri = this.$imageUri;
            FragmentUserProfileBinding fragmentUserProfileBinding = UserProfileFragment.this.binding;
            Integer numBoxInt = null;
            Integer numBoxInt2 = (fragmentUserProfileBinding == null || (imageView2 = fragmentUserProfileBinding.userProfilePhoto) == null) ? null : Boxing.boxInt(imageView2.getWidth());
            FragmentUserProfileBinding fragmentUserProfileBinding2 = UserProfileFragment.this.binding;
            if (fragmentUserProfileBinding2 != null && (imageView = fragmentUserProfileBinding2.userProfilePhoto) != null) {
                numBoxInt = Boxing.boxInt(imageView.getHeight());
            }
            Bitmap bitmapCreateBitmapFromUri = xRImageUtils.createBitmapFromUri(contextRequireContext, uri, numBoxInt2, numBoxInt);
            int iMin = Math.min(bitmapCreateBitmapFromUri.getWidth(), bitmapCreateBitmapFromUri.getHeight());
            ThumbnailUtils.extractThumbnail(bitmapCreateBitmapFromUri, iMin, iMin);
            return bitmapCreateBitmapFromUri;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onPhotoPicked(Uri uri, Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(CoroutineScopeKt.MainScope().getCoroutineContext().plus(Dispatchers.getDefault()), new AnonymousClass2(uri, null), continuation);
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        ImagePicker imagePicker = this.mImagePicker;
        if (imagePicker != null) {
            imagePicker.handleActivityResult(resultCode, requestCode, data);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        ImagePicker imagePicker = this.mImagePicker;
        if (imagePicker != null) {
            imagePicker.handlePermission(requestCode, grantResults);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAppStatusChange(AppStatusEvent appStatusEvent) {
        Intrinsics.checkNotNullParameter(appStatusEvent, "appStatusEvent");
        reloadView();
    }
}
