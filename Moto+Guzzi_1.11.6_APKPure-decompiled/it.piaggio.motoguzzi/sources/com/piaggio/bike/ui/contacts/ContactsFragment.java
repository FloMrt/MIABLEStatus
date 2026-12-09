package com.piaggio.bike.ui.contacts;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.appdoit.utils.intent.IntentUtils;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.entities.Contacts;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.databinding.FragmentContactsBinding;
import com.piaggio.bike.databinding.IncludeContactsItemBinding;
import com.piaggio.bike.ui.commons.WebViewActivity;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactsFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0002¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/ui/contacts/ContactsFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentContactsBinding;", "<init>", "()V", "onViewCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "showRoadAssistancePhoneNumbers", "contacts", "Lcom/piaggio/bike/data/entities/Contacts;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ContactsFragment extends BaseViewBindingFragment<FragmentContactsBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final ContactsFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.contacts.ContactsFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: ContactsFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentContactsBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentContactsBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentContactsBinding;", 0);
        }

        public final FragmentContactsBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentContactsBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentContactsBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public ContactsFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: ContactsFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/contacts/ContactsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/contacts/ContactsFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ContactsFragment newInstance() {
            return new ContactsFragment();
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String code;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final Contacts contacts = DataManager.INSTANCE.getContacts();
        Country country = DataManager.INSTANCE.getCountry();
        if (country == null) {
            code = "";
        } else {
            code = Intrinsics.areEqual(country.getCode(), "00") ? "other" : country.getCode();
            if (code == null) {
                code = "";
            }
        }
        XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String stringResourceByName = xRResourcesUtils.getStringResourceByName(contextRequireContext, code, "");
        if (stringResourceByName.length() == 0) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = code.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            stringResourceByName = new Locale("", upperCase).getDisplayCountry();
        }
        String str = stringResourceByName;
        IncludeContactsItemBinding includeContactsItemBinding = getViewBinding().contactsItemCallUs;
        final String customerServicePhoneNumber = contacts.getCustomerServicePhoneNumber();
        if (customerServicePhoneNumber != null) {
            includeContactsItemBinding.contactsItemTitle.setText(getString(R.string.contact_us_call_title));
            includeContactsItemBinding.contactsItemSubitle.setText(customerServicePhoneNumber + " (" + str + Constants.CLOSER);
            includeContactsItemBinding.contactsItemIcon.setImageResource(R.drawable.ic_call);
            includeContactsItemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.contacts.ContactsFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ContactsFragment.onViewCreated$lambda$2$0$0(this.f$0, customerServicePhoneNumber, view2);
                }
            });
        } else {
            includeContactsItemBinding.getRoot().setVisibility(8);
        }
        IncludeContactsItemBinding includeContactsItemBinding2 = getViewBinding().contactsItemWriteUs;
        TextView textView = includeContactsItemBinding2.contactsItemTitle;
        String string = getString(R.string.contact_us_write_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{getString(R.string.brand)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText(str2);
        includeContactsItemBinding2.contactsItemSubitle.setText(getString(R.string.contact_us_write_subtitle));
        includeContactsItemBinding2.contactsItemIcon.setImageResource(R.drawable.ic_mail);
        includeContactsItemBinding2.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.contacts.ContactsFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ContactsFragment.onViewCreated$lambda$3$0(this.f$0, contacts, view2);
            }
        });
        IncludeContactsItemBinding includeContactsItemBinding3 = getViewBinding().contactsItemRoadAssistance;
        if (contacts.getRoadAssistancePhoneNumber() != null || contacts.getRoadAssistanceAbroadPhoneNumber() != null) {
            includeContactsItemBinding3.contactsItemTitle.setText(getString(R.string.contact_us_road_assistance_title));
            String string2 = contacts.getRoadAssistancePhoneNumber() != null ? getString(R.string.contact_us_road_assistance_from, str, contacts.getRoadAssistancePhoneNumber()) : null;
            String string3 = contacts.getRoadAssistanceAbroadPhoneNumber() != null ? getString(R.string.contact_us_road_assistance_from_abroad, contacts.getRoadAssistanceAbroadPhoneNumber()) : null;
            TextView textView2 = includeContactsItemBinding3.contactsItemSubitle;
            if (string2 == null) {
                string2 = "";
            }
            textView2.setText(string2 + "\n" + (string3 != null ? string3 : ""));
            includeContactsItemBinding3.contactsItemIcon.setImageResource(R.drawable.ic_road_assistance);
            includeContactsItemBinding3.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.contacts.ContactsFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f$0.showRoadAssistancePhoneNumbers(contacts);
                }
            });
        } else {
            includeContactsItemBinding3.getRoot().setVisibility(8);
        }
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "contacts");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2$0$0(ContactsFragment contactsFragment, String str, View view) {
        IntentUtils intentUtils = IntentUtils.INSTANCE;
        Context contextRequireContext = contactsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        intentUtils.dialPhoneNumber(contextRequireContext, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3$0(ContactsFragment contactsFragment, Contacts contacts, View view) {
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = contactsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext, contacts.getContactsUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showRoadAssistancePhoneNumbers(Contacts contacts) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(requireContext());
        materialAlertDialogBuilder.setTitle((CharSequence) getString(R.string.contact_us_road_assitence_select_number_dialog));
        final ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.view_dialog_list_item);
        ArrayList arrayList = new ArrayList();
        String roadAssistancePhoneNumber = contacts.getRoadAssistancePhoneNumber();
        if (roadAssistancePhoneNumber != null) {
            arrayList.add(roadAssistancePhoneNumber);
        }
        String roadAssistanceAbroadPhoneNumber = contacts.getRoadAssistanceAbroadPhoneNumber();
        if (roadAssistanceAbroadPhoneNumber != null) {
            arrayList.add(roadAssistanceAbroadPhoneNumber);
        }
        arrayAdapter.addAll(arrayList);
        materialAlertDialogBuilder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.contacts.ContactsFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        materialAlertDialogBuilder.setAdapter((ListAdapter) arrayAdapter, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.contacts.ContactsFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ContactsFragment.showRoadAssistancePhoneNumbers$lambda$3(arrayAdapter, this, dialogInterface, i);
            }
        });
        materialAlertDialogBuilder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRoadAssistancePhoneNumbers$lambda$3(ArrayAdapter arrayAdapter, ContactsFragment contactsFragment, DialogInterface dialogInterface, int i) {
        String str = (String) arrayAdapter.getItem(i);
        if (str != null) {
            IntentUtils intentUtils = IntentUtils.INSTANCE;
            Context contextRequireContext = contactsFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            intentUtils.dialPhoneNumber(contextRequireContext, str);
        }
    }
}
