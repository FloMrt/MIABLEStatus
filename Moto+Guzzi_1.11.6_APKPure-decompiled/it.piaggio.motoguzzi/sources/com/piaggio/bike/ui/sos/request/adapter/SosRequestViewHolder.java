package com.piaggio.bike.ui.sos.request.adapter;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.piaggio.bike.databinding.ItemSosRequestBinding;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosRequestViewHolder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0012\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002J\u001c\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/ui/sos/request/adapter/SosRequestViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "onClickAcceptListener", "Lkotlin/Function1;", "", "", "onClickDenyListener", "onClickDeleteListener", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "viewBinding", "Lcom/piaggio/bike/databinding/ItemSosRequestBinding;", "bindData", "item", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "bindStatus", "status", "Lcom/piaggio/bike/ui/sos/model/SosConnection$Status;", "bindName", "name", "", "bindEmail", "email", "bindPhoneNumberAndRelationship", "phoneNumber", "relationship", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosRequestViewHolder extends RecyclerView.ViewHolder {
    private ItemSosRequestBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SosRequestViewHolder(View itemView, final Function1<? super Integer, Unit> function1, final Function1<? super Integer, Unit> function2, final Function1<? super Integer, Unit> function3) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ItemSosRequestBinding itemSosRequestBindingBind = ItemSosRequestBinding.bind(itemView);
        Intrinsics.checkNotNullExpressionValue(itemSosRequestBindingBind, "bind(...)");
        this.viewBinding = itemSosRequestBindingBind;
        ImageButton imageButton = itemSosRequestBindingBind.imbAccept;
        Intrinsics.checkNotNull(imageButton);
        ViewExtensionKt.expandClickArea$default(imageButton, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.request.adapter.SosRequestViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SosRequestViewHolder.lambda$0$0(function1, this, view);
            }
        });
        ImageButton imageButton2 = this.viewBinding.imbDeny;
        Intrinsics.checkNotNull(imageButton2);
        ViewExtensionKt.expandClickArea(imageButton2, 8.0f, 8.0f, 8.0f, 8.0f);
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.request.adapter.SosRequestViewHolder$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SosRequestViewHolder.lambda$1$0(function2, this, view);
            }
        });
        ImageButton imageButton3 = this.viewBinding.imbDelete;
        Intrinsics.checkNotNull(imageButton3);
        ViewExtensionKt.expandClickArea(imageButton3, 8.0f, 8.0f, 8.0f, 8.0f);
        imageButton3.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.request.adapter.SosRequestViewHolder$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SosRequestViewHolder.lambda$2$0(function3, this, view);
            }
        });
    }

    static final void lambda$0$0(Function1 function1, SosRequestViewHolder sosRequestViewHolder, View view) {
        if (function1 != null) {
            function1.invoke(Integer.valueOf(sosRequestViewHolder.getBindingAdapterPosition()));
        }
    }

    static final void lambda$1$0(Function1 function1, SosRequestViewHolder sosRequestViewHolder, View view) {
        if (function1 != null) {
            function1.invoke(Integer.valueOf(sosRequestViewHolder.getBindingAdapterPosition()));
        }
    }

    static final void lambda$2$0(Function1 function1, SosRequestViewHolder sosRequestViewHolder, View view) {
        if (function1 != null) {
            function1.invoke(Integer.valueOf(sosRequestViewHolder.getBindingAdapterPosition()));
        }
    }

    public final void bindData(SosConnection item) {
        Intrinsics.checkNotNullParameter(item, "item");
        bindStatus(item.getStatus());
        bindName(item.getSenderName());
        bindEmail(item.getSenderEmail());
    }

    private final void bindStatus(SosConnection.Status status) {
        if (Intrinsics.areEqual(status, SosConnection.Status.Pending.INSTANCE)) {
            TextView tvEmail = this.viewBinding.tvEmail;
            Intrinsics.checkNotNullExpressionValue(tvEmail, "tvEmail");
            ViewExtensionKt.hide(tvEmail);
            LinearLayout layoutPhoneNumber = this.viewBinding.layoutPhoneNumber;
            Intrinsics.checkNotNullExpressionValue(layoutPhoneNumber, "layoutPhoneNumber");
            ViewExtensionKt.hide(layoutPhoneNumber);
            TextView tvDescription = this.viewBinding.tvDescription;
            Intrinsics.checkNotNullExpressionValue(tvDescription, "tvDescription");
            ViewExtensionKt.show(tvDescription);
            LinearLayout layoutButtons = this.viewBinding.layoutButtons;
            Intrinsics.checkNotNullExpressionValue(layoutButtons, "layoutButtons");
            ViewExtensionKt.show(layoutButtons);
            ImageButton imbDelete = this.viewBinding.imbDelete;
            Intrinsics.checkNotNullExpressionValue(imbDelete, "imbDelete");
            ViewExtensionKt.hide(imbDelete);
            return;
        }
        TextView tvEmail2 = this.viewBinding.tvEmail;
        Intrinsics.checkNotNullExpressionValue(tvEmail2, "tvEmail");
        ViewExtensionKt.show(tvEmail2);
        LinearLayout layoutPhoneNumber2 = this.viewBinding.layoutPhoneNumber;
        Intrinsics.checkNotNullExpressionValue(layoutPhoneNumber2, "layoutPhoneNumber");
        ViewExtensionKt.hide(layoutPhoneNumber2);
        TextView tvDescription2 = this.viewBinding.tvDescription;
        Intrinsics.checkNotNullExpressionValue(tvDescription2, "tvDescription");
        ViewExtensionKt.hide(tvDescription2);
        LinearLayout layoutButtons2 = this.viewBinding.layoutButtons;
        Intrinsics.checkNotNullExpressionValue(layoutButtons2, "layoutButtons");
        ViewExtensionKt.hide(layoutButtons2);
        ImageButton imbDelete2 = this.viewBinding.imbDelete;
        Intrinsics.checkNotNullExpressionValue(imbDelete2, "imbDelete");
        ViewExtensionKt.show(imbDelete2);
    }

    private final void bindName(String name) {
        this.viewBinding.tvName.setText(name);
    }

    private final void bindEmail(String email) {
        this.viewBinding.tvEmail.setText(email);
    }

    private final void bindPhoneNumberAndRelationship(String phoneNumber, String relationship) {
        String str;
        String str2;
        String str3 = phoneNumber;
        if (str3 != null && str3.length() != 0 && (str2 = relationship) != null && str2.length() != 0) {
            TextView textView = this.viewBinding.tvPhoneNumber;
            textView.setText(str3);
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            TextView textView2 = this.viewBinding.tvRelationship;
            textView2.setText(str2);
            Intrinsics.checkNotNull(textView2);
            textView2.setVisibility(0);
            TextView tvDivider = this.viewBinding.tvDivider;
            Intrinsics.checkNotNullExpressionValue(tvDivider, "tvDivider");
            tvDivider.setVisibility(0);
            return;
        }
        if ((str3 == null || str3.length() == 0) && ((str = relationship) == null || str.length() == 0)) {
            TextView tvPhoneNumber = this.viewBinding.tvPhoneNumber;
            Intrinsics.checkNotNullExpressionValue(tvPhoneNumber, "tvPhoneNumber");
            tvPhoneNumber.setVisibility(8);
            TextView tvRelationship = this.viewBinding.tvRelationship;
            Intrinsics.checkNotNullExpressionValue(tvRelationship, "tvRelationship");
            tvRelationship.setVisibility(8);
            TextView tvDivider2 = this.viewBinding.tvDivider;
            Intrinsics.checkNotNullExpressionValue(tvDivider2, "tvDivider");
            tvDivider2.setVisibility(8);
            return;
        }
        if (str3 == null || str3.length() == 0) {
            TextView tvPhoneNumber2 = this.viewBinding.tvPhoneNumber;
            Intrinsics.checkNotNullExpressionValue(tvPhoneNumber2, "tvPhoneNumber");
            tvPhoneNumber2.setVisibility(8);
            TextView tvDivider3 = this.viewBinding.tvDivider;
            Intrinsics.checkNotNullExpressionValue(tvDivider3, "tvDivider");
            tvDivider3.setVisibility(8);
            TextView textView3 = this.viewBinding.tvRelationship;
            textView3.setText(relationship);
            Intrinsics.checkNotNull(textView3);
            textView3.setVisibility(0);
            return;
        }
        String str4 = relationship;
        if (str4 == null || str4.length() == 0) {
            TextView tvRelationship2 = this.viewBinding.tvRelationship;
            Intrinsics.checkNotNullExpressionValue(tvRelationship2, "tvRelationship");
            tvRelationship2.setVisibility(8);
            TextView tvDivider4 = this.viewBinding.tvDivider;
            Intrinsics.checkNotNullExpressionValue(tvDivider4, "tvDivider");
            tvDivider4.setVisibility(8);
            TextView textView4 = this.viewBinding.tvPhoneNumber;
            textView4.setText(str3);
            Intrinsics.checkNotNull(textView4);
            textView4.setVisibility(0);
        }
    }
}
