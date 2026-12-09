package com.piaggio.bike.ui.reminder.list;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appdoit.utils.R;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.databinding.FragmentReminderListBinding;
import com.piaggio.bike.ui.reminder.adapters.BaseItem;
import com.piaggio.bike.ui.reminder.adapters.Header;
import com.piaggio.bike.ui.reminder.adapters.Item;
import com.piaggio.bike.ui.reminder.adapters.ItemEmpty;
import com.piaggio.bike.ui.reminder.adapters.ItemLock;
import com.piaggio.bike.ui.reminder.list.adapter.ReminderAdapter;
import com.piaggio.bike.utils.itemdecoration.InsetDividerDecoration;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ReminderListFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000201B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0010H\u0016J\u0018\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016JI\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020(2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*H\u0000¢\u0006\u0002\b/R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/piaggio/bike/ui/reminder/list/ReminderListFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentReminderListBinding;", "<init>", "()V", "mListener", "Lcom/piaggio/bike/ui/reminder/list/ReminderListFragment$Listener;", "getMListener$app_motoguzziRelease", "()Lcom/piaggio/bike/ui/reminder/list/ReminderListFragment$Listener;", "setMListener$app_motoguzziRelease", "(Lcom/piaggio/bike/ui/reminder/list/ReminderListFragment$Listener;)V", "presenter", "Lcom/piaggio/bike/ui/reminder/list/ReminderListPresenter;", "reminderAdapter", "Lcom/piaggio/bike/ui/reminder/list/adapter/ReminderAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "onDestroyView", "onAttach", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onDetach", "onCreateOptionsMenu", "menu", "Landroid/view/Menu;", "inflater", "Landroid/view/MenuInflater;", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "updateList", "nextRemindersHeader", "Lcom/piaggio/bike/ui/reminder/adapters/Header;", "nextRemindersEmpty", "Lcom/piaggio/bike/ui/reminder/adapters/ItemEmpty;", "nextReminders", "", "Lcom/piaggio/bike/ui/reminder/adapters/BaseItem;", "expiredRemindersHeader", "expiredRemindersEmpty", "expiredReminders", "updateList$app_motoguzziRelease", "Listener", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReminderListFragment extends BaseViewBindingFragment<FragmentReminderListBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Listener mListener;
    private ReminderListPresenter presenter;
    private ReminderAdapter reminderAdapter;

    /* JADX INFO: compiled from: ReminderListFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/reminder/list/ReminderListFragment$Listener;", "", "onNewReminderClick", "", "onReminderClick", "reminder", "Lcom/piaggio/bike/database/entities/Reminder;", "onServiceReminderClick", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onNewReminderClick();

        void onReminderClick(Reminder reminder);

        void onServiceReminderClick();
    }

    @JvmStatic
    public static final ReminderListFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.reminder.list.ReminderListFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReminderListFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentReminderListBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentReminderListBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentReminderListBinding;", 0);
        }

        public final FragmentReminderListBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentReminderListBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentReminderListBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public ReminderListFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: ReminderListFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/reminder/list/ReminderListFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/reminder/list/ReminderListFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ReminderListFragment newInstance() {
            return new ReminderListFragment();
        }
    }

    /* JADX INFO: renamed from: getMListener$app_motoguzziRelease, reason: from getter */
    public final Listener getMListener() {
        return this.mListener;
    }

    public final void setMListener$app_motoguzziRelease(Listener listener) {
        this.mListener = listener;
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
        this.presenter = new ReminderListPresenter(this);
        RecyclerView recyclerView = getViewBinding().reminderRecyclerView;
        ReminderAdapter reminderAdapter = new ReminderAdapter(new Function1() { // from class: com.piaggio.bike.ui.reminder.list.ReminderListFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReminderListFragment.onViewCreated$lambda$0$0(this.f$0, (BaseItem) obj);
            }
        });
        this.reminderAdapter = reminderAdapter;
        recyclerView.setAdapter(reminderAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.addItemDecoration(new InsetDividerDecoration(recyclerView.getContext().getResources().getDimensionPixelSize(R.dimen.dimen1dp), Color.parseColor("#EEEEEE"), recyclerView.getContext().getResources().getDimensionPixelSize(R.dimen.dimen16dp), 0, 0, 24, null));
        ReminderListPresenter reminderListPresenter = this.presenter;
        if (reminderListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            reminderListPresenter = null;
        }
        reminderListPresenter.start();
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "reminders");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$0(ReminderListFragment reminderListFragment, BaseItem it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ReminderListPresenter reminderListPresenter = null;
        if (it2 instanceof Item) {
            ReminderListPresenter reminderListPresenter2 = reminderListFragment.presenter;
            if (reminderListPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                reminderListPresenter = reminderListPresenter2;
            }
            reminderListPresenter.onReminderClick(((Item) it2).getReminder());
        } else if ((it2 instanceof ItemLock) && ((ItemLock) it2).getExpired()) {
            ReminderListPresenter reminderListPresenter3 = reminderListFragment.presenter;
            if (reminderListPresenter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                reminderListPresenter = reminderListPresenter3;
            }
            reminderListPresenter.onServiceReminderClick();
        }
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ReminderListPresenter reminderListPresenter = this.presenter;
        if (reminderListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            reminderListPresenter = null;
        }
        reminderListPresenter.stop();
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mListener = context instanceof Listener ? (Listener) context : null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.mListener = null;
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(com.piaggio.bike.R.menu.fragment_reminder_list_menu, menu);
        MenuItem menuItemFindItem = menu.findItem(com.piaggio.bike.R.id.actionNew);
        if (menuItemFindItem != null) {
            ReminderListPresenter reminderListPresenter = this.presenter;
            if (reminderListPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                reminderListPresenter = null;
            }
            menuItemFindItem.setVisible(!reminderListPresenter.vehiclesNotExist());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == com.piaggio.bike.R.id.actionNew) {
            ReminderListPresenter reminderListPresenter = this.presenter;
            if (reminderListPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                reminderListPresenter = null;
            }
            reminderListPresenter.onNewReminderClick();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public final void updateList$app_motoguzziRelease(Header nextRemindersHeader, ItemEmpty nextRemindersEmpty, List<? extends BaseItem> nextReminders, Header expiredRemindersHeader, ItemEmpty expiredRemindersEmpty, List<? extends BaseItem> expiredReminders) {
        Intrinsics.checkNotNullParameter(nextRemindersHeader, "nextRemindersHeader");
        Intrinsics.checkNotNullParameter(nextRemindersEmpty, "nextRemindersEmpty");
        Intrinsics.checkNotNullParameter(nextReminders, "nextReminders");
        Intrinsics.checkNotNullParameter(expiredRemindersHeader, "expiredRemindersHeader");
        Intrinsics.checkNotNullParameter(expiredRemindersEmpty, "expiredRemindersEmpty");
        Intrinsics.checkNotNullParameter(expiredReminders, "expiredReminders");
        ArrayList arrayList = new ArrayList();
        arrayList.add(nextRemindersHeader);
        if (nextReminders.isEmpty()) {
            arrayList.add(nextRemindersEmpty);
        } else {
            arrayList.addAll(nextReminders);
        }
        arrayList.add(expiredRemindersHeader);
        if (expiredReminders.isEmpty()) {
            arrayList.add(expiredRemindersEmpty);
        } else {
            arrayList.addAll(expiredReminders);
        }
        ReminderListPresenter reminderListPresenter = this.presenter;
        if (reminderListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            reminderListPresenter = null;
        }
        if (reminderListPresenter.vehiclesNotExist()) {
            getViewBinding().containerNoContent.getRoot().setVisibility(0);
            getViewBinding().containerNoContent.emptyStateTitle.setText(com.piaggio.bike.R.string.reminder_no_vehicles_title);
            getViewBinding().containerNoContent.emptyStateDescription.setText(com.piaggio.bike.R.string.reminder_no_vehicles_description);
            getViewBinding().reminderRecyclerView.setVisibility(8);
            return;
        }
        if (nextReminders.isEmpty() && expiredReminders.isEmpty()) {
            getViewBinding().containerNoContent.getRoot().setVisibility(0);
            getViewBinding().containerNoContent.emptyStateTitle.setText(com.piaggio.bike.R.string.reminder_list_no_content_label);
            getViewBinding().containerNoContent.emptyStateDescription.setText(com.piaggio.bike.R.string.reminder_list_no_content_description);
            getViewBinding().reminderRecyclerView.setVisibility(8);
            return;
        }
        getViewBinding().containerNoContent.getRoot().setVisibility(8);
        getViewBinding().reminderRecyclerView.setVisibility(0);
        ReminderAdapter reminderAdapter = this.reminderAdapter;
        if (reminderAdapter != null) {
            reminderAdapter.updateData(arrayList);
        }
    }
}
