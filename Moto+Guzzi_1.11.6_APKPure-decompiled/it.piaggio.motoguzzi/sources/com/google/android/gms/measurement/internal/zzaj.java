package com.google.android.gms.measurement.internal;

import com.facebook.appevents.AppEventsConstants;
import java.util.EnumMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
/* JADX INFO: loaded from: classes3.dex */
final class zzaj {
    private final EnumMap<zzin.zza, zzai> zza;

    public final zzai zza(zzin.zza zzaVar) {
        zzai zzaiVar = this.zza.get(zzaVar);
        return zzaiVar == null ? zzai.UNSET : zzaiVar;
    }

    public static zzaj zza(String str) {
        EnumMap enumMap = new EnumMap(zzin.zza.class);
        if (str.length() >= zzin.zza.values().length) {
            int i = 0;
            if (str.charAt(0) == '1') {
                zzin.zza[] zzaVarArrValues = zzin.zza.values();
                int length = zzaVarArrValues.length;
                int i2 = 1;
                while (i < length) {
                    enumMap.put(zzaVarArrValues[i], zzai.zza(str.charAt(i2)));
                    i++;
                    i2++;
                }
                return new zzaj(enumMap);
            }
        }
        return new zzaj();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(AppEventsConstants.EVENT_PARAM_VALUE_YES);
        for (zzin.zza zzaVar : zzin.zza.values()) {
            zzai zzaiVar = this.zza.get(zzaVar);
            if (zzaiVar == null) {
                zzaiVar = zzai.UNSET;
            }
            sb.append(zzaiVar.zzl);
        }
        return sb.toString();
    }

    zzaj() {
        this.zza = new EnumMap<>(zzin.zza.class);
    }

    private zzaj(EnumMap<zzin.zza, zzai> enumMap) {
        EnumMap<zzin.zza, zzai> enumMap2 = new EnumMap<>(zzin.zza.class);
        this.zza = enumMap2;
        enumMap2.putAll(enumMap);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    public final void zza(zzin.zza zzaVar, int i) {
        zzai zzaiVar = zzai.UNSET;
        if (i == -30) {
            zzaiVar = zzai.TCF;
        } else if (i == -20) {
            zzaiVar = zzai.API;
        } else if (i == -10) {
            zzaiVar = zzai.MANIFEST;
        } else if (i == 0) {
            zzaiVar = zzai.API;
        } else if (i == 30) {
            zzaiVar = zzai.INITIALIZATION;
        }
        this.zza.put(zzaVar, zzaiVar);
    }

    public final void zza(zzin.zza zzaVar, zzai zzaiVar) {
        this.zza.put(zzaVar, zzaiVar);
    }
}
