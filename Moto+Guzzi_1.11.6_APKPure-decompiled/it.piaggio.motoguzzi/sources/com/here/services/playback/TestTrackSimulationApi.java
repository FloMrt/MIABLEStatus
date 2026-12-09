package com.here.services.playback;

import android.location.Location;
import android.os.Bundle;
import com.here.posclient.Status;
import com.here.posclient.UpdateOptions;
import com.here.services.Api;
import com.here.services.HereLocationApiClient;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public interface TestTrackSimulationApi {

    public interface Listener {
        void onFinished(Status status, Result result);

        void onProgressUpdated(int i);
    }

    public interface Result {
        List<Location> getLocations();
    }

    boolean startSimulation(HereLocationApiClient hereLocationApiClient, Options options, Listener listener);

    void stopSimulation(HereLocationApiClient hereLocationApiClient);

    public static class Options implements Api.Options.Required {
        private static final String EXT_IST = "ist";
        private static final String EXT_LTA = "xml";
        private static final String KEY_FILE = "file";
        private static final String KEY_FORMAT = "fileFormat";
        private static final String KEY_POS_OPTIONS = "positioningOptions";
        private static final String KEY_UPDATE_OPTIONS = "updateOptions";
        private final File mFile;
        private final FileFormat mFileFormat;
        private final PositioningOptions[] mOptions;
        private final UpdateOptions mUpdateOptions;

        public enum PositioningOptions {
            NoCell,
            NoGnss,
            NoSensors,
            NoWlan,
            NoOnline,
            NoCache,
            NoExternal,
            NoFusion,
            NoSensorFusion,
            NoHDGnss,
            NoOdnpPos
        }

        /* synthetic */ Options(UpdateOptions updateOptions, File file, FileFormat fileFormat, PositioningOptions[] positioningOptionsArr, AnonymousClass1 anonymousClass1) throws FileNotFoundException {
            this(updateOptions, file, fileFormat, positioningOptionsArr);
        }

        public enum FileFormat {
            LTA,
            IST;

            static FileFormat fromFile(File file) {
                String lowerCase = file.getName().toLowerCase(Locale.US);
                int iLastIndexOf = lowerCase.lastIndexOf(46);
                if (iLastIndexOf < 0) {
                    return null;
                }
                String strSubstring = lowerCase.substring(iLastIndexOf + 1);
                if (Options.EXT_IST.equals(strSubstring)) {
                    return IST;
                }
                if ("xml".equals(strSubstring)) {
                    return LTA;
                }
                return null;
            }
        }

        public static class Builder {
            private File mFile;
            private boolean mFileFormatSet;
            private FileFormat mFileFormat = FileFormat.IST;
            private final UpdateOptions mUpdateOptions = new UpdateOptions().setHybridPositioningOptions();
            private PositioningOptions[] mOptions = new PositioningOptions[0];

            public Builder setTestTrackFile(File file) {
                this.mFile = file;
                this.mFileFormat = null;
                this.mFileFormatSet = false;
                return this;
            }

            public Builder setTestTrackFile(File file, FileFormat fileFormat) {
                this.mFile = file;
                this.mFileFormat = fileFormat;
                this.mFileFormatSet = true;
                return this;
            }

            public Builder setOutdoorPositioning(PositioningOptions... positioningOptionsArr) {
                applyPositioningOptions(this.mUpdateOptions.setMediumPowerOptions(), positioningOptionsArr);
                return this;
            }

            public Builder setHybridPositioning(PositioningOptions... positioningOptionsArr) {
                applyPositioningOptions(this.mUpdateOptions.setHybridPositioningOptions(), positioningOptionsArr);
                return this;
            }

            public Builder setOptions(PositioningOptions... positioningOptionsArr) {
                applyPositioningOptions(this.mUpdateOptions, positioningOptionsArr);
                this.mOptions = positioningOptionsArr;
                return this;
            }

            public Options build() throws FileNotFoundException {
                File file = this.mFile;
                if (file == null) {
                    throw new IllegalArgumentException("file is null");
                }
                if (this.mFileFormat == null) {
                    if (this.mFileFormatSet) {
                        throw new IllegalArgumentException("file format is null");
                    }
                    FileFormat fileFormatFromFile = FileFormat.fromFile(file);
                    this.mFileFormat = fileFormatFromFile;
                    if (fileFormatFromFile == null) {
                        throw new IllegalArgumentException("unsupported file type");
                    }
                }
                if (this.mUpdateOptions.getTechnologySet().isEmpty()) {
                    throw new IllegalArgumentException("no technologies defined");
                }
                if (this.mUpdateOptions.allowedSources == 0) {
                    throw new IllegalArgumentException("no sources defined");
                }
                return new Options(this.mUpdateOptions, this.mFile, this.mFileFormat, this.mOptions, null);
            }

            private void applyPositioningOptions(UpdateOptions updateOptions, PositioningOptions... positioningOptionsArr) {
                if (positioningOptionsArr == null) {
                    return;
                }
                for (PositioningOptions positioningOptions : positioningOptionsArr) {
                    switch (AnonymousClass1.$SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions[positioningOptions.ordinal()]) {
                        case 1:
                            updateOptions.disableTechnologies(12L);
                            break;
                        case 2:
                            updateOptions.disableTechnologies(1L);
                            break;
                        case 3:
                            updateOptions.disableTechnologies(256L);
                            break;
                        case 4:
                            updateOptions.disableTechnologies(2L);
                            break;
                        case 5:
                            updateOptions.disableSources(2L);
                            break;
                        case 6:
                            updateOptions.disableSources(16L);
                            break;
                        case 7:
                            updateOptions.disableSources(64L);
                            break;
                        case 8:
                            updateOptions.disableSources(128L);
                            break;
                        case 9:
                            updateOptions.disableSources(256L);
                            break;
                        case 10:
                            updateOptions.disableSources(1024L);
                            break;
                    }
                }
            }
        }

        private Options(UpdateOptions updateOptions, File file, FileFormat fileFormat, PositioningOptions[] positioningOptionsArr) throws FileNotFoundException {
            this.mUpdateOptions = updateOptions;
            this.mFile = file;
            if (!file.exists()) {
                throw new FileNotFoundException();
            }
            this.mFileFormat = fileFormat;
            this.mOptions = positioningOptionsArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [com.here.services.playback.TestTrackSimulationApi$Options$PositioningOptions[], java.io.Serializable] */
        public Bundle asBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(KEY_UPDATE_OPTIONS, this.mUpdateOptions);
            bundle.putString("file", this.mFile.getAbsolutePath());
            bundle.putSerializable(KEY_FORMAT, this.mFileFormat);
            bundle.putSerializable(KEY_POS_OPTIONS, this.mOptions);
            return bundle;
        }

        public static UpdateOptions getUpdateOptions(Bundle bundle) {
            try {
                bundle.setClassLoader(UpdateOptions.class.getClassLoader());
                return (UpdateOptions) bundle.getParcelable(KEY_UPDATE_OPTIONS);
            } catch (Exception unused) {
                return null;
            }
        }

        public static File getTestTrackFile(Bundle bundle) {
            try {
                return new File(bundle.getString("file"));
            } catch (Exception unused) {
                return null;
            }
        }

        public static FileFormat getFileFormat(Bundle bundle) {
            try {
                bundle.setClassLoader(FileFormat.class.getClassLoader());
                return (FileFormat) bundle.getSerializable(KEY_FORMAT);
            } catch (Exception unused) {
                return null;
            }
        }

        public static PositioningOptions[] getPositioningOptions(Bundle bundle) {
            try {
                bundle.setClassLoader(FileFormat.class.getClassLoader());
                return (PositioningOptions[]) bundle.getSerializable(KEY_POS_OPTIONS);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.here.services.playback.TestTrackSimulationApi$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions;

        static {
            int[] iArr = new int[Options.PositioningOptions.values().length];
            $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions = iArr;
            try {
                iArr[Options.PositioningOptions.NoCell.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions[Options.PositioningOptions.NoGnss.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions[Options.PositioningOptions.NoSensors.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions[Options.PositioningOptions.NoWlan.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions[Options.PositioningOptions.NoOnline.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions[Options.PositioningOptions.NoCache.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions[Options.PositioningOptions.NoExternal.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions[Options.PositioningOptions.NoFusion.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions[Options.PositioningOptions.NoSensorFusion.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions[Options.PositioningOptions.NoHDGnss.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$PositioningOptions[Options.PositioningOptions.NoOdnpPos.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }
}
