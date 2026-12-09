package com.google.android.gms.measurement.internal;

import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.zznz;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
/* JADX INFO: loaded from: classes3.dex */
final class zzu {
    private String zza;
    private boolean zzb;
    private com.google.android.gms.internal.measurement.zzfn.zzl zzc;
    private BitSet zzd;
    private BitSet zze;
    private Map<Integer, Long> zzf;
    private Map<Integer, List<Long>> zzg;
    private final /* synthetic */ zzs zzh;

    final com.google.android.gms.internal.measurement.zzfn.zzc zza(int i) {
        ArrayList arrayList;
        List list;
        com.google.android.gms.internal.measurement.zzfn.zzc.zza zzaVarZzb = com.google.android.gms.internal.measurement.zzfn.zzc.zzb();
        zzaVarZzb.zza(i);
        zzaVarZzb.zza(this.zzb);
        com.google.android.gms.internal.measurement.zzfn.zzl zzlVar = this.zzc;
        if (zzlVar != null) {
            zzaVarZzb.zza(zzlVar);
        }
        com.google.android.gms.internal.measurement.zzfn.zzl.zza zzaVarZzd = com.google.android.gms.internal.measurement.zzfn.zzl.zze().zzb(zznp.zza(this.zzd)).zzd(zznp.zza(this.zze));
        if (this.zzf == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(this.zzf.size());
            for (Integer num : this.zzf.keySet()) {
                int iIntValue = num.intValue();
                Long l = this.zzf.get(num);
                if (l != null) {
                    arrayList.add((com.google.android.gms.internal.measurement.zzfn.zzd) ((com.google.android.gms.internal.measurement.zzjk) com.google.android.gms.internal.measurement.zzfn.zzd.zzc().zza(iIntValue).zza(l.longValue()).zzag()));
                }
            }
        }
        if (arrayList != null) {
            zzaVarZzd.zza(arrayList);
        }
        if (this.zzg == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList2 = new ArrayList(this.zzg.size());
            for (Integer num2 : this.zzg.keySet()) {
                com.google.android.gms.internal.measurement.zzfn.zzm.zza zzaVarZza = com.google.android.gms.internal.measurement.zzfn.zzm.zzc().zza(num2.intValue());
                List<Long> list2 = this.zzg.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    zzaVarZza.zza(list2);
                }
                arrayList2.add((com.google.android.gms.internal.measurement.zzfn.zzm) ((com.google.android.gms.internal.measurement.zzjk) zzaVarZza.zzag()));
            }
            list = arrayList2;
        }
        zzaVarZzd.zzc(list);
        zzaVarZzb.zza(zzaVarZzd);
        return (com.google.android.gms.internal.measurement.zzfn.zzc) ((com.google.android.gms.internal.measurement.zzjk) zzaVarZzb.zzag());
    }

    private zzu(zzs zzsVar, String str) {
        this.zzh = zzsVar;
        this.zza = str;
        this.zzb = true;
        this.zzd = new BitSet();
        this.zze = new BitSet();
        this.zzf = new ArrayMap();
        this.zzg = new ArrayMap();
    }

    private zzu(zzs zzsVar, String str, com.google.android.gms.internal.measurement.zzfn.zzl zzlVar, BitSet bitSet, BitSet bitSet2, Map<Integer, Long> map, Map<Integer, Long> map2) {
        this.zzh = zzsVar;
        this.zza = str;
        this.zzd = bitSet;
        this.zze = bitSet2;
        this.zzf = map;
        this.zzg = new ArrayMap();
        if (map2 != null) {
            for (Integer num : map2.keySet()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(map2.get(num));
                this.zzg.put(num, arrayList);
            }
        }
        this.zzb = false;
        this.zzc = zzlVar;
    }

    final void zza(zzab zzabVar) {
        int iZza = zzabVar.zza();
        if (zzabVar.zzc != null) {
            this.zze.set(iZza, zzabVar.zzc.booleanValue());
        }
        if (zzabVar.zzd != null) {
            this.zzd.set(iZza, zzabVar.zzd.booleanValue());
        }
        if (zzabVar.zze != null) {
            Long l = this.zzf.get(Integer.valueOf(iZza));
            long jLongValue = zzabVar.zze.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                this.zzf.put(Integer.valueOf(iZza), Long.valueOf(jLongValue));
            }
        }
        if (zzabVar.zzf != null) {
            List<Long> arrayList = this.zzg.get(Integer.valueOf(iZza));
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.zzg.put(Integer.valueOf(iZza), arrayList);
            }
            if (zzabVar.zzc()) {
                arrayList.clear();
            }
            if (zznz.zza() && this.zzh.zze().zzf(this.zza, zzbh.zzbj) && zzabVar.zzb()) {
                arrayList.clear();
            }
            if (zznz.zza() && this.zzh.zze().zzf(this.zza, zzbh.zzbj)) {
                long jLongValue2 = zzabVar.zzf.longValue() / 1000;
                if (arrayList.contains(Long.valueOf(jLongValue2))) {
                    return;
                }
                arrayList.add(Long.valueOf(jLongValue2));
                return;
            }
            arrayList.add(Long.valueOf(zzabVar.zzf.longValue() / 1000));
        }
    }
}
