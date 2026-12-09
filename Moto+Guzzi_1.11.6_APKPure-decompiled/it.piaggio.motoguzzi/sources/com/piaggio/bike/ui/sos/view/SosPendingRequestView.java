package com.piaggio.bike.ui.sos.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import com.piaggio.bike.R;
import com.piaggio.bike.databinding.LayoutSosPendingRequestBinding;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.ui.sos.request.adapter.SosRequestAdapter;
import com.piaggio.bike.utils.extension.LayoutInflateExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: SosPendingRequestView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001a\u0010\u0014\u001a\u00020\u00112\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0010J\u001a\u0010\u0015\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0010J\u0016\u0010\u0016\u001a\u00020\u00112\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/ui/sos/view/SosPendingRequestView;", "Landroid/widget/LinearLayout;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "viewBinding", "Lcom/piaggio/bike/databinding/LayoutSosPendingRequestBinding;", "requestAdapter", "Lcom/piaggio/bike/ui/sos/request/adapter/SosRequestAdapter;", "onClickAcceptListener", "Lkotlin/Function1;", "", "onClickDenyListener", "init", "setOnClickAcceptListener", "setOnClickDenyListener", "setRequests", "requests", "", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosPendingRequestView extends LinearLayout {
    private Function1<? super Integer, Unit> onClickAcceptListener;
    private Function1<? super Integer, Unit> onClickDenyListener;
    private SosRequestAdapter requestAdapter;
    private LayoutSosPendingRequestBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosPendingRequestView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosPendingRequestView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosPendingRequestView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SosPendingRequestView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public /* synthetic */ SosPendingRequestView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.view.SosPendingRequestView$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosPendingRequestView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, LayoutSosPendingRequestBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(2, LayoutSosPendingRequestBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/piaggio/bike/databinding/LayoutSosPendingRequestBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final LayoutSosPendingRequestBinding invoke(LayoutInflater p0, ViewGroup p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return LayoutSosPendingRequestBinding.inflate(p0, p1);
        }
    }

    private final void init(Context context) {
        RecyclerView recyclerView;
        this.viewBinding = (LayoutSosPendingRequestBinding) LayoutInflateExtensionsKt.customViewInflate(this, AnonymousClass1.INSTANCE);
        setOrientation(1);
        LayoutSosPendingRequestBinding layoutSosPendingRequestBinding = this.viewBinding;
        if (layoutSosPendingRequestBinding == null || (recyclerView = layoutSosPendingRequestBinding.rvPendingRequest) == null) {
            return;
        }
        SosRequestAdapter sosRequestAdapter = new SosRequestAdapter(new Function1() { // from class: com.piaggio.bike.ui.sos.view.SosPendingRequestView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SosPendingRequestView.init$lambda$0$0(this.f$0, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.piaggio.bike.ui.sos.view.SosPendingRequestView$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SosPendingRequestView.init$lambda$0$1(this.f$0, ((Integer) obj).intValue());
            }
        }, null, 4, null);
        this.requestAdapter = sosRequestAdapter;
        recyclerView.setAdapter(sosRequestAdapter);
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(context, 1);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.divider_light_gray_horizontal_1dp);
        if (drawable != null) {
            dividerItemDecoration.setDrawable(drawable);
        }
        recyclerView.addItemDecoration(dividerItemDecoration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$0$0(SosPendingRequestView sosPendingRequestView, int i) {
        Function1<? super Integer, Unit> function1 = sosPendingRequestView.onClickAcceptListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$0$1(SosPendingRequestView sosPendingRequestView, int i) {
        Function1<? super Integer, Unit> function1 = sosPendingRequestView.onClickDenyListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    public final void setOnClickAcceptListener(Function1<? super Integer, Unit> onClickAcceptListener) {
        Intrinsics.checkNotNullParameter(onClickAcceptListener, "onClickAcceptListener");
        this.onClickAcceptListener = onClickAcceptListener;
    }

    public final void setOnClickDenyListener(Function1<? super Integer, Unit> onClickDenyListener) {
        Intrinsics.checkNotNullParameter(onClickDenyListener, "onClickDenyListener");
        this.onClickDenyListener = onClickDenyListener;
    }

    public final void setRequests(List<SosConnection> requests) {
        SosRequestAdapter sosRequestAdapter = this.requestAdapter;
        if (sosRequestAdapter != null) {
            sosRequestAdapter.submitList(requests);
        }
        List<SosConnection> list = requests;
        setVisibility(list == null || list.isEmpty() ? 8 : 0);
    }
}
