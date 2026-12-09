package com.piaggio.bike.ui.vehicle.livetracking;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.piaggio.bike.databinding.ViewVehicleLiveTrackingGgQuadrantBinding;
import com.triggertrap.seekarc.GGQuadrant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: TrackingQuadrantGGView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/TrackingQuadrantGGView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "itemBinding", "Lcom/piaggio/bike/databinding/ViewVehicleLiveTrackingGgQuadrantBinding;", "quadrantGG", "Lcom/triggertrap/seekarc/GGQuadrant;", "getQuadrantGG", "()Lcom/triggertrap/seekarc/GGQuadrant;", "valueX", "Landroid/widget/TextView;", "getValueX", "()Landroid/widget/TextView;", "valueY", "getValueY", "valueXSign", "getValueXSign", "valueYSign", "getValueYSign", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrackingQuadrantGGView extends ConstraintLayout {
    private final ViewVehicleLiveTrackingGgQuadrantBinding itemBinding;
    private final GGQuadrant quadrantGG;
    private final TextView valueX;
    private final TextView valueXSign;
    private final TextView valueY;
    private final TextView valueYSign;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrackingQuadrantGGView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrackingQuadrantGGView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackingQuadrantGGView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewVehicleLiveTrackingGgQuadrantBinding viewVehicleLiveTrackingGgQuadrantBindingInflate = ViewVehicleLiveTrackingGgQuadrantBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewVehicleLiveTrackingGgQuadrantBindingInflate, "inflate(...)");
        this.itemBinding = viewVehicleLiveTrackingGgQuadrantBindingInflate;
        GGQuadrant quadrantGg = viewVehicleLiveTrackingGgQuadrantBindingInflate.quadrantGg;
        Intrinsics.checkNotNullExpressionValue(quadrantGg, "quadrantGg");
        this.quadrantGG = quadrantGg;
        TextView quadrantValueX = viewVehicleLiveTrackingGgQuadrantBindingInflate.quadrantValueX;
        Intrinsics.checkNotNullExpressionValue(quadrantValueX, "quadrantValueX");
        this.valueX = quadrantValueX;
        TextView quadrantValueY = viewVehicleLiveTrackingGgQuadrantBindingInflate.quadrantValueY;
        Intrinsics.checkNotNullExpressionValue(quadrantValueY, "quadrantValueY");
        this.valueY = quadrantValueY;
        TextView quadrantValueXSign = viewVehicleLiveTrackingGgQuadrantBindingInflate.quadrantValueXSign;
        Intrinsics.checkNotNullExpressionValue(quadrantValueXSign, "quadrantValueXSign");
        this.valueXSign = quadrantValueXSign;
        TextView quadrantValueYSign = viewVehicleLiveTrackingGgQuadrantBindingInflate.quadrantValueYSign;
        Intrinsics.checkNotNullExpressionValue(quadrantValueYSign, "quadrantValueYSign");
        this.valueYSign = quadrantValueYSign;
    }

    public /* synthetic */ TrackingQuadrantGGView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final GGQuadrant getQuadrantGG() {
        return this.quadrantGG;
    }

    public final TextView getValueX() {
        return this.valueX;
    }

    public final TextView getValueY() {
        return this.valueY;
    }

    public final TextView getValueXSign() {
        return this.valueXSign;
    }

    public final TextView getValueYSign() {
        return this.valueYSign;
    }
}
