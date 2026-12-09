package com.piaggio.bike.ui.reminder.list.adapter;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.piaggio.bike.R;
import com.piaggio.bike.databinding.FragmentReminderListEmptyItemBinding;
import com.piaggio.bike.databinding.FragmentReminderListHeaderBinding;
import com.piaggio.bike.databinding.FragmentReminderListItemBinding;
import com.piaggio.bike.ui.reminder.adapters.ItemEmpty;
import com.piaggio.bike.ui.reminder.adapters.ItemLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReminderViewHolder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/ui/reminder/list/adapter/ReminderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "Header", "Empty", "Item", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ReminderViewHolder extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReminderViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    /* JADX INFO: compiled from: ReminderViewHolder.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/reminder/list/adapter/ReminderViewHolder$Header;", "Lcom/piaggio/bike/ui/reminder/list/adapter/ReminderViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "itemBinding", "Lcom/piaggio/bike/databinding/FragmentReminderListHeaderBinding;", "title", "Landroid/widget/TextView;", "bindData", "", "item", "Lcom/piaggio/bike/ui/reminder/adapters/Header;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Header extends ReminderViewHolder {
        private final FragmentReminderListHeaderBinding itemBinding;
        private final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Header(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            FragmentReminderListHeaderBinding fragmentReminderListHeaderBindingBind = FragmentReminderListHeaderBinding.bind(itemView);
            Intrinsics.checkNotNullExpressionValue(fragmentReminderListHeaderBindingBind, "bind(...)");
            this.itemBinding = fragmentReminderListHeaderBindingBind;
            TextView reminderHeaderTitle = fragmentReminderListHeaderBindingBind.reminderHeaderTitle;
            Intrinsics.checkNotNullExpressionValue(reminderHeaderTitle, "reminderHeaderTitle");
            this.title = reminderHeaderTitle;
        }

        public final void bindData(com.piaggio.bike.ui.reminder.adapters.Header item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.title.setText(item.getName());
        }
    }

    /* JADX INFO: compiled from: ReminderViewHolder.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/reminder/list/adapter/ReminderViewHolder$Empty;", "Lcom/piaggio/bike/ui/reminder/list/adapter/ReminderViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "itemBinding", "Lcom/piaggio/bike/databinding/FragmentReminderListEmptyItemBinding;", "title", "Landroid/widget/TextView;", "bindData", "", "item", "Lcom/piaggio/bike/ui/reminder/adapters/ItemEmpty;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Empty extends ReminderViewHolder {
        private final FragmentReminderListEmptyItemBinding itemBinding;
        private final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Empty(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            FragmentReminderListEmptyItemBinding fragmentReminderListEmptyItemBindingBind = FragmentReminderListEmptyItemBinding.bind(itemView);
            Intrinsics.checkNotNullExpressionValue(fragmentReminderListEmptyItemBindingBind, "bind(...)");
            this.itemBinding = fragmentReminderListEmptyItemBindingBind;
            TextView tvEmptyText = fragmentReminderListEmptyItemBindingBind.tvEmptyText;
            Intrinsics.checkNotNullExpressionValue(tvEmptyText, "tvEmptyText");
            this.title = tvEmptyText;
        }

        public final void bindData(ItemEmpty item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.title.setText(item.getName());
        }
    }

    /* JADX INFO: compiled from: ReminderViewHolder.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0018R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/ui/reminder/list/adapter/ReminderViewHolder$Item;", "Lcom/piaggio/bike/ui/reminder/list/adapter/ReminderViewHolder;", "itemView", "Landroid/view/View;", "mOnClickListener", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "viewBinding", "Lcom/piaggio/bike/databinding/FragmentReminderListItemBinding;", "icon", "Landroid/widget/ImageView;", "title", "Landroid/widget/TextView;", "description", "dueDescription", "statusIcon", "arrowIcon", "bindItem", "item", "Lcom/piaggio/bike/ui/reminder/adapters/Item;", "bindItemLock", "Lcom/piaggio/bike/ui/reminder/adapters/ItemLock;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Item extends ReminderViewHolder {
        private final ImageView arrowIcon;
        private final TextView description;
        private final TextView dueDescription;
        private final ImageView icon;
        private final ImageView statusIcon;
        private final TextView title;
        private final FragmentReminderListItemBinding viewBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Item(View itemView, final Function1<? super Integer, Unit> mOnClickListener) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(mOnClickListener, "mOnClickListener");
            FragmentReminderListItemBinding fragmentReminderListItemBindingBind = FragmentReminderListItemBinding.bind(itemView);
            Intrinsics.checkNotNullExpressionValue(fragmentReminderListItemBindingBind, "bind(...)");
            this.viewBinding = fragmentReminderListItemBindingBind;
            ImageView reminderIcon = fragmentReminderListItemBindingBind.reminderIcon;
            Intrinsics.checkNotNullExpressionValue(reminderIcon, "reminderIcon");
            this.icon = reminderIcon;
            TextView reminderTitle = fragmentReminderListItemBindingBind.reminderTitle;
            Intrinsics.checkNotNullExpressionValue(reminderTitle, "reminderTitle");
            this.title = reminderTitle;
            TextView reminderDescription = fragmentReminderListItemBindingBind.reminderDescription;
            Intrinsics.checkNotNullExpressionValue(reminderDescription, "reminderDescription");
            this.description = reminderDescription;
            TextView reminderDueDescription = fragmentReminderListItemBindingBind.reminderDueDescription;
            Intrinsics.checkNotNullExpressionValue(reminderDueDescription, "reminderDueDescription");
            this.dueDescription = reminderDueDescription;
            ImageView reminderStatusIcon = fragmentReminderListItemBindingBind.reminderStatusIcon;
            Intrinsics.checkNotNullExpressionValue(reminderStatusIcon, "reminderStatusIcon");
            this.statusIcon = reminderStatusIcon;
            ImageView reminderArrowIcon = fragmentReminderListItemBindingBind.reminderArrowIcon;
            Intrinsics.checkNotNullExpressionValue(reminderArrowIcon, "reminderArrowIcon");
            this.arrowIcon = reminderArrowIcon;
            ConstraintLayout root = fragmentReminderListItemBindingBind.getRoot();
            root.setClickable(true);
            root.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.reminder.list.adapter.ReminderViewHolder$Item$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    mOnClickListener.invoke(Integer.valueOf(this.getBindingAdapterPosition()));
                }
            });
        }

        public final void bindItem(com.piaggio.bike.ui.reminder.adapters.Item item) {
            Intrinsics.checkNotNullParameter(item, "item");
            TextView textView = this.title;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(item.getItemTitle(context));
            this.icon.setImageResource(item.getIconResId());
            TextView textView2 = this.description;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setText(item.getItemDescription(context2));
            this.dueDescription.setText(item.getItemDueDescription());
            this.statusIcon.setVisibility(item.getItemStatusIconVisible() ? 0 : 8);
            ImageView imageView = this.statusIcon;
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            imageView.setColorFilter(item.getItemStatusIconColor(context3), PorterDuff.Mode.SRC_ATOP);
            this.arrowIcon.setVisibility(0);
            this.itemView.setAlpha(item.getItemAlpha());
        }

        public final void bindItemLock(ItemLock item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.title.setText(item.getTitle());
            this.icon.setImageResource(item.getIconResId());
            this.description.setText(item.getDescription());
            this.dueDescription.setText(item.getDueDescription());
            if (item.getExpired()) {
                this.statusIcon.setVisibility(0);
                ImageView imageView = this.statusIcon;
                imageView.setColorFilter(ContextCompat.getColor(imageView.getContext(), R.color.reminer_item_status_expired), PorterDuff.Mode.SRC_ATOP);
            } else {
                this.statusIcon.setVisibility(8);
                this.itemView.setClickable(false);
            }
            this.arrowIcon.setVisibility(8);
        }
    }
}
