package com.piaggio.bike.ui.vehicle.livetracking;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;
import com.piaggio.bike.databinding.ViewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: TrackingQuadrantCircularSmartRangeElectricView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019¨\u0006 "}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/TrackingQuadrantCircularSmartRangeElectricView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/piaggio/bike/databinding/ViewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBinding;", "outerCircular", "Lcom/mikhaellopez/circularprogressbar/CircularProgressBar;", "getOuterCircular", "()Lcom/mikhaellopez/circularprogressbar/CircularProgressBar;", "outerCircularSecondary", "getOuterCircularSecondary", "innerCircular", "getInnerCircular", "innerSecondaryCircular", "getInnerSecondaryCircular", "remainingRangeText", "Landroid/widget/TextView;", "getRemainingRangeText", "()Landroid/widget/TextView;", "remainingRangeUnitText", "getRemainingRangeUnitText", "tripDistanceText", "getTripDistanceText", "tripDistanceUnitText", "getTripDistanceUnitText", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrackingQuadrantCircularSmartRangeElectricView extends ConstraintLayout {
    private final ViewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBinding binding;
    private final CircularProgressBar innerCircular;
    private final CircularProgressBar innerSecondaryCircular;
    private final CircularProgressBar outerCircular;
    private final CircularProgressBar outerCircularSecondary;
    private final TextView remainingRangeText;
    private final TextView remainingRangeUnitText;
    private final TextView tripDistanceText;
    private final TextView tripDistanceUnitText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrackingQuadrantCircularSmartRangeElectricView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrackingQuadrantCircularSmartRangeElectricView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackingQuadrantCircularSmartRangeElectricView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBinding viewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBindingInflate = ViewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBindingInflate, "inflate(...)");
        this.binding = viewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBindingInflate;
        CircularProgressBar circularProgressOuterBar = viewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBindingInflate.circularProgressOuterBar;
        Intrinsics.checkNotNullExpressionValue(circularProgressOuterBar, "circularProgressOuterBar");
        this.outerCircular = circularProgressOuterBar;
        CircularProgressBar circularProgressOuterSecondaryBar = viewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBindingInflate.circularProgressOuterSecondaryBar;
        Intrinsics.checkNotNullExpressionValue(circularProgressOuterSecondaryBar, "circularProgressOuterSecondaryBar");
        this.outerCircularSecondary = circularProgressOuterSecondaryBar;
        CircularProgressBar circularProgressInnerBar = viewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBindingInflate.circularProgressInnerBar;
        Intrinsics.checkNotNullExpressionValue(circularProgressInnerBar, "circularProgressInnerBar");
        this.innerCircular = circularProgressInnerBar;
        CircularProgressBar circularProgressInnerSecondBar = viewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBindingInflate.circularProgressInnerSecondBar;
        Intrinsics.checkNotNullExpressionValue(circularProgressInnerSecondBar, "circularProgressInnerSecondBar");
        this.innerSecondaryCircular = circularProgressInnerSecondBar;
        TextView remainingRange = viewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBindingInflate.remainingRange;
        Intrinsics.checkNotNullExpressionValue(remainingRange, "remainingRange");
        this.remainingRangeText = remainingRange;
        TextView remainingRangeUnit = viewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBindingInflate.remainingRangeUnit;
        Intrinsics.checkNotNullExpressionValue(remainingRangeUnit, "remainingRangeUnit");
        this.remainingRangeUnitText = remainingRangeUnit;
        TextView tripDistance = viewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBindingInflate.tripDistance;
        Intrinsics.checkNotNullExpressionValue(tripDistance, "tripDistance");
        this.tripDistanceText = tripDistance;
        TextView tripDistanceUnit = viewVehicleLiveTrackingQuadrantCircularSmartRangeElectricBindingInflate.tripDistanceUnit;
        Intrinsics.checkNotNullExpressionValue(tripDistanceUnit, "tripDistanceUnit");
        this.tripDistanceUnitText = tripDistanceUnit;
    }

    public /* synthetic */ TrackingQuadrantCircularSmartRangeElectricView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final CircularProgressBar getOuterCircular() {
        return this.outerCircular;
    }

    public final CircularProgressBar getOuterCircularSecondary() {
        return this.outerCircularSecondary;
    }

    public final CircularProgressBar getInnerCircular() {
        return this.innerCircular;
    }

    public final CircularProgressBar getInnerSecondaryCircular() {
        return this.innerSecondaryCircular;
    }

    public final TextView getRemainingRangeText() {
        return this.remainingRangeText;
    }

    public final TextView getRemainingRangeUnitText() {
        return this.remainingRangeUnitText;
    }

    public final TextView getTripDistanceText() {
        return this.tripDistanceText;
    }

    public final TextView getTripDistanceUnitText() {
        return this.tripDistanceUnitText;
    }
}
