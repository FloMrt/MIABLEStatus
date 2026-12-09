package com.piaggio.bike.ui.home;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.piaggio.bike.R;
import com.piaggio.bike.databinding.BarBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: HomeBar.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010%\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010 H\u0016J\u001a\u0010'\u001a\u00020\u00142\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00140\u0013J\u000e\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\bJ\u0010\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020\bJ\u0016\u0010-\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\b2\u0006\u0010.\u001a\u00020/J\u0016\u00100\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\b2\u0006\u00101\u001a\u00020\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R(\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00062"}, d2 = {"Lcom/piaggio/bike/ui/home/HomeBar;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "itemBinding", "Lcom/piaggio/bike/databinding/BarBinding;", "mColor", "getMColor", "()I", "setMColor", "(I)V", "mListener", "Lkotlin/Function1;", "", "getMListener", "()Lkotlin/jvm/functions/Function1;", "setMListener", "(Lkotlin/jvm/functions/Function1;)V", "mSelectedTintArray", "", "getMSelectedTintArray", "()[I", "setMSelectedTintArray", "([I)V", "mSelectedItem", "Landroid/view/View;", "getMSelectedItem", "()Landroid/view/View;", "setMSelectedItem", "(Landroid/view/View;)V", "onClick", "v", "setOnBarItemClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "selectItem", "position", "getItemAt", "Landroid/widget/TextView;", "setItemText", "text", "", "setItemDrawable", "drawableResId", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HomeBar extends LinearLayout implements View.OnClickListener {
    private BarBinding itemBinding;
    private int mColor;
    private Function1<? super Integer, Unit> mListener;
    private View mSelectedItem;
    private int[] mSelectedTintArray;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeBar(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mColor = -1;
        this.mSelectedTintArray = new int[4];
        BarBinding barBindingInflate = BarBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(barBindingInflate, "inflate(...)");
        this.itemBinding = barBindingInflate;
        setOrientation(0);
        BarBinding barBinding = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.HomeBar, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            BarBinding barBinding2 = this.itemBinding;
            if (barBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
                barBinding2 = null;
            }
            barBinding2.barButton1.setText(getResources().getText(typedArrayObtainStyledAttributes.getResourceId(R.styleable.HomeBar_title_1, -1), ""));
            BarBinding barBinding3 = this.itemBinding;
            if (barBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
                barBinding3 = null;
            }
            barBinding3.barButton2.setText(getResources().getText(typedArrayObtainStyledAttributes.getResourceId(R.styleable.HomeBar_title_2, -1), ""));
            BarBinding barBinding4 = this.itemBinding;
            if (barBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
                barBinding4 = null;
            }
            barBinding4.barButton3.setText(getResources().getText(typedArrayObtainStyledAttributes.getResourceId(R.styleable.HomeBar_title_3, -1), ""));
            BarBinding barBinding5 = this.itemBinding;
            if (barBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
                barBinding5 = null;
            }
            barBinding5.barButton4.setText(getResources().getText(typedArrayObtainStyledAttributes.getResourceId(R.styleable.HomeBar_title_4, -1), ""));
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.HomeBar_icon_1);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.HomeBar_icon_2);
            Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.HomeBar_icon_3);
            Drawable drawable4 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.HomeBar_icon_4);
            this.mSelectedTintArray[0] = typedArrayObtainStyledAttributes.getColor(R.styleable.HomeBar_item_1_selected_tint, -1);
            this.mSelectedTintArray[1] = typedArrayObtainStyledAttributes.getColor(R.styleable.HomeBar_item_2_selected_tint, -1);
            this.mSelectedTintArray[2] = typedArrayObtainStyledAttributes.getColor(R.styleable.HomeBar_item_3_selected_tint, -1);
            this.mSelectedTintArray[3] = typedArrayObtainStyledAttributes.getColor(R.styleable.HomeBar_item_4_selected_tint, -1);
            this.mColor = typedArrayObtainStyledAttributes.getColor(R.styleable.HomeBar_item_text_color, -1);
            BarBinding barBinding6 = this.itemBinding;
            if (barBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
                barBinding6 = null;
            }
            barBinding6.barButton1.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
            BarBinding barBinding7 = this.itemBinding;
            if (barBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
                barBinding7 = null;
            }
            barBinding7.barButton2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable2, (Drawable) null, (Drawable) null);
            BarBinding barBinding8 = this.itemBinding;
            if (barBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
                barBinding8 = null;
            }
            barBinding8.barButton3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable3, (Drawable) null, (Drawable) null);
            BarBinding barBinding9 = this.itemBinding;
            if (barBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
                barBinding9 = null;
            }
            barBinding9.barButton4.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable4, (Drawable) null, (Drawable) null);
            typedArrayObtainStyledAttributes.recycle();
        }
        BarBinding barBinding10 = this.itemBinding;
        if (barBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
            barBinding10 = null;
        }
        HomeBar homeBar = this;
        barBinding10.barButton1.setOnClickListener(homeBar);
        BarBinding barBinding11 = this.itemBinding;
        if (barBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
            barBinding11 = null;
        }
        barBinding11.barButton2.setOnClickListener(homeBar);
        BarBinding barBinding12 = this.itemBinding;
        if (barBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
            barBinding12 = null;
        }
        barBinding12.barButton3.setOnClickListener(homeBar);
        BarBinding barBinding13 = this.itemBinding;
        if (barBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
        } else {
            barBinding = barBinding13;
        }
        barBinding.barButton4.setOnClickListener(homeBar);
    }

    public /* synthetic */ HomeBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final int getMColor() {
        return this.mColor;
    }

    public final void setMColor(int i) {
        this.mColor = i;
    }

    public final Function1<Integer, Unit> getMListener() {
        return this.mListener;
    }

    public final void setMListener(Function1<? super Integer, Unit> function1) {
        this.mListener = function1;
    }

    public final int[] getMSelectedTintArray() {
        return this.mSelectedTintArray;
    }

    public final void setMSelectedTintArray(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.mSelectedTintArray = iArr;
    }

    public final View getMSelectedItem() {
        return this.mSelectedItem;
    }

    public final void setMSelectedItem(View view) {
        this.mSelectedItem = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int i;
        Drawable drawableMutate;
        if (Intrinsics.areEqual(this.mSelectedItem, v)) {
            return;
        }
        Log.d("click", "onClick: " + (v != null ? Integer.valueOf(v.getId()) : null));
        int childCount = getChildCount();
        if (childCount >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                View childAt = getChildAt(i2);
                if (childAt instanceof TextView) {
                    TextView textView = (TextView) childAt;
                    Drawable[] compoundDrawables = textView.getCompoundDrawables();
                    Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
                    for (Drawable drawable : compoundDrawables) {
                        if (drawable != null) {
                            drawable.clearColorFilter();
                        }
                    }
                    textView.setTextColor(this.mColor);
                }
                if (Intrinsics.areEqual(v, childAt)) {
                    i = i2;
                }
                if (i2 == childCount) {
                    break;
                } else {
                    i2++;
                }
            }
        } else {
            i = 0;
        }
        if (i > 1) {
            i--;
        }
        if (v instanceof TextView) {
            TextView textView2 = (TextView) v;
            Drawable[] compoundDrawables2 = textView2.getCompoundDrawables();
            Intrinsics.checkNotNullExpressionValue(compoundDrawables2, "getCompoundDrawables(...)");
            for (Drawable drawable2 : compoundDrawables2) {
                if (drawable2 != null && (drawableMutate = drawable2.mutate()) != null) {
                    drawableMutate.setColorFilter(new PorterDuffColorFilter(this.mSelectedTintArray[i], PorterDuff.Mode.SRC_ATOP));
                }
            }
            textView2.setTextColor(this.mSelectedTintArray[i]);
        }
        this.mSelectedItem = v;
        Function1<? super Integer, Unit> function1 = this.mListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    public final void setOnBarItemClickListener(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }

    public final void selectItem(int position) {
        BarBinding barBinding = null;
        if (position == 0) {
            BarBinding barBinding2 = this.itemBinding;
            if (barBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
            } else {
                barBinding = barBinding2;
            }
            onClick(barBinding.barButton1);
            return;
        }
        if (position == 1) {
            BarBinding barBinding3 = this.itemBinding;
            if (barBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
            } else {
                barBinding = barBinding3;
            }
            onClick(barBinding.barButton2);
            return;
        }
        if (position == 2) {
            BarBinding barBinding4 = this.itemBinding;
            if (barBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
            } else {
                barBinding = barBinding4;
            }
            onClick(barBinding.barButton3);
            return;
        }
        if (position != 3) {
            return;
        }
        BarBinding barBinding5 = this.itemBinding;
        if (barBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
        } else {
            barBinding = barBinding5;
        }
        onClick(barBinding.barButton4);
    }

    public final TextView getItemAt(int position) {
        BarBinding barBinding = null;
        if (position == 0) {
            BarBinding barBinding2 = this.itemBinding;
            if (barBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
            } else {
                barBinding = barBinding2;
            }
            return barBinding.barButton1;
        }
        if (position == 1) {
            BarBinding barBinding3 = this.itemBinding;
            if (barBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
            } else {
                barBinding = barBinding3;
            }
            return barBinding.barButton2;
        }
        if (position == 2) {
            BarBinding barBinding4 = this.itemBinding;
            if (barBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
            } else {
                barBinding = barBinding4;
            }
            return barBinding.barButton3;
        }
        if (position != 3) {
            return null;
        }
        BarBinding barBinding5 = this.itemBinding;
        if (barBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemBinding");
        } else {
            barBinding = barBinding5;
        }
        return barBinding.barButton4;
    }

    public final void setItemText(int position, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView itemAt = getItemAt(position);
        if (itemAt != null) {
            itemAt.setText(text);
        }
    }

    public final void setItemDrawable(int position, int drawableResId) {
        TextView itemAt = getItemAt(position);
        if (itemAt != null) {
            itemAt.setCompoundDrawablesWithIntrinsicBounds(0, drawableResId, 0, 0);
        }
    }
}
