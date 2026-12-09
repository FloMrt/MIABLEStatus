package com.piaggio.bike.utils.extension;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: FlowExtension.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"safeOffer", "", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/SendChannel;", "value", "(Lkotlinx/coroutines/channels/SendChannel;Ljava/lang/Object;)Z", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FlowExtensionKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <E> boolean safeOffer(SendChannel<? super E> sendChannel, E e) {
        boolean zM2916isSuccessimpl;
        Intrinsics.checkNotNullParameter(sendChannel, "<this>");
        if (sendChannel.isClosedForSend()) {
            return false;
        }
        try {
            zM2916isSuccessimpl = ChannelResult.m2916isSuccessimpl(sendChannel.mo2891trySendJP2dKIU(e));
        } catch (CancellationException unused) {
            zM2916isSuccessimpl = false;
        }
        return zM2916isSuccessimpl;
    }
}
