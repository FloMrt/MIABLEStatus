package com.here.services.playback.internal;

import android.os.Bundle;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes4.dex */
public class PlaybackOptions {
    public static final int FLAG_SEND_ODNP_POS_AS_GNSS = 1;
    private static final String KEY_FAST_FORWARD = "fast_forward";
    private static final String KEY_MODE = "mode";
    private static final String KEY_PLAYBACK_FILE = "playback_file";
    private static final String KEY_REPEAT = "repeat";
    private static final String KEY_TECHNOLOGIES = "technologies";
    public static final int PLAYBACK_ALL = -1;
    public static final int PLAYBACK_CELL = 1;
    public static final int PLAYBACK_GNSS = 4;
    public static final int PLAYBACK_WIFI = 2;
    private static final String TAG = "odnp.test.PlaybackOptions";
    private int mFlags;
    private File mPlaybackFile;
    private int mTechnologies = -1;
    private boolean mRepeat = false;
    private Mode mMode = Mode.Scheduled;
    private boolean mFastForwardLongBreaks = false;

    public enum Mode {
        Immediate,
        Scheduled
    }

    public PlaybackOptions setPlaybackFile(String str) throws FileNotFoundException {
        File file = new File(str);
        this.mPlaybackFile = file;
        if (file.exists()) {
            return this;
        }
        throw new FileNotFoundException(str);
    }

    public File getPlaybackFile() {
        return this.mPlaybackFile;
    }

    public PlaybackOptions setTechnologies(int i) {
        this.mTechnologies = i;
        return this;
    }

    public int getTechnologies() {
        return this.mTechnologies;
    }

    public PlaybackOptions setRepeat(boolean z) {
        this.mRepeat = z;
        return this;
    }

    public boolean getRepeat() {
        return this.mRepeat;
    }

    public PlaybackOptions setMode(Mode mode) {
        this.mMode = mode;
        return this;
    }

    public Mode getMode() {
        return this.mMode;
    }

    public PlaybackOptions setFastForwardLongBreaks(boolean z) {
        this.mFastForwardLongBreaks = z;
        return this;
    }

    public boolean getFastForwardLongBreaks() {
        return this.mMode == Mode.Scheduled && this.mFastForwardLongBreaks;
    }

    public PlaybackOptions setFlag(int i) {
        this.mFlags = i | this.mFlags;
        return this;
    }

    public PlaybackOptions clearFlag(int i) {
        this.mFlags = (~i) & this.mFlags;
        return this;
    }

    public boolean isFlagSet(int i) {
        return (this.mFlags & i) == i;
    }

    protected Bundle asBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(KEY_PLAYBACK_FILE, this.mPlaybackFile.getAbsolutePath());
        bundle.putInt(KEY_TECHNOLOGIES, this.mTechnologies);
        bundle.putBoolean(KEY_REPEAT, this.mRepeat);
        bundle.putString(KEY_MODE, this.mMode.name());
        bundle.putBoolean(KEY_FAST_FORWARD, this.mFastForwardLongBreaks);
        return bundle;
    }

    public static PlaybackOptions fromBundle(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        PlaybackOptions playbackOptions = new PlaybackOptions();
        try {
            playbackOptions.setPlaybackFile(bundle.getString(KEY_PLAYBACK_FILE));
            playbackOptions.setTechnologies(bundle.getInt(KEY_TECHNOLOGIES, -1));
            playbackOptions.setRepeat(bundle.getBoolean(KEY_REPEAT, true));
            try {
                playbackOptions.setMode(Mode.valueOf(bundle.getString(KEY_MODE)));
            } catch (Exception unused) {
            }
            playbackOptions.setFastForwardLongBreaks(bundle.getBoolean(KEY_FAST_FORWARD, false));
            return playbackOptions;
        } catch (FileNotFoundException unused2) {
            return null;
        }
    }

    public String toString() {
        return "PlaybackOptions[" + this.mMode + "|repeat:" + this.mRepeat + "|ff:" + this.mFastForwardLongBreaks + "|tech:" + Integer.toHexString(this.mTechnologies) + "|" + this.mPlaybackFile.getAbsolutePath() + "]";
    }
}
