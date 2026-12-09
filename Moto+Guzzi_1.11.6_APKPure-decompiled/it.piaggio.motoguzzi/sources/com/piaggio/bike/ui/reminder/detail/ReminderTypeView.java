package com.piaggio.bike.ui.reminder.detail;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.appdoit.utils.UtilsKt;
import com.piaggio.bike.R;
import com.piaggio.bike.databinding.FragmentReminderDetailTipologyItemBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ReminderTypeView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0010@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/ui/reminder/detail/ReminderTypeView;", "Landroid/widget/LinearLayout;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "itemBinding", "Lcom/piaggio/bike/databinding/FragmentReminderDetailTipologyItemBinding;", "value", "Landroid/widget/ImageView;", "iconView", "getIconView", "()Landroid/widget/ImageView;", "Landroid/widget/TextView;", "titleView", "getTitleView", "()Landroid/widget/TextView;", "init", "", "onMeasure", "widthMeasureSpec", "", "heightMeasureSpec", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReminderTypeView extends LinearLayout {
    private ImageView iconView;
    private FragmentReminderDetailTipologyItemBinding itemBinding;
    private TextView titleView;

    public final ImageView getIconView() {
        ImageView imageView = this.iconView;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iconView");
        return null;
    }

    public final TextView getTitleView() {
        TextView textView = this.titleView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titleView");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReminderTypeView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReminderTypeView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        init(context, attrs);
    }

    private final void init(Context context, AttributeSet attrs) {
        FragmentReminderDetailTipologyItemBinding fragmentReminderDetailTipologyItemBindingInflate = FragmentReminderDetailTipologyItemBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(fragmentReminderDetailTipologyItemBindingInflate, "inflate(...)");
        this.itemBinding = fragmentReminderDetailTipologyItemBindingInflate;
        setBackgroundResource(R.drawable.reminder_type_view_selector);
        int iDpToPx = (int) UtilsKt.dpToPx(context, 8);
        setPadding(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
        setOrientation(1);
        FragmentReminderDetailTipologyItemBinding fragmentReminderDetailTipologyItemBinding = this.itemBinding;
        FragmentReminderDetailTipologyItemBinding fragmentReminderDetailTipologyItemBinding2 = null;
        if (fragmentReminderDetailTipologyItemBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
            fragmentReminderDetailTipologyItemBinding = null;
        }
        ImageView icon = fragmentReminderDetailTipologyItemBinding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        this.iconView = icon;
        FragmentReminderDetailTipologyItemBinding fragmentReminderDetailTipologyItemBinding3 = this.itemBinding;
        if (fragmentReminderDetailTipologyItemBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
        } else {
            fragmentReminderDetailTipologyItemBinding2 = fragmentReminderDetailTipologyItemBinding3;
        }
        TextView title = fragmentReminderDetailTipologyItemBinding2.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        this.titleView = title;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.ReminderTypeView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.ReminderTypeView_title);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ReminderTypeView_icon, 0);
            if (resourceId != 0) {
                getIconView().setImageDrawable(AppCompatResources.getDrawable(context, resourceId));
            }
            getTitleView().setText(string);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        Log.d("ReminderTypeView", "MODE is " + mode + " " + mode2);
        if ((mode != 1073741824 || size <= 0) && ((mode2 == 1073741824 && size2 > 0) || size >= size2)) {
            size = size2;
        }
        Log.d("ReminderTypeView", "SIZE is " + size);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }
}
