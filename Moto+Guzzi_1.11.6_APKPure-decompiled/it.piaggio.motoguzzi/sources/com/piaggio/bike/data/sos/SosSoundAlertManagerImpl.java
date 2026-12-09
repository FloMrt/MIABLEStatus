package com.piaggio.bike.data.sos;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.media.MediaPlayer;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.data.sos.model.SosSendingEventState;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: SosSoundAlertManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/data/sos/SosSoundAlertManagerImpl;", "Lcom/piaggio/bike/data/sos/SosSoundAlertManager;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "sosManager", "Lcom/piaggio/bike/data/sos/SosManager;", "<init>", "(Landroid/content/Context;Lcom/piaggio/bike/data/sos/SosManager;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "observeSosSendingEventJob", "Lkotlinx/coroutines/Job;", "mediaPlayer", "Landroid/media/MediaPlayer;", "observeSosSendingEvent", "", "playAlertSound", "stopAlertSound", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosSoundAlertManagerImpl implements SosSoundAlertManager {
    private final Context context;
    private MediaPlayer mediaPlayer;
    private Job observeSosSendingEventJob;
    private CoroutineScope scope;
    private final SosManager sosManager;

    @Inject
    public SosSoundAlertManagerImpl(@ApplicationContext Context context, SosManager sosManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sosManager, "sosManager");
        this.context = context;
        this.sosManager = sosManager;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
    }

    @Override // com.piaggio.bike.data.sos.SosSoundAlertManager
    public void observeSosSendingEvent() {
        if (this.observeSosSendingEventJob != null) {
            return;
        }
        this.observeSosSendingEventJob = FlowKt.launchIn(FlowKt.onEach(this.sosManager.getSosSendingEventObserver(), new AnonymousClass1(null)), this.scope);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosSoundAlertManagerImpl$observeSosSendingEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosSoundAlertManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/data/sos/model/SosSendingEventState;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.sos.SosSoundAlertManagerImpl$observeSosSendingEvent$1", f = "SosSoundAlertManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<SosSendingEventState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SosSoundAlertManagerImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosSendingEventState sosSendingEventState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(sosSendingEventState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SosSendingEventState sosSendingEventState = (SosSendingEventState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (sosSendingEventState instanceof SosSendingEventState.Countdown) {
                int remainingSeconds = ((SosSendingEventState.Countdown) sosSendingEventState).getRemainingSeconds();
                if (remainingSeconds == 0) {
                    SosSoundAlertManagerImpl.this.stopAlertSound();
                    Job job = SosSoundAlertManagerImpl.this.observeSosSendingEventJob;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    SosSoundAlertManagerImpl.this.observeSosSendingEventJob = null;
                } else if (remainingSeconds == 30) {
                    SosSoundAlertManagerImpl.this.playAlertSound();
                }
            } else if (sosSendingEventState instanceof SosSendingEventState.Cancelled) {
                SosSoundAlertManagerImpl.this.stopAlertSound();
                Job job2 = SosSoundAlertManagerImpl.this.observeSosSendingEventJob;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                SosSoundAlertManagerImpl.this.observeSosSendingEventJob = null;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playAlertSound() {
        AssetManager assets;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        FileDescriptor fileDescriptor;
        if (this.mediaPlayer != null || (assets = this.context.getAssets()) == null || (assetFileDescriptorOpenFd = assets.openFd("sos_alert.wav")) == null || (fileDescriptor = assetFileDescriptorOpenFd.getFileDescriptor()) == null) {
            return;
        }
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setLooping(true);
            mediaPlayer.setVolume(1.0f, 1.0f);
            mediaPlayer.setDataSource(fileDescriptor, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            mediaPlayer.prepareAsync();
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.piaggio.bike.data.sos.SosSoundAlertManagerImpl$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    mediaPlayer2.start();
                }
            });
        } catch (IOException e) {
            Timber.INSTANCE.e(e);
        }
        this.mediaPlayer = mediaPlayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopAlertSound() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        this.mediaPlayer = null;
    }
}
