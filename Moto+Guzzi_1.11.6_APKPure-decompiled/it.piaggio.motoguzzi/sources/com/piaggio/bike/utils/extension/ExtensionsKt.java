package com.piaggio.bike.utils.extension;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.olingo.odata2.core.debug.ODataDebugResponseWrapper;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a>\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0004\u0018\u0001H\u00022!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\u0010\t\u001a \u0010\n\u001a\u00020\u0001*\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0086\bø\u0001\u0000\u001aR\u0010\n\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0004\u0018\u0001H\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\r\u001aR\u0010\u000e\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0004\u0018\u0001H\u00022!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001aT\u0010\u0012\u001a\u0004\u0018\u0001H\u0002\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0004\u0018\u0001H\u00022!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0013\u001aA\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00030\u0015\"\u0004\u0018\u00010\u00032\u001c\u0010\u0004\u001a\u0018\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00030\u0015\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\u0010\u0016\u001a*\u0010\u0017\u001a\n \u0018*\u0004\u0018\u0001H\u0002H\u0002\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0086\b¢\u0006\u0002\u0010\u001c\u001a\"\u0010\u0017\u001a\u0002H\u0002\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0086\b¢\u0006\u0002\u0010\u001f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, d2 = {"whenNotNull", "", ExifInterface.GPS_DIRECTION_TRUE, "", "f", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "it", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "whenNull", "Lkotlin/Function0;", "f2", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "letOrNull", "block1", "block2", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "applyOrNull", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "args", "", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "fromJson", "kotlin.jvm.PlatformType", "Lcom/google/gson/Gson;", ODataDebugResponseWrapper.ODATA_DEBUG_JSON, "", "(Lcom/google/gson/Gson;Ljava/lang/String;)Ljava/lang/Object;", "inputStream", "Ljava/io/InputStream;", "(Lcom/google/gson/Gson;Ljava/io/InputStream;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ExtensionsKt {
    public static final <T> void whenNotNull(T t, Function1<? super T, Unit> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        if (t != null) {
            f.invoke(t);
        }
    }

    public static final void whenNull(Object obj, Function0<Unit> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        if (obj == null) {
            f.invoke();
        }
    }

    public static final <T> void whenNull(T t, Function0<Unit> f, Function1<? super T, Unit> f2) {
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(f2, "f2");
        if (t == null) {
            f.invoke();
        } else {
            f2.invoke(t);
        }
    }

    public static final <T> void letOrNull(T t, Function1<? super T, Unit> block1, Function0<Unit> block2) {
        Intrinsics.checkNotNullParameter(block1, "block1");
        Intrinsics.checkNotNullParameter(block2, "block2");
        if (t != null) {
            block1.invoke(t);
        } else {
            block2.invoke();
        }
    }

    public static final <T> T applyOrNull(T t, Function1<? super T, Unit> block1, Function0<Unit> block2) {
        Intrinsics.checkNotNullParameter(block1, "block1");
        Intrinsics.checkNotNullParameter(block2, "block2");
        if (t != null) {
            block1.invoke(t);
            return t;
        }
        block2.invoke();
        return t;
    }

    public static final void whenNotNull(Object[] args, Function1<? super Object[], Unit> f) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(f, "f");
        for (Object obj : args) {
            if (obj == null) {
                return;
            }
        }
        f.invoke(args);
    }

    public static final /* synthetic */ <T> T fromJson(Gson gson, String json) {
        Intrinsics.checkNotNullParameter(gson, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.needClassReification();
        return (T) gson.fromJson(json, new TypeToken<T>() { // from class: com.piaggio.bike.utils.extension.ExtensionsKt.fromJson.1
        }.getType());
    }

    public static final /* synthetic */ <T> T fromJson(Gson gson, InputStream inputStream) {
        Intrinsics.checkNotNullParameter(gson, "<this>");
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Intrinsics.needClassReification();
            return (T) gson.fromJson(text, new TypeToken<T>() { // from class: com.piaggio.bike.utils.extension.ExtensionsKt$fromJson$$inlined$fromJson$1
            }.getType());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }
}
