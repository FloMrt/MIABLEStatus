package com.piaggio.bike.utils;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadarAudioAlertManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0015J\u0014\u0010\u0018\u001a\u00020\u0015*\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\n \u0006*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0006*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/utils/RadarAudioAlertManager;", "", "<init>", "()V", "leftBeepAlertMediaPlayer", "Landroid/media/MediaPlayer;", "kotlin.jvm.PlatformType", "rightBeepAlertMediaPlayer", "fastAlertMediaPlayer", "isBuzzerEnabled", "", "()Z", "setBuzzerEnabled", "(Z)V", "audioAttr", "Landroid/media/AudioAttributes;", "focusRequest", "Landroid/media/AudioFocusRequest;", "audioManager", "Landroid/media/AudioManager;", "blindSpotWarningLeft", "", "blindSpotWarningRight", "collisionWarning", "setSide", "side", "Lcom/piaggio/bike/utils/RadarAudioAlertManager$SIDE;", "SIDE", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RadarAudioAlertManager {
    public static final RadarAudioAlertManager INSTANCE = new RadarAudioAlertManager();
    private static final AudioAttributes audioAttr;
    private static final AudioManager audioManager;
    private static final MediaPlayer fastAlertMediaPlayer;
    private static final AudioFocusRequest focusRequest;
    private static boolean isBuzzerEnabled;
    private static final MediaPlayer leftBeepAlertMediaPlayer;
    private static final MediaPlayer rightBeepAlertMediaPlayer;

    /* JADX INFO: compiled from: RadarAudioAlertManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/piaggio/bike/utils/RadarAudioAlertManager$SIDE;", "", "<init>", "(Ljava/lang/String;I)V", "LEFT", "RIGHT", "BOTH", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum SIDE {
        LEFT,
        RIGHT,
        BOTH;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<SIDE> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: RadarAudioAlertManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SIDE.values().length];
            try {
                iArr[SIDE.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SIDE.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SIDE.BOTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private RadarAudioAlertManager() {
    }

    static {
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(PiaggioApplication.INSTANCE.getInstance().getApplicationContext(), R.raw.warning_sound);
        leftBeepAlertMediaPlayer = mediaPlayerCreate;
        MediaPlayer mediaPlayerCreate2 = MediaPlayer.create(PiaggioApplication.INSTANCE.getInstance().getApplicationContext(), R.raw.warning_sound);
        rightBeepAlertMediaPlayer = mediaPlayerCreate2;
        MediaPlayer mediaPlayerCreate3 = MediaPlayer.create(PiaggioApplication.INSTANCE.getInstance().getApplicationContext(), R.raw.warning_sound_fast);
        fastAlertMediaPlayer = mediaPlayerCreate3;
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(4).setContentType(4).setFlags(1).build();
        audioAttr = audioAttributesBuild;
        focusRequest = new AudioFocusRequest.Builder(3).setAudioAttributes(audioAttributesBuild).setAcceptsDelayedFocusGain(false).setWillPauseWhenDucked(false).build();
        Object systemService = PiaggioApplication.INSTANCE.getInstance().getApplicationContext().getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        audioManager = (AudioManager) systemService;
        mediaPlayerCreate.setAudioAttributes(audioAttributesBuild);
        mediaPlayerCreate2.setAudioAttributes(audioAttributesBuild);
        mediaPlayerCreate3.setAudioAttributes(audioAttributesBuild);
    }

    public final boolean isBuzzerEnabled() {
        return isBuzzerEnabled;
    }

    public final void setBuzzerEnabled(boolean z) {
        isBuzzerEnabled = z;
    }

    public final void blindSpotWarningLeft() {
        if (isBuzzerEnabled) {
            MediaPlayer leftBeepAlertMediaPlayer2 = leftBeepAlertMediaPlayer;
            if (leftBeepAlertMediaPlayer2.isPlaying() || fastAlertMediaPlayer.isPlaying()) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(leftBeepAlertMediaPlayer2, "leftBeepAlertMediaPlayer");
            setSide(leftBeepAlertMediaPlayer2, SIDE.LEFT);
            audioManager.requestAudioFocus(focusRequest);
            leftBeepAlertMediaPlayer2.start();
            leftBeepAlertMediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.piaggio.bike.utils.RadarAudioAlertManager$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    RadarAudioAlertManager.blindSpotWarningLeft$lambda$0(mediaPlayer);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void blindSpotWarningLeft$lambda$0(MediaPlayer mediaPlayer) {
        audioManager.abandonAudioFocusRequest(focusRequest);
    }

    public final void blindSpotWarningRight() {
        if (isBuzzerEnabled) {
            MediaPlayer rightBeepAlertMediaPlayer2 = rightBeepAlertMediaPlayer;
            if (rightBeepAlertMediaPlayer2.isPlaying() || fastAlertMediaPlayer.isPlaying()) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(rightBeepAlertMediaPlayer2, "rightBeepAlertMediaPlayer");
            setSide(rightBeepAlertMediaPlayer2, SIDE.RIGHT);
            audioManager.requestAudioFocus(focusRequest);
            rightBeepAlertMediaPlayer2.start();
            rightBeepAlertMediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.piaggio.bike.utils.RadarAudioAlertManager$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    RadarAudioAlertManager.blindSpotWarningRight$lambda$0(mediaPlayer);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void blindSpotWarningRight$lambda$0(MediaPlayer mediaPlayer) {
        audioManager.abandonAudioFocusRequest(focusRequest);
    }

    public final void collisionWarning() {
        if (isBuzzerEnabled) {
            MediaPlayer fastAlertMediaPlayer2 = fastAlertMediaPlayer;
            if (fastAlertMediaPlayer2.isPlaying()) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(fastAlertMediaPlayer2, "fastAlertMediaPlayer");
            setSide(fastAlertMediaPlayer2, SIDE.BOTH);
            audioManager.requestAudioFocus(focusRequest);
            fastAlertMediaPlayer2.start();
            fastAlertMediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.piaggio.bike.utils.RadarAudioAlertManager$$ExternalSyntheticLambda2
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    RadarAudioAlertManager.collisionWarning$lambda$0(mediaPlayer);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void collisionWarning$lambda$0(MediaPlayer mediaPlayer) {
        audioManager.abandonAudioFocusRequest(focusRequest);
    }

    private final void setSide(MediaPlayer mediaPlayer, SIDE side) {
        int i = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
        if (i == 1) {
            mediaPlayer.setVolume(1.0f, 0.0f);
        } else if (i == 2) {
            mediaPlayer.setVolume(0.0f, 1.0f);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }
}
