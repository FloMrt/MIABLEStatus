package com.piaggio.bike.ui.vehicle.livetracking;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.piaggio.bike.databinding.ViewVehicleLiveTrackingQuadrantBinding;
import com.triggertrap.seekarc.SeekArc;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: TrackingQuadrantHalfNeedleView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/TrackingQuadrantHalfNeedleView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "itemBinding", "Lcom/piaggio/bike/databinding/ViewVehicleLiveTrackingQuadrantBinding;", "seekArc", "Lcom/triggertrap/seekarc/SeekArc;", "getSeekArc", "()Lcom/triggertrap/seekarc/SeekArc;", "value", "Landroid/widget/TextView;", "getValue", "()Landroid/widget/TextView;", "valueUnit", "getValueUnit", "description", "getDescription", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrackingQuadrantHalfNeedleView extends ConstraintLayout {
    private final TextView description;
    private final ViewVehicleLiveTrackingQuadrantBinding itemBinding;
    private final SeekArc seekArc;
    private final TextView value;
    private final TextView valueUnit;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrackingQuadrantHalfNeedleView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrackingQuadrantHalfNeedleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackingQuadrantHalfNeedleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewVehicleLiveTrackingQuadrantBinding viewVehicleLiveTrackingQuadrantBindingInflate = ViewVehicleLiveTrackingQuadrantBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewVehicleLiveTrackingQuadrantBindingInflate, "inflate(...)");
        this.itemBinding = viewVehicleLiveTrackingQuadrantBindingInflate;
        SeekArc quadrantSeekArc = viewVehicleLiveTrackingQuadrantBindingInflate.quadrantSeekArc;
        Intrinsics.checkNotNullExpressionValue(quadrantSeekArc, "quadrantSeekArc");
        this.seekArc = quadrantSeekArc;
        TextView quadrantValue = viewVehicleLiveTrackingQuadrantBindingInflate.quadrantValue;
        Intrinsics.checkNotNullExpressionValue(quadrantValue, "quadrantValue");
        this.value = quadrantValue;
        TextView quadrantValueUnit = viewVehicleLiveTrackingQuadrantBindingInflate.quadrantValueUnit;
        Intrinsics.checkNotNullExpressionValue(quadrantValueUnit, "quadrantValueUnit");
        this.valueUnit = quadrantValueUnit;
        TextView quadrantDescription = viewVehicleLiveTrackingQuadrantBindingInflate.quadrantDescription;
        Intrinsics.checkNotNullExpressionValue(quadrantDescription, "quadrantDescription");
        this.description = quadrantDescription;
    }

    public /* synthetic */ TrackingQuadrantHalfNeedleView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final SeekArc getSeekArc() {
        return this.seekArc;
    }

    public final TextView getValue() {
        return this.value;
    }

    public final TextView getValueUnit() {
        return this.valueUnit;
    }

    public final TextView getDescription() {
        return this.description;
    }
}
