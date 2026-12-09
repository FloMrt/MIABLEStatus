package com.piaggio.bike.ui.sos.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.piaggio.bike.R;
import com.piaggio.bike.databinding.LayoutSosContactsBinding;
import com.piaggio.bike.ui.sos.contact.adapter.SosContactAdapter;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.utils.extension.LayoutInflateExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: SosContactsView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0015\u001a\u00020\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0017R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0002\b\u0003\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/ui/sos/view/SosContactsView;", "Landroid/widget/LinearLayout;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "viewBinding", "Lcom/piaggio/bike/databinding/LayoutSosContactsBinding;", "contactAdapter", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "delegate", "Lcom/piaggio/bike/ui/sos/view/SosContactsView$Delegate;", "init", "", "addCallback", "showContacts", "contacts", "", "Delegate", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosContactsView extends LinearLayout {
    private ListAdapter<SosConnection, ?> contactAdapter;
    private Delegate delegate;
    private LayoutSosContactsBinding viewBinding;

    /* JADX INFO: compiled from: SosContactsView.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/sos/view/SosContactsView$Delegate;", "", "onClickOptionListener", "", "connection", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "position", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onClickOptionListener(SosConnection connection, int position);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosContactsView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosContactsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosContactsView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SosContactsView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public /* synthetic */ SosContactsView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.view.SosContactsView$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosContactsView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, LayoutSosContactsBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(2, LayoutSosContactsBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/piaggio/bike/databinding/LayoutSosContactsBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final LayoutSosContactsBinding invoke(LayoutInflater p0, ViewGroup p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return LayoutSosContactsBinding.inflate(p0, p1);
        }
    }

    private final void init(Context context) {
        RecyclerView recyclerView;
        this.viewBinding = (LayoutSosContactsBinding) LayoutInflateExtensionsKt.customViewInflate(this, AnonymousClass1.INSTANCE);
        int i = 1;
        setOrientation(1);
        LayoutSosContactsBinding layoutSosContactsBinding = this.viewBinding;
        if (layoutSosContactsBinding == null || (recyclerView = layoutSosContactsBinding.rvContacts) == null) {
            return;
        }
        SosContactAdapter sosContactAdapter = new SosContactAdapter(false, new Function2() { // from class: com.piaggio.bike.ui.sos.view.SosContactsView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SosContactsView.init$lambda$0$0(this.f$0, (SosConnection) obj, ((Integer) obj2).intValue());
            }
        }, i, null);
        this.contactAdapter = sosContactAdapter;
        recyclerView.setAdapter(sosContactAdapter);
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(context, 1);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.divider_light_gray_horizontal_1dp);
        if (drawable != null) {
            dividerItemDecoration.setDrawable(drawable);
        }
        recyclerView.addItemDecoration(dividerItemDecoration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$0$0(SosContactsView sosContactsView, SosConnection contact, int i) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Delegate delegate = sosContactsView.delegate;
        if (delegate != null) {
            delegate.onClickOptionListener(contact, i);
        }
        return Unit.INSTANCE;
    }

    public final void addCallback(Delegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    public final void showContacts(List<SosConnection> contacts) {
        ListAdapter<SosConnection, ?> listAdapter = this.contactAdapter;
        if (listAdapter != null) {
            listAdapter.submitList(contacts);
        }
        List<SosConnection> list = contacts;
        setVisibility(list == null || list.isEmpty() ? 8 : 0);
    }
}
