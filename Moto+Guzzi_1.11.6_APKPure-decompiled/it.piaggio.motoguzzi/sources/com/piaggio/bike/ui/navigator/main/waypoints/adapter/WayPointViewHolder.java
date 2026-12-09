package com.piaggio.bike.ui.navigator.main.waypoints.adapter;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.piaggio.bike.R;
import com.piaggio.bike.databinding.FragmentNavigatorWaypointItemBinding;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: WayPointViewHolder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0011\u001a\u00020\u0010J.\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/waypoints/adapter/WayPointViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/ui/navigator/main/waypoints/adapter/WayPointsRecyclerViewAdapter$OnWaypointActionListener;", "<init>", "(Landroid/view/View;Lcom/piaggio/bike/ui/navigator/main/waypoints/adapter/WayPointsRecyclerViewAdapter$OnWaypointActionListener;)V", "getListener", "()Lcom/piaggio/bike/ui/navigator/main/waypoints/adapter/WayPointsRecyclerViewAdapter$OnWaypointActionListener;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "kotlin.jvm.PlatformType", "viewBinding", "Lcom/piaggio/bike/databinding/FragmentNavigatorWaypointItemBinding;", "canModify", "", "canDropOver", "bindData", "", "item", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "firstItem", "lastItem", "itemSize", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WayPointViewHolder extends RecyclerView.ViewHolder {
    private boolean canModify;
    private final Context context;
    private final WayPointsRecyclerViewAdapter.OnWaypointActionListener listener;
    private final FragmentNavigatorWaypointItemBinding viewBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindData$lambda$3(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindData$lambda$6(View view) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WayPointViewHolder(View itemView, WayPointsRecyclerViewAdapter.OnWaypointActionListener onWaypointActionListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.listener = onWaypointActionListener;
        this.context = itemView.getContext();
        FragmentNavigatorWaypointItemBinding fragmentNavigatorWaypointItemBindingBind = FragmentNavigatorWaypointItemBinding.bind(itemView);
        Intrinsics.checkNotNullExpressionValue(fragmentNavigatorWaypointItemBindingBind, "bind(...)");
        this.viewBinding = fragmentNavigatorWaypointItemBindingBind;
        this.canModify = true;
        fragmentNavigatorWaypointItemBindingBind.waypointLabel.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WayPointViewHolder._init_$lambda$0(this.f$0, view);
            }
        });
        fragmentNavigatorWaypointItemBindingBind.addIcon.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointViewHolder$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WayPointViewHolder._init_$lambda$1(this.f$0, view);
            }
        });
        fragmentNavigatorWaypointItemBindingBind.dragIcon.setOnTouchListener(new View.OnTouchListener() { // from class: com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointViewHolder$$ExternalSyntheticLambda2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return WayPointViewHolder._init_$lambda$2(this.f$0, view, motionEvent);
            }
        });
    }

    public final WayPointsRecyclerViewAdapter.OnWaypointActionListener getListener() {
        return this.listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(WayPointViewHolder wayPointViewHolder, View view) {
        WayPointsRecyclerViewAdapter.OnWaypointActionListener onWaypointActionListener;
        Timber.INSTANCE.d("CLICK!!!!!!", new Object[0]);
        if (!wayPointViewHolder.canModify || (onWaypointActionListener = wayPointViewHolder.listener) == null) {
            return;
        }
        onWaypointActionListener.onItemTap(wayPointViewHolder.getBindingAdapterPosition(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(WayPointViewHolder wayPointViewHolder, View view) {
        Timber.INSTANCE.d("CLICK ADD BUTTON!!!!!!", new Object[0]);
        WayPointsRecyclerViewAdapter.OnWaypointActionListener onWaypointActionListener = wayPointViewHolder.listener;
        if (onWaypointActionListener != null) {
            onWaypointActionListener.onItemTap(wayPointViewHolder.getBindingAdapterPosition(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$2(WayPointViewHolder wayPointViewHolder, View view, MotionEvent motionEvent) {
        WayPointsRecyclerViewAdapter.OnWaypointActionListener onWaypointActionListener;
        if (motionEvent.getAction() != 0 || !wayPointViewHolder.canModify || (onWaypointActionListener = wayPointViewHolder.listener) == null) {
            return true;
        }
        onWaypointActionListener.onStartDrag(wayPointViewHolder);
        return true;
    }

    public final boolean canDropOver() {
        CharSequence text = this.viewBinding.waypointLabel.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        String string = this.itemView.getContext().getString(R.string.navigator_waypoints_your_position_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (!StringsKt.contains$default(text, (CharSequence) string, false, 2, (Object) null)) {
            CharSequence text2 = this.viewBinding.waypointLabel.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            String string2 = this.itemView.getContext().getString(R.string.navigator_waypoints_starting_point_label);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (!StringsKt.contains$default(text2, (CharSequence) string2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final void bindData(SearchResult item, SearchResult firstItem, final SearchResult lastItem, int itemSize, final boolean canModify) {
        String address;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(firstItem, "firstItem");
        Intrinsics.checkNotNullParameter(lastItem, "lastItem");
        Timber.INSTANCE.d(item.getAddress(), new Object[0]);
        this.viewBinding.roundTripIcon.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointViewHolder$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WayPointViewHolder.bindData$lambda$0(lastItem, this, view);
            }
        });
        if (Intrinsics.areEqual(lastItem.getAddress(), this.context.getResources().getString(R.string.navigator_waypoints_starting_point_label))) {
            this.viewBinding.roundTripIcon.setImageDrawable(ContextCompat.getDrawable(this.context, R.drawable.ic_roundtrip));
        } else {
            this.viewBinding.roundTripIcon.setImageDrawable(ContextCompat.getDrawable(this.context, R.drawable.ic_oneway));
        }
        this.canModify = canModify;
        if (itemSize == 2 && getBindingAdapterPosition() == 0 && firstItem.isYourLocation()) {
            ConstraintLayout cardRowView = this.viewBinding.cardRowView;
            Intrinsics.checkNotNullExpressionValue(cardRowView, "cardRowView");
            ViewExtensionKt.hide(cardRowView);
            ImageView deleteIcon = this.viewBinding.deleteIcon;
            Intrinsics.checkNotNullExpressionValue(deleteIcon, "deleteIcon");
            ViewExtensionKt.hide(deleteIcon);
            ImageView addIcon = this.viewBinding.addIcon;
            Intrinsics.checkNotNullExpressionValue(addIcon, "addIcon");
            ViewExtensionKt.hide(addIcon);
            ImageView roundTripIcon = this.viewBinding.roundTripIcon;
            Intrinsics.checkNotNullExpressionValue(roundTripIcon, "roundTripIcon");
            ViewExtensionKt.hide(roundTripIcon);
            ImageView imvIcon = this.viewBinding.imvIcon;
            Intrinsics.checkNotNullExpressionValue(imvIcon, "imvIcon");
            ViewExtensionKt.hide(imvIcon);
            View imvPath = this.viewBinding.imvPath;
            Intrinsics.checkNotNullExpressionValue(imvPath, "imvPath");
            ViewExtensionKt.hide(imvPath);
            return;
        }
        ConstraintLayout cardRowView2 = this.viewBinding.cardRowView;
        Intrinsics.checkNotNullExpressionValue(cardRowView2, "cardRowView");
        ViewExtensionKt.show(cardRowView2);
        if (StringsKt.lastIndexOf$default((CharSequence) item.getAddress(), ",", 0, false, 6, (Object) null) != -1) {
            address = item.getAddress().substring(0, StringsKt.lastIndexOf$default((CharSequence) item.getAddress(), ",", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(address, "substring(...)");
        } else {
            address = item.getAddress();
        }
        this.viewBinding.waypointLabel.setText(address);
        if (itemSize == 2 && firstItem.isYourLocation()) {
            ImageView deleteIcon2 = this.viewBinding.deleteIcon;
            Intrinsics.checkNotNullExpressionValue(deleteIcon2, "deleteIcon");
            ViewExtensionKt.hide(deleteIcon2);
            ImageView addIcon2 = this.viewBinding.addIcon;
            Intrinsics.checkNotNullExpressionValue(addIcon2, "addIcon");
            addIcon2.setVisibility(canModify ? 0 : 8);
            ImageView roundTripIcon2 = this.viewBinding.roundTripIcon;
            Intrinsics.checkNotNullExpressionValue(roundTripIcon2, "roundTripIcon");
            ViewExtensionKt.show(roundTripIcon2);
            ImageView dragIcon = this.viewBinding.dragIcon;
            Intrinsics.checkNotNullExpressionValue(dragIcon, "dragIcon");
            ViewExtensionKt.hide(dragIcon);
            ImageView imvIcon2 = this.viewBinding.imvIcon;
            Intrinsics.checkNotNullExpressionValue(imvIcon2, "imvIcon");
            ViewExtensionKt.hide(imvIcon2);
            View imvPath2 = this.viewBinding.imvPath;
            Intrinsics.checkNotNullExpressionValue(imvPath2, "imvPath");
            ViewExtensionKt.hide(imvPath2);
            ViewGroup.LayoutParams layoutParams = this.viewBinding.cardRowView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.setMarginStart((int) this.context.getResources().getDimension(com.appdoit.utils.R.dimen.margin_s));
            layoutParams2.setMarginEnd((int) this.context.getResources().getDimension(com.appdoit.utils.R.dimen.waypoint_field_small));
            this.viewBinding.cardRowView.setLayoutParams(layoutParams2);
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = this.viewBinding.cardRowView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.setMarginStart((int) this.context.getResources().getDimension(com.appdoit.utils.R.dimen.margin_xl));
        layoutParams4.setMarginEnd((int) this.context.getResources().getDimension(com.appdoit.utils.R.dimen.waypoint_field_large));
        ImageView dragIcon2 = this.viewBinding.dragIcon;
        Intrinsics.checkNotNullExpressionValue(dragIcon2, "dragIcon");
        dragIcon2.setVisibility(canModify ? 0 : 8);
        if (getBindingAdapterPosition() == 0) {
            ImageView deleteIcon3 = this.viewBinding.deleteIcon;
            Intrinsics.checkNotNullExpressionValue(deleteIcon3, "deleteIcon");
            ViewExtensionKt.hide(deleteIcon3);
            ImageView addIcon3 = this.viewBinding.addIcon;
            Intrinsics.checkNotNullExpressionValue(addIcon3, "addIcon");
            addIcon3.setVisibility(canModify ? 0 : 8);
            ImageView roundTripIcon3 = this.viewBinding.roundTripIcon;
            Intrinsics.checkNotNullExpressionValue(roundTripIcon3, "roundTripIcon");
            roundTripIcon3.setVisibility(canModify ? 0 : 8);
            ImageView dragIcon3 = this.viewBinding.dragIcon;
            Intrinsics.checkNotNullExpressionValue(dragIcon3, "dragIcon");
            ViewExtensionKt.hide(dragIcon3);
            this.viewBinding.waypointLabel.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointViewHolder$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WayPointViewHolder.bindData$lambda$3(view);
                }
            });
            layoutParams4.setMarginEnd((int) this.context.getResources().getDimension(com.appdoit.utils.R.dimen.waypoint_field_small));
            ImageView imvIcon3 = this.viewBinding.imvIcon;
            Intrinsics.checkNotNullExpressionValue(imvIcon3, "imvIcon");
            ViewExtensionKt.show(imvIcon3);
            this.viewBinding.imvIcon.setImageResource(R.drawable.ic_start_point);
            View imvPath3 = this.viewBinding.imvPath;
            Intrinsics.checkNotNullExpressionValue(imvPath3, "imvPath");
            ViewExtensionKt.show(imvPath3);
            this.viewBinding.guidelineStart.setGuidelinePercent(0.6f);
            this.viewBinding.guidelineEnd.setGuidelinePercent(1.0f);
        } else {
            ImageView deleteIcon4 = this.viewBinding.deleteIcon;
            Intrinsics.checkNotNullExpressionValue(deleteIcon4, "deleteIcon");
            deleteIcon4.setVisibility(canModify ? 0 : 8);
            ImageView addIcon4 = this.viewBinding.addIcon;
            Intrinsics.checkNotNullExpressionValue(addIcon4, "addIcon");
            ViewExtensionKt.hide(addIcon4);
            ImageView roundTripIcon4 = this.viewBinding.roundTripIcon;
            Intrinsics.checkNotNullExpressionValue(roundTripIcon4, "roundTripIcon");
            ViewExtensionKt.hide(roundTripIcon4);
            this.viewBinding.deleteIcon.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointViewHolder$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WayPointViewHolder.bindData$lambda$4(this.f$0, view);
                }
            });
            this.viewBinding.waypointLabel.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointViewHolder$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WayPointViewHolder.bindData$lambda$5(canModify, this, view);
                }
            });
            if (itemSize == 3 && getBindingAdapterPosition() == 1 && Intrinsics.areEqual(lastItem.getAddress(), this.context.getResources().getString(R.string.navigator_waypoints_starting_point_label))) {
                ImageView deleteIcon5 = this.viewBinding.deleteIcon;
                Intrinsics.checkNotNullExpressionValue(deleteIcon5, "deleteIcon");
                ViewExtensionKt.hide(deleteIcon5);
                ImageView dragIcon4 = this.viewBinding.dragIcon;
                Intrinsics.checkNotNullExpressionValue(dragIcon4, "dragIcon");
                ViewExtensionKt.hide(dragIcon4);
            }
            if (getBindingAdapterPosition() == itemSize - 1) {
                if (Intrinsics.areEqual(item.getAddress(), this.context.getResources().getString(R.string.navigator_waypoints_starting_point_label))) {
                    ImageView dragIcon5 = this.viewBinding.dragIcon;
                    Intrinsics.checkNotNullExpressionValue(dragIcon5, "dragIcon");
                    ViewExtensionKt.hide(dragIcon5);
                    ImageView deleteIcon6 = this.viewBinding.deleteIcon;
                    Intrinsics.checkNotNullExpressionValue(deleteIcon6, "deleteIcon");
                    ViewExtensionKt.hide(deleteIcon6);
                    this.viewBinding.waypointLabel.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointViewHolder$$ExternalSyntheticLambda7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            WayPointViewHolder.bindData$lambda$6(view);
                        }
                    });
                }
                ImageView imvIcon4 = this.viewBinding.imvIcon;
                Intrinsics.checkNotNullExpressionValue(imvIcon4, "imvIcon");
                ViewExtensionKt.show(imvIcon4);
                this.viewBinding.imvIcon.setImageResource(R.drawable.ic_end_point);
                View imvPath4 = this.viewBinding.imvPath;
                Intrinsics.checkNotNullExpressionValue(imvPath4, "imvPath");
                ViewExtensionKt.show(imvPath4);
                this.viewBinding.guidelineStart.setGuidelinePercent(0.0f);
                this.viewBinding.guidelineEnd.setGuidelinePercent(0.5f);
            } else {
                ImageView imvIcon5 = this.viewBinding.imvIcon;
                Intrinsics.checkNotNullExpressionValue(imvIcon5, "imvIcon");
                ViewExtensionKt.show(imvIcon5);
                this.viewBinding.imvIcon.setImageResource(R.drawable.ic_end_point);
                View imvPath5 = this.viewBinding.imvPath;
                Intrinsics.checkNotNullExpressionValue(imvPath5, "imvPath");
                ViewExtensionKt.show(imvPath5);
                this.viewBinding.guidelineStart.setGuidelinePercent(0.0f);
                this.viewBinding.guidelineEnd.setGuidelinePercent(1.0f);
            }
        }
        this.viewBinding.cardRowView.setLayoutParams(layoutParams4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindData$lambda$0(SearchResult searchResult, WayPointViewHolder wayPointViewHolder, View view) {
        boolean zAreEqual = Intrinsics.areEqual(searchResult.getAddress(), wayPointViewHolder.context.getResources().getString(R.string.navigator_waypoints_starting_point_label));
        WayPointsRecyclerViewAdapter.OnWaypointActionListener onWaypointActionListener = wayPointViewHolder.listener;
        if (onWaypointActionListener != null) {
            onWaypointActionListener.onRoundTripChanged(!zAreEqual);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindData$lambda$4(WayPointViewHolder wayPointViewHolder, View view) {
        WayPointsRecyclerViewAdapter.OnWaypointActionListener onWaypointActionListener;
        if (wayPointViewHolder.getBindingAdapterPosition() == 0 || (onWaypointActionListener = wayPointViewHolder.listener) == null) {
            return;
        }
        onWaypointActionListener.onDelete(wayPointViewHolder.getBindingAdapterPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindData$lambda$5(boolean z, WayPointViewHolder wayPointViewHolder, View view) {
        WayPointsRecyclerViewAdapter.OnWaypointActionListener onWaypointActionListener;
        if (!z || (onWaypointActionListener = wayPointViewHolder.listener) == null) {
            return;
        }
        onWaypointActionListener.onItemTap(wayPointViewHolder.getBindingAdapterPosition(), true);
    }
}
