package com.here.posclient.sensors;

import android.os.Parcel;
import android.os.Parcelable;
import com.here.posclient.ActivityType;

/* JADX INFO: loaded from: classes4.dex */
public class GeneralActivityResult extends ActivityResult implements Parcelable {
    public static final Parcelable.Creator<GeneralActivityResult> CREATOR = new Parcelable.Creator<GeneralActivityResult>() { // from class: com.here.posclient.sensors.GeneralActivityResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GeneralActivityResult createFromParcel(Parcel parcel) {
            return new GeneralActivityResult(parcel.readInt(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GeneralActivityResult[] newArray(int i) {
            return new GeneralActivityResult[i];
        }
    };

    private static int clampConfidence(float f) {
        double d = f;
        if (d < 0.0d) {
            return 0;
        }
        if (d > 1.0d) {
            return 100;
        }
        return (int) (f * 100.0f);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GeneralActivityResult(ActivityType activityType, float f, long j) {
        super(activityType.value, clampConfidence(f), j);
    }

    GeneralActivityResult(int i, int i2, long j) {
        super(i, i2, j);
    }

    @Override // com.here.posclient.sensors.ActivityResult
    public int getTypeValue() {
        return getRawType();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(getRawType());
        parcel.writeInt(getConfidence());
        parcel.writeLong(getElapsedRealtimeMillis());
    }
}
