package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzu implements Parcelable.Creator<zzt> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzt createFromParcel(Parcel parcel) {
        int i;
        int header;
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        HashSet hashSet = new HashSet();
        int i2 = 0;
        zzv zzvVar = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        loop0: while (true) {
            i = i2;
            while (true) {
                if (parcel.dataPosition() >= iValidateObjectHeader) {
                    break loop0;
                }
                header = SafeParcelReader.readHeader(parcel);
                int fieldId = SafeParcelReader.getFieldId(header);
                if (fieldId != 1) {
                    if (fieldId == 2) {
                        zzv zzvVar2 = (zzv) SafeParcelReader.createParcelable(parcel, header, zzv.CREATOR);
                        hashSet.add(2);
                        zzvVar = zzvVar2;
                    } else if (fieldId == 3) {
                        String strCreateString = SafeParcelReader.createString(parcel, header);
                        hashSet.add(3);
                        str = strCreateString;
                    } else if (fieldId == 4) {
                        String strCreateString2 = SafeParcelReader.createString(parcel, header);
                        hashSet.add(4);
                        str2 = strCreateString2;
                    } else if (fieldId != 5) {
                        SafeParcelReader.skipUnknownField(parcel, header);
                    } else {
                        String strCreateString3 = SafeParcelReader.createString(parcel, header);
                        hashSet.add(5);
                        str3 = strCreateString3;
                    }
                }
            }
            i2 = SafeParcelReader.readInt(parcel, header);
            hashSet.add(1);
        }
        if (parcel.dataPosition() == iValidateObjectHeader) {
            return new zzt(hashSet, i, zzvVar, str, str2, str3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(iValidateObjectHeader);
        throw new SafeParcelReader.ParseException(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzt[] newArray(int i) {
        return new zzt[i];
    }
}
