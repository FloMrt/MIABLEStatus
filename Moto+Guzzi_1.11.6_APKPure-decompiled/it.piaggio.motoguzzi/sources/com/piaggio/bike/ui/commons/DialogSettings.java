package com.piaggio.bike.ui.commons;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: Dialogs.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010!\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001e\u0010$\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010\u001fR\u001e\u0010'\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR\u001e\u0010*\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010\u001fR\u001a\u0010-\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0015\"\u0004\b.\u0010\u0017R\u001a\u0010/\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\u0017R\u001a\u00101\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\r\"\u0004\b3\u0010\u000fR\u001c\u00104\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\r\"\u0004\b6\u0010\u000fR\"\u00107\u001a\n\u0012\u0004\u0012\u000209\u0018\u000108X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010>\u001a\n\u0012\u0004\u0012\u000209\u0018\u000108X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010;\"\u0004\b@\u0010=R\"\u0010A\u001a\n\u0012\u0004\u0012\u000209\u0018\u000108X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010;\"\u0004\bC\u0010=R\u001e\u0010D\u001a\u0004\u0018\u00010EX\u0086\u000e¢\u0006\u0010\n\u0002\u0010J\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006L"}, d2 = {"Lcom/piaggio/bike/ui/commons/DialogSettings;", "", "<init>", "()V", "type", "Lcom/piaggio/bike/ui/commons/DialogSettings$Type;", "getType", "()Lcom/piaggio/bike/ui/commons/DialogSettings$Type;", "setType", "(Lcom/piaggio/bike/ui/commons/DialogSettings$Type;)V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage", "isShowIcon", "", "()Z", "setShowIcon", "(Z)V", "isVerticalButton", "setVerticalButton", "iconColor", "", "getIconColor", "()Ljava/lang/Integer;", "setIconColor", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "titleColor", "getTitleColor", "setTitleColor", "messageColor", "getMessageColor", "setMessageColor", "positiveButtonColor", "getPositiveButtonColor", "setPositiveButtonColor", "negativeButtonColor", "getNegativeButtonColor", "setNegativeButtonColor", "isBoldPositiveButton", "setBoldPositiveButton", "isBoldNegativeButton", "setBoldNegativeButton", "positiveButtonLabel", "getPositiveButtonLabel", "setPositiveButtonLabel", "negativeButtonLabel", "getNegativeButtonLabel", "setNegativeButtonLabel", "dismissCallback", "Lkotlin/Function0;", "", "getDismissCallback", "()Lkotlin/jvm/functions/Function0;", "setDismissCallback", "(Lkotlin/jvm/functions/Function0;)V", "positiveButtonCallback", "getPositiveButtonCallback", "setPositiveButtonCallback", "negativeButtonCallback", "getNegativeButtonCallback", "setNegativeButtonCallback", "autoHideAfterDelay", "", "getAutoHideAfterDelay", "()Ljava/lang/Long;", "setAutoHideAfterDelay", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", XmlMetadataConstants.EDM_TYPE, "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DialogSettings {
    private Long autoHideAfterDelay;
    private Function0<Unit> dismissCallback;
    private Integer iconColor;
    private boolean isVerticalButton;
    private Integer messageColor;
    private Function0<Unit> negativeButtonCallback;
    private Integer negativeButtonColor;
    private String negativeButtonLabel;
    private Function0<Unit> positiveButtonCallback;
    private Integer positiveButtonColor;
    private Integer titleColor;
    private Type type = Type.INFO;
    private String title = "";
    private String message = "";
    private boolean isShowIcon = true;
    private boolean isBoldPositiveButton = true;
    private boolean isBoldNegativeButton = true;
    private String positiveButtonLabel = "";

    /* JADX INFO: compiled from: Dialogs.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/piaggio/bike/ui/commons/DialogSettings$Type;", "", "<init>", "(Ljava/lang/String;I)V", "INFO", "WARNING", "ERROR", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        INFO,
        WARNING,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public final Type getType() {
        return this.type;
    }

    public final void setType(Type type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.type = type;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    /* JADX INFO: renamed from: isShowIcon, reason: from getter */
    public final boolean getIsShowIcon() {
        return this.isShowIcon;
    }

    public final void setShowIcon(boolean z) {
        this.isShowIcon = z;
    }

    /* JADX INFO: renamed from: isVerticalButton, reason: from getter */
    public final boolean getIsVerticalButton() {
        return this.isVerticalButton;
    }

    public final void setVerticalButton(boolean z) {
        this.isVerticalButton = z;
    }

    public final Integer getIconColor() {
        return this.iconColor;
    }

    public final void setIconColor(Integer num) {
        this.iconColor = num;
    }

    public final Integer getTitleColor() {
        return this.titleColor;
    }

    public final void setTitleColor(Integer num) {
        this.titleColor = num;
    }

    public final Integer getMessageColor() {
        return this.messageColor;
    }

    public final void setMessageColor(Integer num) {
        this.messageColor = num;
    }

    public final Integer getPositiveButtonColor() {
        return this.positiveButtonColor;
    }

    public final void setPositiveButtonColor(Integer num) {
        this.positiveButtonColor = num;
    }

    public final Integer getNegativeButtonColor() {
        return this.negativeButtonColor;
    }

    public final void setNegativeButtonColor(Integer num) {
        this.negativeButtonColor = num;
    }

    /* JADX INFO: renamed from: isBoldPositiveButton, reason: from getter */
    public final boolean getIsBoldPositiveButton() {
        return this.isBoldPositiveButton;
    }

    public final void setBoldPositiveButton(boolean z) {
        this.isBoldPositiveButton = z;
    }

    /* JADX INFO: renamed from: isBoldNegativeButton, reason: from getter */
    public final boolean getIsBoldNegativeButton() {
        return this.isBoldNegativeButton;
    }

    public final void setBoldNegativeButton(boolean z) {
        this.isBoldNegativeButton = z;
    }

    public final String getPositiveButtonLabel() {
        return this.positiveButtonLabel;
    }

    public final void setPositiveButtonLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.positiveButtonLabel = str;
    }

    public final String getNegativeButtonLabel() {
        return this.negativeButtonLabel;
    }

    public final void setNegativeButtonLabel(String str) {
        this.negativeButtonLabel = str;
    }

    public final Function0<Unit> getDismissCallback() {
        return this.dismissCallback;
    }

    public final void setDismissCallback(Function0<Unit> function0) {
        this.dismissCallback = function0;
    }

    public final Function0<Unit> getPositiveButtonCallback() {
        return this.positiveButtonCallback;
    }

    public final void setPositiveButtonCallback(Function0<Unit> function0) {
        this.positiveButtonCallback = function0;
    }

    public final Function0<Unit> getNegativeButtonCallback() {
        return this.negativeButtonCallback;
    }

    public final void setNegativeButtonCallback(Function0<Unit> function0) {
        this.negativeButtonCallback = function0;
    }

    public final Long getAutoHideAfterDelay() {
        return this.autoHideAfterDelay;
    }

    public final void setAutoHideAfterDelay(Long l) {
        this.autoHideAfterDelay = l;
    }
}
