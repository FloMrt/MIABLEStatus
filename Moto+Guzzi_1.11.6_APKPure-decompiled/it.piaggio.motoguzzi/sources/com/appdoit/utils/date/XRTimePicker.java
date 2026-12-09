package com.appdoit.utils.date;

import android.app.TimePickerDialog;
import android.content.Context;
import android.widget.TimePicker;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: XRTimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000726\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00050\t¨\u0006\u000f"}, d2 = {"Lcom/appdoit/utils/date/XRTimePicker;", "", "<init>", "()V", "openTimePicker", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onTimeAvailable", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "hour", "minute", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class XRTimePicker {
    public static final XRTimePicker INSTANCE = new XRTimePicker();

    private XRTimePicker() {
    }

    public final void openTimePicker(Context context, final Function2<? super Integer, ? super Integer, Unit> onTimeAvailable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onTimeAvailable, "onTimeAvailable");
        Calendar calendar = Calendar.getInstance();
        new TimePickerDialog(context, new TimePickerDialog.OnTimeSetListener() { // from class: com.appdoit.utils.date.XRTimePicker$$ExternalSyntheticLambda0
            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public final void onTimeSet(TimePicker timePicker, int i, int i2) {
                XRTimePicker.openTimePicker$lambda$0(onTimeAvailable, timePicker, i, i2);
            }
        }, calendar.get(11), calendar.get(12), true).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openTimePicker$lambda$0(Function2 function2, TimePicker timePicker, int i, int i2) {
        function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
    }
}
