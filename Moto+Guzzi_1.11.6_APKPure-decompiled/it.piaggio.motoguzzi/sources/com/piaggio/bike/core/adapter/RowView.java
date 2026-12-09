package com.piaggio.bike.core.adapter;

import android.content.Context;
import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: AdapterBuilder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u00020\u0004B5\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0003J\u001b\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\bHÆ\u0003JG\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u00062\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR#\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/core/adapter/RowView;", "Data", "VB", "Landroidx/viewbinding/ViewBinding;", "", "row", "Lkotlin/Pair;", ViewHierarchyConstants.VIEW_KEY, "Lkotlin/Triple;", "Landroid/view/View;", "", "<init>", "(Lkotlin/Pair;Lkotlin/Triple;)V", "getRow", "()Lkotlin/Pair;", "getView", "()Lkotlin/Triple;", "hasDivider", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RowView<Data, VB extends ViewBinding> {
    private final Pair<VB, Data> row;
    private final Triple<View, Integer, Integer> view;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RowView copy$default(RowView rowView, Pair pair, Triple triple, int i, Object obj) {
        if ((i & 1) != 0) {
            pair = rowView.row;
        }
        if ((i & 2) != 0) {
            triple = rowView.view;
        }
        return rowView.copy(pair, triple);
    }

    public final Pair<VB, Data> component1() {
        return this.row;
    }

    public final Triple<View, Integer, Integer> component2() {
        return this.view;
    }

    public final RowView<Data, VB> copy(Pair<? extends VB, ? extends Data> row, Triple<? extends View, Integer, Integer> view) {
        Intrinsics.checkNotNullParameter(row, "row");
        Intrinsics.checkNotNullParameter(view, "view");
        return new RowView<>(row, view);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RowView)) {
            return false;
        }
        RowView rowView = (RowView) other;
        return Intrinsics.areEqual(this.row, rowView.row) && Intrinsics.areEqual(this.view, rowView.view);
    }

    public int hashCode() {
        return (this.row.hashCode() * 31) + this.view.hashCode();
    }

    public String toString() {
        return "RowView(row=" + this.row + ", view=" + this.view + Constants.CLOSER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RowView(Pair<? extends VB, ? extends Data> row, Triple<? extends View, Integer, Integer> view) {
        Intrinsics.checkNotNullParameter(row, "row");
        Intrinsics.checkNotNullParameter(view, "view");
        this.row = row;
        this.view = view;
    }

    public final Pair<VB, Data> getRow() {
        return this.row;
    }

    public final Triple<View, Integer, Integer> getView() {
        return this.view;
    }

    public final boolean hasDivider() {
        return this.view.getSecond().intValue() != this.view.getThird().intValue() - 1;
    }

    public final Context context() {
        Context context = this.view.getFirst().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }
}
