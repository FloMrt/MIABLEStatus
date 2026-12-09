package com.piaggio.bike.ui.navigator.main.searchview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.widget.SearchView;
import com.appdoit.utils.device.XRDisplayUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: NavigatorSearchView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R(\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/searchview/NavigatorSearchView;", "Landroidx/appcompat/widget/SearchView;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onActionButtonClickListener", "Lkotlin/Function0;", "", "getOnActionButtonClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnActionButtonClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onQueryTextFocusChangeListener", "getOnQueryTextFocusChangeListener", "setOnQueryTextFocusChangeListener", "onQueryTextChangeListener", "Lkotlin/Function1;", "", "getOnQueryTextChangeListener", "()Lkotlin/jvm/functions/Function1;", "setOnQueryTextChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "onQueryTextSubmitListener", "getOnQueryTextSubmitListener", "setOnQueryTextSubmitListener", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorSearchView extends SearchView {
    private Function0<Unit> onActionButtonClickListener;
    private Function1<? super String, Unit> onQueryTextChangeListener;
    private Function0<Unit> onQueryTextFocusChangeListener;
    private Function1<? super String, Unit> onQueryTextSubmitListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigatorSearchView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigatorSearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigatorSearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ((EditText) findViewById(R.id.search_src_text)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.piaggio.bike.ui.navigator.main.searchview.NavigatorSearchView$$ExternalSyntheticLambda0
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                return NavigatorSearchView._init_$lambda$0(this.f$0, textView, i2, keyEvent);
            }
        });
        setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.piaggio.bike.ui.navigator.main.searchview.NavigatorSearchView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                NavigatorSearchView._init_$lambda$1(this.f$0, view, z);
            }
        });
        setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.piaggio.bike.ui.navigator.main.searchview.NavigatorSearchView.3
            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String newText) {
                Function1<String, Unit> onQueryTextChangeListener;
                String str = newText;
                if (str == null || str.length() == 0 || (onQueryTextChangeListener = NavigatorSearchView.this.getOnQueryTextChangeListener()) == null) {
                    return true;
                }
                Intrinsics.checkNotNull(newText);
                onQueryTextChangeListener.invoke(newText);
                return true;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String query) {
                Function1<String, Unit> onQueryTextSubmitListener;
                XRDisplayUtils.INSTANCE.hideSoftInput(NavigatorSearchView.this);
                if (query == null || (onQueryTextSubmitListener = NavigatorSearchView.this.getOnQueryTextSubmitListener()) == null) {
                    return true;
                }
                onQueryTextSubmitListener.invoke(query);
                return true;
            }
        });
    }

    public /* synthetic */ NavigatorSearchView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final Function0<Unit> getOnActionButtonClickListener() {
        return this.onActionButtonClickListener;
    }

    public final void setOnActionButtonClickListener(Function0<Unit> function0) {
        this.onActionButtonClickListener = function0;
    }

    public final Function0<Unit> getOnQueryTextFocusChangeListener() {
        return this.onQueryTextFocusChangeListener;
    }

    public final void setOnQueryTextFocusChangeListener(Function0<Unit> function0) {
        this.onQueryTextFocusChangeListener = function0;
    }

    public final Function1<String, Unit> getOnQueryTextChangeListener() {
        return this.onQueryTextChangeListener;
    }

    public final void setOnQueryTextChangeListener(Function1<? super String, Unit> function1) {
        this.onQueryTextChangeListener = function1;
    }

    public final Function1<String, Unit> getOnQueryTextSubmitListener() {
        return this.onQueryTextSubmitListener;
    }

    public final void setOnQueryTextSubmitListener(Function1<? super String, Unit> function1) {
        this.onQueryTextSubmitListener = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(NavigatorSearchView navigatorSearchView, TextView textView, int i, KeyEvent keyEvent) {
        if (i != navigatorSearchView.getImeOptions()) {
            return false;
        }
        Function0<Unit> function0 = navigatorSearchView.onActionButtonClickListener;
        if (function0 == null) {
            return true;
        }
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(NavigatorSearchView navigatorSearchView, View view, boolean z) {
        Function0<Unit> function0;
        CharSequence query = navigatorSearchView.getQuery();
        Intrinsics.checkNotNullExpressionValue(query, "getQuery(...)");
        if (query.length() == 0 && navigatorSearchView.getVisibility() == 0 && (function0 = navigatorSearchView.onQueryTextFocusChangeListener) != null) {
            function0.invoke();
        }
    }
}
