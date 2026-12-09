package com.piaggio.bike.ui.navigator.gpx.importroute.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.appdoit.utils.UtilsKt;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: WaypointItemDecoration.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/adapter/WaypointItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dashedPath", "Landroid/graphics/Path;", "paint", "Landroid/graphics/Paint;", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", ServerProtocol.DIALOG_PARAM_STATE, "Landroidx/recyclerview/widget/RecyclerView$State;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WaypointItemDecoration extends RecyclerView.ItemDecoration {
    private final Path dashedPath;
    private final Paint paint;

    public WaypointItemDecoration(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.dashedPath = new Path();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(UtilsKt.dpToPx(context, 1.0f));
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setPathEffect(new DashPathEffect(new float[]{UtilsKt.dpToPx(context, 5.0f), UtilsKt.dpToPx(context, 3.0f)}, 0.0f));
        paint.setColor(Color.parseColor("#E0000000"));
        this.paint = paint;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
        int height;
        float x;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDraw(canvas, parent, state);
        if (parent.getChildCount() <= 1) {
            return;
        }
        canvas.save();
        int childCount = parent.getChildCount();
        float x2 = 0.0f;
        float f = 0.0f;
        float y = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            View viewFindViewById = childAt.findViewById(R.id.tv_no);
            if (i == 0) {
                x2 = viewFindViewById.getX() + (viewFindViewById.getWidth() / 2);
                y = viewFindViewById.getY() + viewFindViewById.getHeight();
                height = childAt.getHeight();
            } else {
                if (i == parent.getChildCount() - 1) {
                    x = viewFindViewById.getX();
                } else {
                    height = childAt.getHeight();
                }
                f += x;
            }
            x = height;
            f += x;
        }
        this.dashedPath.reset();
        this.dashedPath.moveTo(x2, y);
        this.dashedPath.lineTo(x2, f);
        canvas.drawPath(this.dashedPath, this.paint);
        canvas.restore();
    }
}
