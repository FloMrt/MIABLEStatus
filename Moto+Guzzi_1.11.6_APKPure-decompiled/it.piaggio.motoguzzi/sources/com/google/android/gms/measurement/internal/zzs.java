package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zznz;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
/* JADX INFO: loaded from: classes3.dex */
final class zzs extends zznb {
    private String zza;
    private Set<Integer> zzb;
    private Map<Integer, zzu> zzc;
    private Long zzd;
    private Long zze;

    private final zzu zza(Integer num) {
        if (this.zzc.containsKey(num)) {
            return this.zzc.get(num);
        }
        zzu zzuVar = new zzu(this, this.zza);
        this.zzc.put(num, zzuVar);
        return zzuVar;
    }

    @Override // com.google.android.gms.measurement.internal.zznb
    protected final boolean zzc() {
        return false;
    }

    final List<com.google.android.gms.internal.measurement.zzfn.zzc> zza(String str, List<com.google.android.gms.internal.measurement.zzfn.zze> list, List<com.google.android.gms.internal.measurement.zzfn.zzn> list2, Long l, Long l2) {
        return zza(str, list, list2, l, l2, false);
    }

    final List<com.google.android.gms.internal.measurement.zzfn.zzc> zza(String str, List<com.google.android.gms.internal.measurement.zzfn.zze> list, List<com.google.android.gms.internal.measurement.zzfn.zzn> list2, Long l, Long l2, boolean z) {
        boolean z2;
        boolean z3;
        HashSet hashSet;
        Map<Integer, com.google.android.gms.internal.measurement.zzfn.zzl> map;
        List<com.google.android.gms.internal.measurement.zzff.zzb> list3;
        boolean z4;
        HashSet hashSet2;
        Map<Integer, List<Integer>> map2;
        Iterator<Integer> it2;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zza = str;
        this.zzb = new HashSet();
        this.zzc = new ArrayMap();
        this.zzd = l;
        this.zze = l2;
        Iterator<com.google.android.gms.internal.measurement.zzfn.zze> it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(it3.next().zzg())) {
                z2 = true;
                break;
            }
        }
        boolean z5 = zznz.zza() && zze().zzf(this.zza, zzbh.zzbj);
        boolean z6 = zznz.zza() && zze().zzf(this.zza, zzbh.zzbi);
        if (z2) {
            zzan zzanVarZzh = zzh();
            String str2 = this.zza;
            zzanVarZzh.zzak();
            zzanVarZzh.zzt();
            Preconditions.checkNotEmpty(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                zzanVarZzh.e_().update("events", contentValues, "app_id = ?", new String[]{str2});
            } catch (SQLiteException e) {
                zzanVarZzh.zzj().zzg().zza("Error resetting session-scoped event counts. appId", zzfw.zza(str2), e);
            }
        }
        Map<Integer, List<com.google.android.gms.internal.measurement.zzff.zzb>> mapZzm = Collections.EMPTY_MAP;
        if (z6 && z5) {
            mapZzm = zzh().zzm(this.zza);
        }
        Map<Integer, com.google.android.gms.internal.measurement.zzfn.zzl> mapZzl = zzh().zzl(this.zza);
        if (mapZzl.isEmpty()) {
            z3 = true;
        } else {
            HashSet hashSet3 = new HashSet(mapZzl.keySet());
            if (z2) {
                String str3 = this.zza;
                Map<Integer, List<Integer>> mapZzn = zzh().zzn(this.zza);
                Preconditions.checkNotEmpty(str3);
                Preconditions.checkNotNull(mapZzl);
                ArrayMap arrayMap = new ArrayMap();
                if (!mapZzl.isEmpty()) {
                    Iterator<Integer> it4 = mapZzl.keySet().iterator();
                    while (it4.hasNext()) {
                        Integer next = it4.next();
                        next.intValue();
                        com.google.android.gms.internal.measurement.zzfn.zzl zzlVar = mapZzl.get(next);
                        List<Integer> list4 = mapZzn.get(next);
                        if (list4 == null || list4.isEmpty()) {
                            hashSet2 = hashSet3;
                            map2 = mapZzn;
                            it2 = it4;
                            arrayMap.put(next, zzlVar);
                        } else {
                            hashSet2 = hashSet3;
                            List<Long> listZza = g_().zza(zzlVar.zzi(), list4);
                            if (listZza.isEmpty()) {
                                hashSet3 = hashSet2;
                            } else {
                                com.google.android.gms.internal.measurement.zzfn.zzl.zza zzaVarZzb = zzlVar.zzca().zzb().zzb(listZza);
                                zzaVarZzb.zzd().zzd(g_().zza(zzlVar.zzk(), list4));
                                ArrayList arrayList = new ArrayList();
                                for (com.google.android.gms.internal.measurement.zzfn.zzd zzdVar : zzlVar.zzh()) {
                                    Map<Integer, List<Integer>> map3 = mapZzn;
                                    Iterator<Integer> it5 = it4;
                                    if (!list4.contains(Integer.valueOf(zzdVar.zza()))) {
                                        arrayList.add(zzdVar);
                                    }
                                    mapZzn = map3;
                                    it4 = it5;
                                }
                                map2 = mapZzn;
                                it2 = it4;
                                zzaVarZzb.zza().zza(arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                for (com.google.android.gms.internal.measurement.zzfn.zzm zzmVar : zzlVar.zzj()) {
                                    if (!list4.contains(Integer.valueOf(zzmVar.zzb()))) {
                                        arrayList2.add(zzmVar);
                                    }
                                }
                                zzaVarZzb.zzc().zzc(arrayList2);
                                arrayMap.put(next, (com.google.android.gms.internal.measurement.zzfn.zzl) ((com.google.android.gms.internal.measurement.zzjk) zzaVarZzb.zzag()));
                            }
                        }
                        hashSet3 = hashSet2;
                        mapZzn = map2;
                        it4 = it2;
                    }
                }
                hashSet = hashSet3;
                z3 = true;
                map = arrayMap;
            } else {
                hashSet = hashSet3;
                z3 = true;
                map = mapZzl;
            }
            Iterator it6 = hashSet.iterator();
            while (it6.hasNext()) {
                Integer num = (Integer) it6.next();
                num.intValue();
                com.google.android.gms.internal.measurement.zzfn.zzl zzlVar2 = map.get(num);
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                com.google.android.gms.internal.measurement.zzfn.zzl zzlVar3 = zzlVar2;
                ArrayMap arrayMap2 = new ArrayMap();
                if (zzlVar3 != null && zzlVar3.zza() != 0) {
                    Iterator<com.google.android.gms.internal.measurement.zzfn.zzd> it7 = zzlVar3.zzh().iterator();
                    while (it7.hasNext()) {
                        com.google.android.gms.internal.measurement.zzfn.zzd next2 = it7.next();
                        if (next2.zzf()) {
                            arrayMap2.put(Integer.valueOf(next2.zza()), next2.zze() ? Long.valueOf(next2.zzb()) : null);
                        } else {
                            it7 = it7;
                        }
                        it7 = it7;
                        zzlVar3 = zzlVar3;
                    }
                }
                com.google.android.gms.internal.measurement.zzfn.zzl zzlVar4 = zzlVar3;
                ArrayMap arrayMap3 = new ArrayMap();
                if (zzlVar4 != null && zzlVar4.zzc() != 0) {
                    Iterator<com.google.android.gms.internal.measurement.zzfn.zzm> it8 = zzlVar4.zzj().iterator();
                    while (it8.hasNext()) {
                        Iterator<com.google.android.gms.internal.measurement.zzfn.zzm> it9 = it8;
                        com.google.android.gms.internal.measurement.zzfn.zzm next3 = it8.next();
                        if (next3.zzf() && next3.zza() > 0) {
                            arrayMap3.put(Integer.valueOf(next3.zzb()), Long.valueOf(next3.zza(next3.zza() - 1)));
                        }
                        it8 = it9;
                        map = map;
                        it6 = it6;
                    }
                }
                Map<Integer, com.google.android.gms.internal.measurement.zzfn.zzl> map4 = map;
                Iterator it10 = it6;
                if (zzlVar4 != null) {
                    int i = 0;
                    while (i < (zzlVar4.zzd() << 6)) {
                        if (zznp.zza(zzlVar4.zzk(), i)) {
                            z4 = z5;
                            zzj().zzp().zza("Filter already evaluated. audience ID, filter ID", num, Integer.valueOf(i));
                            bitSet2.set(i);
                            if (zznp.zza(zzlVar4.zzi(), i)) {
                                bitSet.set(i);
                            }
                            i++;
                            z5 = z4;
                        } else {
                            z4 = z5;
                        }
                        arrayMap2.remove(Integer.valueOf(i));
                        i++;
                        z5 = z4;
                    }
                }
                boolean z7 = z5;
                com.google.android.gms.internal.measurement.zzfn.zzl zzlVar5 = mapZzl.get(num);
                if (z6 && z7 && (list3 = mapZzm.get(num)) != null && this.zze != null && this.zzd != null) {
                    for (com.google.android.gms.internal.measurement.zzff.zzb zzbVar : list3) {
                        int iZzb = zzbVar.zzb();
                        Map<Integer, List<com.google.android.gms.internal.measurement.zzff.zzb>> map5 = mapZzm;
                        long jLongValue = this.zze.longValue() / 1000;
                        if (zzbVar.zzi()) {
                            jLongValue = this.zzd.longValue() / 1000;
                        }
                        if (arrayMap2.containsKey(Integer.valueOf(iZzb))) {
                            arrayMap2.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        if (arrayMap3.containsKey(Integer.valueOf(iZzb))) {
                            arrayMap3.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        mapZzm = map5;
                    }
                }
                this.zzc.put(num, new zzu(this, this.zza, zzlVar5, bitSet, bitSet2, arrayMap2, arrayMap3));
                mapZzl = mapZzl;
                z5 = z7;
                mapZzm = mapZzm;
                map = map4;
                it6 = it10;
            }
        }
        if (com.google.android.gms.internal.measurement.zznh.zza() && zze().zzf(null, zzbh.zzdc)) {
            zza(list, z);
            if (z) {
                return new ArrayList();
            }
            zza(list2);
            return zzu();
        }
        zza(list, z3);
        zza(list2);
        return zzu();
    }

    private final List<com.google.android.gms.internal.measurement.zzfn.zzc> zzu() {
        ArrayList arrayList = new ArrayList();
        Set<Integer> setKeySet = this.zzc.keySet();
        setKeySet.removeAll(this.zzb);
        for (Integer num : setKeySet) {
            int iIntValue = num.intValue();
            zzu zzuVar = this.zzc.get(num);
            Preconditions.checkNotNull(zzuVar);
            com.google.android.gms.internal.measurement.zzfn.zzc zzcVarZza = zzuVar.zza(iIntValue);
            arrayList.add(zzcVarZza);
            zzan zzanVarZzh = zzh();
            String str = this.zza;
            com.google.android.gms.internal.measurement.zzfn.zzl zzlVarZzd = zzcVarZza.zzd();
            zzanVarZzh.zzak();
            zzanVarZzh.zzt();
            Preconditions.checkNotEmpty(str);
            Preconditions.checkNotNull(zzlVarZzd);
            byte[] bArrZzbx = zzlVarZzd.zzbx();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", num);
            contentValues.put("current_results", bArrZzbx);
            try {
                if (zzanVarZzh.e_().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                    zzanVarZzh.zzj().zzg().zza("Failed to insert filter results (got -1). appId", zzfw.zza(str));
                }
            } catch (SQLiteException e) {
                zzanVarZzh.zzj().zzg().zza("Error storing filter results. appId", zzfw.zza(str), e);
            }
        }
        return arrayList;
    }

    zzs(zznc zzncVar) {
        super(zzncVar);
    }

    private final void zza(List<com.google.android.gms.internal.measurement.zzfn.zze> list, boolean z) {
        zzbb zzbbVar;
        zzz zzzVar;
        if (list.isEmpty()) {
            return;
        }
        zzz zzzVar2 = null;
        zzw zzwVar = new zzw(this);
        ArrayMap arrayMap = new ArrayMap();
        for (com.google.android.gms.internal.measurement.zzfn.zze zzeVar : list) {
            com.google.android.gms.internal.measurement.zzfn.zze zzeVarZza = zzwVar.zza(this.zza, zzeVar);
            if (zzeVarZza != null) {
                zzan zzanVarZzh = zzh();
                String str = this.zza;
                String strZzg = zzeVarZza.zzg();
                zzbb zzbbVarZzd = zzanVarZzh.zzd(str, zzeVar.zzg());
                if (zzbbVarZzd == null) {
                    zzanVarZzh.zzj().zzu().zza("Event aggregate wasn't created during raw event logging. appId, event", zzfw.zza(str), zzanVarZzh.zzi().zza(strZzg));
                    zzbbVar = new zzbb(str, zzeVar.zzg(), 1L, 1L, 1L, zzeVar.zzd(), 0L, null, null, null, null);
                } else {
                    zzbbVar = new zzbb(zzbbVarZzd.zza, zzbbVarZzd.zzb, zzbbVarZzd.zzc + 1, zzbbVarZzd.zzd + 1, zzbbVarZzd.zze + 1, zzbbVarZzd.zzf, zzbbVarZzd.zzg, zzbbVarZzd.zzh, zzbbVarZzd.zzi, zzbbVarZzd.zzj, zzbbVarZzd.zzk);
                }
                zzh().zza(zzbbVar);
                if (com.google.android.gms.internal.measurement.zznh.zza()) {
                    zzzVar = null;
                    if (zze().zzf(null, zzbh.zzdc) && z) {
                        zzzVar2 = null;
                        arrayMap = arrayMap;
                    }
                    zzwVar = zzwVar;
                } else {
                    zzzVar = null;
                }
                long j = zzbbVar.zzc;
                String strZzg2 = zzeVarZza.zzg();
                ArrayMap arrayMap2 = arrayMap;
                Map<Integer, List<com.google.android.gms.internal.measurement.zzff.zzb>> mapZzf = (Map) arrayMap2.get(strZzg2);
                if (mapZzf == null) {
                    mapZzf = zzh().zzf(this.zza, strZzg2);
                    arrayMap2.put(strZzg2, mapZzf);
                }
                for (Integer num : mapZzf.keySet()) {
                    int iIntValue = num.intValue();
                    if (this.zzb.contains(num)) {
                        zzj().zzp().zza("Skipping failed audience ID", num);
                    } else {
                        boolean z2 = true;
                        for (com.google.android.gms.internal.measurement.zzff.zzb zzbVar : mapZzf.get(num)) {
                            zzy zzyVar = new zzy(this, this.zza, iIntValue, zzbVar);
                            boolean zZza = zzyVar.zza(this.zzd, this.zze, zzeVarZza, j, zzbbVar, zza(iIntValue, zzbVar.zzb()));
                            if (zZza) {
                                zza(num).zza(zzyVar);
                                z2 = zZza;
                            } else {
                                this.zzb.add(num);
                                z2 = zZza;
                                break;
                            }
                        }
                        if (!z2) {
                            this.zzb.add(num);
                        }
                    }
                }
                zzz zzzVar3 = zzzVar;
                arrayMap = arrayMap2;
                zzzVar2 = zzzVar3;
                zzwVar = zzwVar;
            } else {
                arrayMap = arrayMap;
                zzzVar2 = zzzVar2;
            }
        }
    }

    private final void zza(List<com.google.android.gms.internal.measurement.zzfn.zzn> list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayMap arrayMap = new ArrayMap();
        for (com.google.android.gms.internal.measurement.zzfn.zzn zznVar : list) {
            String strZzg = zznVar.zzg();
            Map<Integer, List<com.google.android.gms.internal.measurement.zzff.zze>> mapZzg = (Map) arrayMap.get(strZzg);
            if (mapZzg == null) {
                mapZzg = zzh().zzg(this.zza, strZzg);
                arrayMap.put(strZzg, mapZzg);
            }
            for (Integer num : mapZzg.keySet()) {
                int iIntValue = num.intValue();
                if (this.zzb.contains(num)) {
                    zzj().zzp().zza("Skipping failed audience ID", num);
                    break;
                }
                boolean zZza = true;
                for (com.google.android.gms.internal.measurement.zzff.zze zzeVar : mapZzg.get(num)) {
                    if (zzj().zza(2)) {
                        zzj().zzp().zza("Evaluating filter. audience, filter, property", num, zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null, zzi().zzc(zzeVar.zze()));
                        zzj().zzp().zza("Filter definition", g_().zza(zzeVar));
                    }
                    if (!zzeVar.zzi() || zzeVar.zza() > 256) {
                        zzj().zzu().zza("Invalid property filter ID. appId, id", zzfw.zza(this.zza), String.valueOf(zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null));
                        zZza = false;
                        break;
                    }
                    zzaa zzaaVar = new zzaa(this, this.zza, iIntValue, zzeVar);
                    zZza = zzaaVar.zza(this.zzd, this.zze, zznVar, zza(iIntValue, zzeVar.zza()));
                    if (zZza) {
                        zza(num).zza(zzaaVar);
                    } else {
                        this.zzb.add(num);
                        break;
                    }
                }
                if (!zZza) {
                    this.zzb.add(num);
                }
            }
        }
    }

    private final boolean zza(int i, int i2) {
        zzu zzuVar = this.zzc.get(Integer.valueOf(i));
        if (zzuVar == null) {
            return false;
        }
        return zzuVar.zzd.get(i2);
    }
}
