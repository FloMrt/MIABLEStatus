package com.piaggio.bike.ui.reminder.detail;

import android.app.AlarmManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appdoit.utils.UtilsKt;
import com.appdoit.utils.date.XRDatePicker;
import com.appdoit.utils.date.XRTimePicker;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.ServerProtocol;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.notification.AppAlarmManager;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.FragmentReminderDetailBinding;
import java.io.Serializable;
import java.util.Calendar;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ReminderDetailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005;<=>?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u0014H\u0002J\u0018\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0017J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0017J\u0015\u0010'\u001a\u00020\u00142\b\u0010(\u001a\u0004\u0018\u00010$¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020\u00142\b\u0010+\u001a\u0004\u0018\u00010,J\u0010\u0010-\u001a\u00020\u00142\b\u0010.\u001a\u0004\u0018\u00010,J\u0010\u0010/\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010,J\u0010\u00101\u001a\u00020\u00142\b\u00102\u001a\u0004\u0018\u00010,J\u0015\u00103\u001a\u00020\u00142\b\u00104\u001a\u0004\u0018\u000105¢\u0006\u0002\u00106J\b\u00107\u001a\u00020\u0014H\u0002J\b\u00108\u001a\u00020\u0014H\u0002J\b\u00109\u001a\u00020\u0014H\u0016J\b\u0010:\u001a\u00020\u0014H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006@"}, d2 = {"Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentReminderDetailBinding;", "<init>", "()V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Listener;", "getListener", "()Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Listener;", "setListener", "(Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Listener;)V", "mPresenter", "Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailPresenter;", "alarmManager", "Landroid/app/AlarmManager;", "getAlarmManager", "()Landroid/app/AlarmManager;", "alarmManager$delegate", "Lkotlin/Lazy;", "onAttach", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "setupLayout", "onCreateOptionsMenu", "menu", "Landroid/view/Menu;", "inflater", "Landroid/view/MenuInflater;", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "onUpdateDoneSwitch", "enabled", "(Ljava/lang/Boolean;)V", "onUpdateName", "name", "", "onUpdateNotes", "notes", "onUpdateDueDate", "dueDate", "onUpdateSelectedVehicleName", "vehicleName", "onUpdateReminderTypePosition", "reminderTypePosition", "", "(Ljava/lang/Integer;)V", "showDateTimePicker", "showVehicleSelectionDialog", "onDestroy", "onDetach", "Listener", "Companion", "ReminderTypeAdapter", "Item", "ItemOffsetDecoration", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReminderDetailFragment extends BaseViewBindingFragment<FragmentReminderDetailBinding> {
    private static final String ARG_REMINDER = "reminder";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: alarmManager$delegate, reason: from kotlin metadata */
    private final Lazy alarmManager;
    private Listener listener;
    private ReminderDetailPresenter mPresenter;

    /* JADX INFO: compiled from: ReminderDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Listener;", "", "onReminderSaved", "", "onReminderDeleted", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onReminderDeleted();

        void onReminderSaved();
    }

    @JvmStatic
    public static final ReminderDetailFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @JvmStatic
    public static final ReminderDetailFragment newInstance(Reminder reminder) {
        return INSTANCE.newInstance(reminder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onOptionsItemSelected$lambda$1(DialogInterface dialogInterface, int i) {
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReminderDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentReminderDetailBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentReminderDetailBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentReminderDetailBinding;", 0);
        }

        public final FragmentReminderDetailBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentReminderDetailBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentReminderDetailBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public ReminderDetailFragment() {
        super(AnonymousClass1.INSTANCE);
        this.alarmManager = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReminderDetailFragment.alarmManager_delegate$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: compiled from: ReminderDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Companion;", "", "<init>", "()V", "ARG_REMINDER", "", "newInstance", "Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment;", "reminder", "Lcom/piaggio/bike/database/entities/Reminder;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ReminderDetailFragment newInstance(Reminder reminder) {
            Intrinsics.checkNotNullParameter(reminder, "reminder");
            ReminderDetailFragment reminderDetailFragment = new ReminderDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("reminder", reminder);
            reminderDetailFragment.setArguments(bundle);
            return reminderDetailFragment;
        }

        @JvmStatic
        public final ReminderDetailFragment newInstance() {
            ReminderDetailFragment reminderDetailFragment = new ReminderDetailFragment();
            reminderDetailFragment.setArguments(new Bundle());
            return reminderDetailFragment;
        }
    }

    public final Listener getListener() {
        return this.listener;
    }

    public final void setListener(Listener listener) {
        this.listener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AlarmManager alarmManager_delegate$lambda$0(ReminderDetailFragment reminderDetailFragment) {
        Object systemService = reminderDetailFragment.requireContext().getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        return (AlarmManager) systemService;
    }

    private final AlarmManager getAlarmManager() {
        return (AlarmManager) this.alarmManager.getValue();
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
        setHasOptionsMenu(true);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ReminderDetailPresenter reminderDetailPresenter = new ReminderDetailPresenter(this);
        this.mPresenter = reminderDetailPresenter;
        Bundle arguments = getArguments();
        ReminderDetailPresenter reminderDetailPresenter2 = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("reminder") : null;
        reminderDetailPresenter.start(serializable instanceof Reminder ? (Reminder) serializable : null);
        setupLayout();
        ReminderDetailPresenter reminderDetailPresenter3 = this.mPresenter;
        if (reminderDetailPresenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        } else {
            reminderDetailPresenter2 = reminderDetailPresenter3;
        }
        reminderDetailPresenter2.updateView();
    }

    private final void setupLayout() {
        getViewBinding().reminderDetailTypeRecyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        RecyclerView recyclerView = getViewBinding().reminderDetailTypeRecyclerView;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        recyclerView.addItemDecoration(new ItemOffsetDecoration((int) UtilsKt.dpToPx(contextRequireContext, 6)));
        RecyclerView recyclerView2 = getViewBinding().reminderDetailTypeRecyclerView;
        ReminderDetailPresenter reminderDetailPresenter = this.mPresenter;
        if (reminderDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            reminderDetailPresenter = null;
        }
        recyclerView2.setAdapter(new ReminderTypeAdapter(this, reminderDetailPresenter.getReminderTypeList(), new Function2() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ReminderDetailFragment.setupLayout$lambda$0(this.f$0, (ReminderDetailFragment.Item) obj, ((Integer) obj2).intValue());
            }
        }));
        getViewBinding().reminderDetailDoneSwitch.formSwitchLabel.setText(getString(R.string.reminder_detail_switch_done));
        TextInputEditText textInputEditText = getViewBinding().reminderDetailDatetimeField;
        Intrinsics.checkNotNull(textInputEditText);
        com.appdoit.utils.view.UtilsKt.lockEdit(textInputEditText);
        textInputEditText.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showDateTimePicker();
            }
        });
        TextInputEditText textInputEditText2 = getViewBinding().reminderDetailVehicleField;
        Intrinsics.checkNotNull(textInputEditText2);
        com.appdoit.utils.view.UtilsKt.lockEdit(textInputEditText2);
        textInputEditText2.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showVehicleSelectionDialog();
            }
        });
        getViewBinding().reminderDetailSaveButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReminderDetailFragment.setupLayout$lambda$3(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupLayout$lambda$0(ReminderDetailFragment reminderDetailFragment, Item type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        ReminderDetailPresenter reminderDetailPresenter = reminderDetailFragment.mPresenter;
        if (reminderDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            reminderDetailPresenter = null;
        }
        reminderDetailPresenter.setMSelectedEventType(type.getType());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLayout$lambda$3(ReminderDetailFragment reminderDetailFragment, View view) {
        String string;
        AppAlarmManager.Companion companion = AppAlarmManager.INSTANCE;
        AlarmManager alarmManager = reminderDetailFragment.getAlarmManager();
        Context contextRequireContext = reminderDetailFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (companion.checkAlarmPermission(alarmManager, contextRequireContext)) {
            ReminderDetailPresenter reminderDetailPresenter = reminderDetailFragment.mPresenter;
            if (reminderDetailPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                reminderDetailPresenter = null;
            }
            String strValueOf = String.valueOf(reminderDetailFragment.getViewBinding().reminderDetailNameField.getText());
            boolean zIsChecked = reminderDetailFragment.getViewBinding().reminderDetailDoneSwitch.formSwitchSwitch.isChecked();
            Editable text = reminderDetailFragment.getViewBinding().reminderDetailNotesField.getText();
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            reminderDetailPresenter.actionSaveReminder(strValueOf, zIsChecked, string);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(R.menu.fragment_reminder_detail_menu, menu);
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R.id.actionDelete) {
            new MaterialAlertDialogBuilder(requireContext()).setTitle(R.string.reminder_detail_delete_alert_title).setMessage(R.string.reminder_detail_delete_alert_message).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$$ExternalSyntheticLambda7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ReminderDetailFragment.onOptionsItemSelected$lambda$0(this.f$0, dialogInterface, i);
                }
            }).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$$ExternalSyntheticLambda8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ReminderDetailFragment.onOptionsItemSelected$lambda$1(dialogInterface, i);
                }
            }).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onOptionsItemSelected$lambda$0(ReminderDetailFragment reminderDetailFragment, DialogInterface dialogInterface, int i) {
        ReminderDetailPresenter reminderDetailPresenter = reminderDetailFragment.mPresenter;
        if (reminderDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            reminderDetailPresenter = null;
        }
        reminderDetailPresenter.actionDeleteReminder();
    }

    public final void onUpdateDoneSwitch(Boolean enabled) {
        if (enabled != null) {
            getViewBinding().reminderDetailDoneSwitch.getRoot().setVisibility(0);
            getViewBinding().reminderDetailDoneSwitch.formSwitchSwitch.setChecked(enabled.booleanValue());
        } else {
            getViewBinding().reminderDetailDoneSwitch.getRoot().setVisibility(8);
        }
    }

    public final void onUpdateName(String name) {
        TextInputEditText textInputEditText = getViewBinding().reminderDetailNameField;
        if (name == null) {
            name = "";
        }
        textInputEditText.setText(name, TextView.BufferType.EDITABLE);
    }

    public final void onUpdateNotes(String notes) {
        TextInputEditText textInputEditText = getViewBinding().reminderDetailNotesField;
        if (notes == null) {
            notes = "";
        }
        textInputEditText.setText(notes, TextView.BufferType.EDITABLE);
    }

    public final void onUpdateDueDate(String dueDate) {
        TextInputEditText textInputEditText = getViewBinding().reminderDetailDatetimeField;
        if (dueDate == null) {
            dueDate = "";
        }
        textInputEditText.setText(dueDate, TextView.BufferType.EDITABLE);
    }

    public final void onUpdateSelectedVehicleName(String vehicleName) {
        TextInputEditText textInputEditText = getViewBinding().reminderDetailVehicleField;
        if (vehicleName == null) {
            vehicleName = "";
        }
        textInputEditText.setText(vehicleName, TextView.BufferType.EDITABLE);
    }

    public final void onUpdateReminderTypePosition(Integer reminderTypePosition) {
        RecyclerView.Adapter adapter = getViewBinding().reminderDetailTypeRecyclerView.getAdapter();
        ReminderTypeAdapter reminderTypeAdapter = adapter instanceof ReminderTypeAdapter ? (ReminderTypeAdapter) adapter : null;
        if (reminderTypeAdapter != null) {
            reminderTypeAdapter.setSelectedItem(reminderTypePosition != null ? reminderTypePosition.intValue() : -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDateTimePicker() {
        XRDatePicker xRDatePicker = XRDatePicker.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        XRDatePicker.openDatePicker$default(xRDatePicker, contextRequireContext, new Function1() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReminderDetailFragment.showDateTimePicker$lambda$0(this.f$0, (Calendar) obj);
            }
        }, Long.valueOf(System.currentTimeMillis()), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDateTimePicker$lambda$0(final ReminderDetailFragment reminderDetailFragment, final Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        XRTimePicker xRTimePicker = XRTimePicker.INSTANCE;
        Context contextRequireContext = reminderDetailFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        xRTimePicker.openTimePicker(contextRequireContext, new Function2() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ReminderDetailFragment.showDateTimePicker$lambda$0$0(calendar, reminderDetailFragment, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDateTimePicker$lambda$0$0(Calendar calendar, ReminderDetailFragment reminderDetailFragment, int i, int i2) {
        calendar.set(11, i);
        calendar.set(12, i2);
        calendar.set(13, 0);
        calendar.set(14, 0);
        ReminderDetailPresenter reminderDetailPresenter = reminderDetailFragment.mPresenter;
        if (reminderDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            reminderDetailPresenter = null;
        }
        reminderDetailPresenter.setMEventTime(Long.valueOf(calendar.getTimeInMillis()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showVehicleSelectionDialog() {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(requireContext());
        materialAlertDialogBuilder.setTitle(R.string.reminder_detail_select_vehicle_dialog_title);
        final ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.view_dialog_list_item);
        ReminderDetailPresenter reminderDetailPresenter = this.mPresenter;
        if (reminderDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            reminderDetailPresenter = null;
        }
        arrayAdapter.addAll(reminderDetailPresenter.getVehicleList());
        materialAlertDialogBuilder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        materialAlertDialogBuilder.setAdapter((ListAdapter) arrayAdapter, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$$ExternalSyntheticLambda10
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ReminderDetailFragment.showVehicleSelectionDialog$lambda$1(arrayAdapter, this, dialogInterface, i);
            }
        });
        materialAlertDialogBuilder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVehicleSelectionDialog$lambda$1(ArrayAdapter arrayAdapter, ReminderDetailFragment reminderDetailFragment, DialogInterface dialogInterface, int i) {
        Vehicle vehicle = (Vehicle) arrayAdapter.getItem(i);
        if (vehicle != null) {
            ReminderDetailPresenter reminderDetailPresenter = reminderDetailFragment.mPresenter;
            if (reminderDetailPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                reminderDetailPresenter = null;
            }
            reminderDetailPresenter.setMSelectedVehicle(vehicle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        ReminderDetailPresenter reminderDetailPresenter = this.mPresenter;
        if (reminderDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            reminderDetailPresenter = null;
        }
        reminderDetailPresenter.stop();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    /* JADX INFO: compiled from: ReminderDetailFragment.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u001dB3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0016J \u0010\u0015\u001a\u00020\n2\u000e\u0010\u0016\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0017\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\tH\u0016J\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\tJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\tH\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\"\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$ReminderTypeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$ReminderTypeAdapter$ItemHolder;", "Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment;", "data", "", "Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Item;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function2;", "", "", "<init>", "(Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment;[Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Item;Lkotlin/jvm/functions/Function2;)V", "[Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Item;", "mOnClickListener", "Landroid/view/View$OnClickListener;", "mSelectedItemPosition", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "getSelectedItem", "setSelectedItem", "getItemId", "", "ItemHolder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class ReminderTypeAdapter extends RecyclerView.Adapter<ItemHolder> {
        private final Item[] data;
        private final Function2<Item, Integer, Unit> listener;
        private final View.OnClickListener mOnClickListener;
        private int mSelectedItemPosition;
        final /* synthetic */ ReminderDetailFragment this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int position) {
            return position;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ReminderTypeAdapter(ReminderDetailFragment reminderDetailFragment, Item[] data, Function2<? super Item, ? super Integer, Unit> function2) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.this$0 = reminderDetailFragment;
            this.data = data;
            this.listener = function2;
            this.mSelectedItemPosition = -1;
            setHasStableIds(true);
            this.mOnClickListener = new View.OnClickListener() { // from class: com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment$ReminderTypeAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReminderDetailFragment.ReminderTypeAdapter._init_$lambda$0(this.f$0, view);
                }
            };
        }

        public /* synthetic */ ReminderTypeAdapter(ReminderDetailFragment reminderDetailFragment, Item[] itemArr, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(reminderDetailFragment, itemArr, (i & 2) != 0 ? null : function2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ReminderTypeAdapter reminderTypeAdapter, View view) {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            Integer num = (Integer) tag;
            int iIntValue = num.intValue();
            reminderTypeAdapter.setSelectedItem(iIntValue);
            Function2<Item, Integer, Unit> function2 = reminderTypeAdapter.listener;
            if (function2 != null) {
                function2.invoke(reminderTypeAdapter.data[iIntValue], num);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ItemHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new ItemHolder(this, new ReminderTypeView(context));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ItemHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.getIcon().setImageResource(this.data[position].getIconId());
            holder.getTitle().setText(this.data[position].getTitle());
            holder.getMView().setSelected(this.mSelectedItemPosition == position);
            View view = holder.itemView;
            view.setTag(Integer.valueOf(position));
            view.setOnClickListener(this.mOnClickListener);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.data.length;
        }

        public final Item getSelectedItem() {
            return (Item) ArraysKt.getOrNull(this.data, this.mSelectedItemPosition);
        }

        public final void setSelectedItem(int position) {
            if (position < 0) {
                return;
            }
            int i = this.mSelectedItemPosition;
            if (i != -1) {
                notifyItemChanged(i);
            }
            this.mSelectedItemPosition = position;
            notifyItemChanged(position);
        }

        /* JADX INFO: compiled from: ReminderDetailFragment.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$ReminderTypeAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "mView", "Lcom/piaggio/bike/ui/reminder/detail/ReminderTypeView;", "<init>", "(Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$ReminderTypeAdapter;Lcom/piaggio/bike/ui/reminder/detail/ReminderTypeView;)V", "getMView", "()Lcom/piaggio/bike/ui/reminder/detail/ReminderTypeView;", "icon", "Landroid/widget/ImageView;", "getIcon", "()Landroid/widget/ImageView;", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public final class ItemHolder extends RecyclerView.ViewHolder {
            private final ImageView icon;
            private final ReminderTypeView mView;
            final /* synthetic */ ReminderTypeAdapter this$0;
            private final TextView title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ItemHolder(ReminderTypeAdapter reminderTypeAdapter, ReminderTypeView mView) {
                super(mView);
                Intrinsics.checkNotNullParameter(mView, "mView");
                this.this$0 = reminderTypeAdapter;
                this.mView = mView;
                this.icon = mView.getIconView();
                this.title = mView.getTitleView();
            }

            public final ReminderTypeView getMView() {
                return this.mView;
            }

            public final ImageView getIcon() {
                return this.icon;
            }

            public final TextView getTitle() {
                return this.title;
            }
        }
    }

    /* JADX INFO: compiled from: ReminderDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Item;", "", "iconId", "", "title", "", "type", "Lcom/piaggio/bike/database/entities/Reminder$Type;", "<init>", "(ILjava/lang/String;Lcom/piaggio/bike/database/entities/Reminder$Type;)V", "getIconId", "()I", "getTitle", "()Ljava/lang/String;", "getType", "()Lcom/piaggio/bike/database/entities/Reminder$Type;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Item {
        private final int iconId;
        private final String title;
        private final Reminder.Type type;

        public Item(int i, String title, Reminder.Type type) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(type, "type");
            this.iconId = i;
            this.title = title;
            this.type = type;
        }

        public final int getIconId() {
            return this.iconId;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Reminder.Type getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: ReminderDetailFragment.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\tJ(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$ItemOffsetDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "mItemOffset", "", "<init>", "(Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment;I)V", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "itemOffsetId", "(Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment;Landroid/content/Context;I)V", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", ServerProtocol.DIALOG_PARAM_STATE, "Landroidx/recyclerview/widget/RecyclerView$State;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class ItemOffsetDecoration extends RecyclerView.ItemDecoration {
        private final int mItemOffset;

        public ItemOffsetDecoration(int i) {
            this.mItemOffset = i;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ItemOffsetDecoration(ReminderDetailFragment reminderDetailFragment, Context context, int i) {
            this(context.getResources().getDimensionPixelSize(i));
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.getItemOffsets(outRect, view, parent, state);
            int i = this.mItemOffset;
            outRect.set(i, i, i, i);
        }
    }
}
