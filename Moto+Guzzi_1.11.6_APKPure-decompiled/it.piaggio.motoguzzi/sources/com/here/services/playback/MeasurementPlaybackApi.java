package com.here.services.playback;

import com.here.services.Api;
import com.here.services.HereLocationApiClient;
import com.here.services.playback.internal.PlaybackOptions;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes4.dex */
public interface MeasurementPlaybackApi {
    public static final int ALL = -1;
    public static final int CELL = 1;
    public static final int GNSS = 4;
    public static final int WIFI = 2;

    public interface Listener {

        public enum Error {
            General
        }

        void onPlaybackError(Error error);

        void onPlaybackFinished();

        void onPlaybackStarted();
    }

    public enum Mode {
        Immediate,
        Scheduling
    }

    void playback(HereLocationApiClient hereLocationApiClient, Options options, Listener listener);

    void stop(HereLocationApiClient hereLocationApiClient);

    public static class Options implements Api.Options.Optional {
        File mPlaybackFile;
        int mTechnologies = -1;
        Mode mMode = Mode.Scheduling;
        boolean mRepeat = false;
        boolean mFastforwardLongBreaks = false;

        private static boolean isSet(int i, int i2) {
            return (i & i2) == i2;
        }

        public Options(String str) throws FileNotFoundException {
            File file = new File(str);
            this.mPlaybackFile = file;
            if (file.exists()) {
                return;
            }
            throw new FileNotFoundException("file '" + str + "' does not exist!");
        }

        public Options setMode(Mode mode) {
            this.mMode = mode;
            return this;
        }

        public Options setRepeat(boolean z) {
            this.mRepeat = z;
            return this;
        }

        public Options setFastforwardLongBreaks(boolean z) {
            this.mFastforwardLongBreaks = z;
            return this;
        }

        public Options setTechnologies(int i) {
            this.mTechnologies = i;
            return this;
        }

        protected PlaybackOptions asPlaybackOptions() throws FileNotFoundException {
            return new PlaybackOptions().setMode(modeToPlaybackMode(this.mMode)).setPlaybackFile(this.mPlaybackFile.getAbsolutePath()).setRepeat(this.mRepeat).setFastForwardLongBreaks(this.mFastforwardLongBreaks).setTechnologies(technologiesToPlaybackTechnologies(this.mTechnologies));
        }

        private PlaybackOptions.Mode modeToPlaybackMode(Mode mode) {
            if (AnonymousClass1.$SwitchMap$com$here$services$playback$MeasurementPlaybackApi$Mode[mode.ordinal()] == 1) {
                return PlaybackOptions.Mode.Immediate;
            }
            return PlaybackOptions.Mode.Scheduled;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        private int technologiesToPlaybackTechnologies(int i) {
            boolean zIsSet = isSet(i, 1);
            ?? r1 = zIsSet;
            if (isSet(i, 4)) {
                r1 = (zIsSet ? 1 : 0) | 4;
            }
            return isSet(i, 2) ? r1 | 2 : r1;
        }

        public String toString() {
            return "MeasurementPlaybackApi.Options[" + this.mMode + "|repeat:" + this.mRepeat + "|ff:" + this.mFastforwardLongBreaks + "|tech:" + Integer.toHexString(this.mTechnologies) + "|" + this.mPlaybackFile.getAbsolutePath() + "]";
        }
    }

    /* JADX INFO: renamed from: com.here.services.playback.MeasurementPlaybackApi$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$here$services$playback$MeasurementPlaybackApi$Mode;

        static {
            int[] iArr = new int[Mode.values().length];
            $SwitchMap$com$here$services$playback$MeasurementPlaybackApi$Mode = iArr;
            try {
                iArr[Mode.Immediate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$here$services$playback$MeasurementPlaybackApi$Mode[Mode.Scheduling.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
