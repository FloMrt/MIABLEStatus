package com.piaggio.bike.ui.sos.contact.adapter;

import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.piaggio.bike.R;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.databinding.ItemSosContactBinding;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosContactViewHolder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013J\u0012\u0010\u0014\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0012\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002J!\u0010\u0019\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/piaggio/bike/ui/sos/contact/adapter/SosContactViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "showOptionButton", "", "onClickOptionListener", "Lkotlin/Function2;", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "", "", "<init>", "(Landroid/view/View;ZLkotlin/jvm/functions/Function2;)V", "viewBinding", "Lcom/piaggio/bike/databinding/ItemSosContactBinding;", "bindData", "item", "bindStatus", "status", "Lcom/piaggio/bike/ui/sos/model/SosConnection$Status;", "bindName", "name", "", "bindEmail", "email", "bindPhoneNumberAndPrimaryContact", "phoneNumber", "primaryContact", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "bindPhoneNumberAndRelationship", "relationship", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosContactViewHolder extends RecyclerView.ViewHolder {
    private final Function2<SosConnection, Integer, Unit> onClickOptionListener;
    private final boolean showOptionButton;
    private ItemSosContactBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SosContactViewHolder(View itemView, boolean z, Function2<? super SosConnection, ? super Integer, Unit> function2) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.showOptionButton = z;
        this.onClickOptionListener = function2;
        ItemSosContactBinding itemSosContactBindingBind = ItemSosContactBinding.bind(itemView);
        Intrinsics.checkNotNullExpressionValue(itemSosContactBindingBind, "bind(...)");
        this.viewBinding = itemSosContactBindingBind;
    }

    public final void bindData(final SosConnection item) {
        Intrinsics.checkNotNullParameter(item, "item");
        bindStatus(item.getStatus());
        bindName(item.getRecipientName());
        bindEmail(item.getRecipientEmail());
        bindPhoneNumberAndPrimaryContact(item.getRecipientPhone(), item.getPrimaryContact());
        ImageButton imageButton = this.viewBinding.imbOption;
        Intrinsics.checkNotNull(imageButton);
        ImageButton imageButton2 = imageButton;
        imageButton2.setVisibility(this.showOptionButton ? 0 : 8);
        ViewExtensionKt.expandClickArea$default(imageButton2, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        ViewExt__ViewExtKt.singleClick$default(imageButton2, false, new Function1() { // from class: com.piaggio.bike.ui.sos.contact.adapter.SosContactViewHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SosContactViewHolder.bindData$lambda$0$0(this.f$0, item, (View) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindData$lambda$0$0(SosContactViewHolder sosContactViewHolder, SosConnection sosConnection, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function2<SosConnection, Integer, Unit> function2 = sosContactViewHolder.onClickOptionListener;
        if (function2 != null) {
            function2.invoke(sosConnection, Integer.valueOf(sosContactViewHolder.getBindingAdapterPosition()));
        }
        return Unit.INSTANCE;
    }

    public final void bindStatus(SosConnection.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (this.showOptionButton) {
            if (Intrinsics.areEqual(status, SosConnection.Status.Accepted.INSTANCE)) {
                this.viewBinding.imvStatus.setImageResource(R.drawable.ic_accepted_request);
                return;
            } else if (Intrinsics.areEqual(status, SosConnection.Status.Declined.INSTANCE)) {
                this.viewBinding.imvStatus.setImageResource(R.drawable.ic_rejected_request);
                return;
            } else {
                if (!Intrinsics.areEqual(status, SosConnection.Status.Pending.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.viewBinding.imvStatus.setImageResource(R.drawable.ic_pending_request);
                return;
            }
        }
        this.viewBinding.imvStatus.setImageResource(R.drawable.ic_helmet);
    }

    private final void bindName(String name) {
        this.viewBinding.tvName.setText(name);
    }

    private final void bindEmail(String email) {
        this.viewBinding.tvEmail.setText(email);
    }

    private final void bindPhoneNumberAndPrimaryContact(String phoneNumber, Boolean primaryContact) {
        String str = phoneNumber;
        if (str != null && str.length() != 0 && Intrinsics.areEqual((Object) primaryContact, (Object) true)) {
            TextView textView = this.viewBinding.tvPhoneNumber;
            textView.setText(str);
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            TextView textView2 = this.viewBinding.tvPrimaryContact;
            Intrinsics.checkNotNull(textView2);
            textView2.setVisibility(0);
            TextView tvDivider = this.viewBinding.tvDivider;
            Intrinsics.checkNotNullExpressionValue(tvDivider, "tvDivider");
            tvDivider.setVisibility(0);
            return;
        }
        TextView tvPhoneNumber = this.viewBinding.tvPhoneNumber;
        Intrinsics.checkNotNullExpressionValue(tvPhoneNumber, "tvPhoneNumber");
        tvPhoneNumber.setVisibility(8);
        TextView tvPrimaryContact = this.viewBinding.tvPrimaryContact;
        Intrinsics.checkNotNullExpressionValue(tvPrimaryContact, "tvPrimaryContact");
        tvPrimaryContact.setVisibility(8);
        TextView tvDivider2 = this.viewBinding.tvDivider;
        Intrinsics.checkNotNullExpressionValue(tvDivider2, "tvDivider");
        tvDivider2.setVisibility(8);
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
            TextView textView2 = this.viewBinding.tvPrimaryContact;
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
            TextView tvPrimaryContact = this.viewBinding.tvPrimaryContact;
            Intrinsics.checkNotNullExpressionValue(tvPrimaryContact, "tvPrimaryContact");
            tvPrimaryContact.setVisibility(8);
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
            TextView textView3 = this.viewBinding.tvPrimaryContact;
            Intrinsics.checkNotNull(textView3);
            textView3.setVisibility(0);
            return;
        }
        String str4 = relationship;
        if (str4 == null || str4.length() == 0) {
            TextView tvPrimaryContact2 = this.viewBinding.tvPrimaryContact;
            Intrinsics.checkNotNullExpressionValue(tvPrimaryContact2, "tvPrimaryContact");
            tvPrimaryContact2.setVisibility(8);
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
