package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.0.1 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzin {
    public static final zzin zza = new zzin(null, null, 100);
    private final EnumMap<zza, zziq> zzb;
    private final int zzc;

    public static boolean zza(int i, int i2) {
        if (i == -20 && i2 == -30) {
            return true;
        }
        return (i == -30 && i2 == -20) || i == i2 || i < i2;
    }

    static char zza(zziq zziqVar) {
        if (zziqVar == null) {
            return '-';
        }
        int iOrdinal = zziqVar.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.0.1 */
    public enum zza {
        AD_STORAGE("ad_storage"),
        ANALYTICS_STORAGE("analytics_storage"),
        AD_USER_DATA("ad_user_data"),
        AD_PERSONALIZATION("ad_personalization");

        public final String zze;

        zza(String str) {
            this.zze = str;
        }
    }

    public final int zza() {
        return this.zzc;
    }

    public final int hashCode() {
        int iHashCode = this.zzc * 17;
        Iterator<zziq> it2 = this.zzb.values().iterator();
        while (it2.hasNext()) {
            iHashCode = (iHashCode * 31) + it2.next().hashCode();
        }
        return iHashCode;
    }

    public final Bundle zzb() {
        Bundle bundle = new Bundle();
        Iterator it2 = this.zzb.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String strZzb = zzb((zziq) entry.getValue());
            if (strZzb != null) {
                bundle.putString(((zza) entry.getKey()).zze, strZzb);
            }
        }
        return bundle;
    }

    static zziq zza(String str) {
        if (str == null) {
            return zziq.UNINITIALIZED;
        }
        if (str.equals("granted")) {
            return zziq.GRANTED;
        }
        if (str.equals("denied")) {
            return zziq.DENIED;
        }
        return zziq.UNINITIALIZED;
    }

    public final zziq zzc() {
        zziq zziqVar = this.zzb.get(zza.AD_STORAGE);
        return zziqVar == null ? zziq.UNINITIALIZED : zziqVar;
    }

    public final zziq zzd() {
        zziq zziqVar = this.zzb.get(zza.ANALYTICS_STORAGE);
        return zziqVar == null ? zziq.UNINITIALIZED : zziqVar;
    }

    static zziq zza(char c) {
        if (c == '+') {
            return zziq.DEFAULT;
        }
        if (c == '0') {
            return zziq.DENIED;
        }
        if (c == '1') {
            return zziq.GRANTED;
        }
        return zziq.UNINITIALIZED;
    }

    static zziq zza(Boolean bool) {
        if (bool == null) {
            return zziq.UNINITIALIZED;
        }
        if (bool.booleanValue()) {
            return zziq.GRANTED;
        }
        return zziq.DENIED;
    }

    public static zzin zza(Bundle bundle, int i) {
        if (bundle == null) {
            return new zzin(null, null, i);
        }
        EnumMap enumMap = new EnumMap(zza.class);
        for (zza zzaVar : zzip.STORAGE.zzd) {
            enumMap.put(zzaVar, zza(bundle.getString(zzaVar.zze)));
        }
        return new zzin(enumMap, i);
    }

    public static zzin zza(zziq zziqVar, zziq zziqVar2, int i) {
        EnumMap enumMap = new EnumMap(zza.class);
        enumMap.put(zza.AD_STORAGE, zziqVar);
        enumMap.put(zza.ANALYTICS_STORAGE, zziqVar2);
        return new zzin(enumMap, -10);
    }

    public static zzin zzb(String str) {
        return zza(str, 100);
    }

    public static zzin zza(String str, int i) {
        EnumMap enumMap = new EnumMap(zza.class);
        if (str == null) {
            str = "";
        }
        zza[] zzaVarArrZza = zzip.STORAGE.zza();
        for (int i2 = 0; i2 < zzaVarArrZza.length; i2++) {
            zza zzaVar = zzaVarArrZza[i2];
            int i3 = i2 + 2;
            if (i3 < str.length()) {
                enumMap.put(zzaVar, zza(str.charAt(i3)));
            } else {
                enumMap.put(zzaVar, zziq.UNINITIALIZED);
            }
        }
        return new zzin(enumMap, i);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    public final zzin zza(zzin zzinVar) {
        EnumMap enumMap = new EnumMap(zza.class);
        for (zza zzaVar : zzip.STORAGE.zzd) {
            zziq zziqVar = this.zzb.get(zzaVar);
            zziq zziqVar2 = zzinVar.zzb.get(zzaVar);
            if (zziqVar == null) {
                zziqVar = zziqVar2;
            } else if (zziqVar2 != null) {
                if (zziqVar == zziq.UNINITIALIZED) {
                    zziqVar = zziqVar2;
                } else if (zziqVar2 != zziq.UNINITIALIZED) {
                    if (zziqVar == zziq.DEFAULT) {
                        zziqVar = zziqVar2;
                    } else if (zziqVar2 != zziq.DEFAULT) {
                        zziqVar = (zziqVar == zziq.DENIED || zziqVar2 == zziq.DENIED) ? zziq.DENIED : zziq.GRANTED;
                    }
                }
            }
            if (zziqVar != null) {
                enumMap.put(zzaVar, zziqVar);
            }
        }
        return new zzin(enumMap, 100);
    }

    public final zzin zzb(zzin zzinVar) {
        EnumMap enumMap = new EnumMap(zza.class);
        for (zza zzaVar : zzip.STORAGE.zzd) {
            zziq zziqVar = this.zzb.get(zzaVar);
            if (zziqVar == zziq.UNINITIALIZED) {
                zziqVar = zzinVar.zzb.get(zzaVar);
            }
            if (zziqVar != null) {
                enumMap.put(zzaVar, zziqVar);
            }
        }
        return new zzin(enumMap, this.zzc);
    }

    public final Boolean zze() {
        zziq zziqVar = this.zzb.get(zza.AD_STORAGE);
        if (zziqVar == null) {
            return null;
        }
        int iOrdinal = zziqVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return false;
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return true;
    }

    public final Boolean zzf() {
        zziq zziqVar = this.zzb.get(zza.ANALYTICS_STORAGE);
        if (zziqVar == null) {
            return null;
        }
        int iOrdinal = zziqVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return false;
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return true;
    }

    static String zza(int i) {
        if (i == -30) {
            return "TCF";
        }
        if (i == -20) {
            return "API";
        }
        if (i == -10) {
            return "MANIFEST";
        }
        if (i == 0) {
            return "1P_API";
        }
        if (i == 30) {
            return "1P_INIT";
        }
        if (i == 90) {
            return "REMOTE_CONFIG";
        }
        if (i == 100) {
            return "UNKNOWN";
        }
        return "OTHER";
    }

    static String zzb(zziq zziqVar) {
        int iOrdinal = zziqVar.ordinal();
        if (iOrdinal == 2) {
            return "denied";
        }
        if (iOrdinal != 3) {
            return null;
        }
        return "granted";
    }

    public static String zza(Bundle bundle) {
        String string;
        zza[] zzaVarArr = zzip.STORAGE.zzd;
        int length = zzaVarArr.length;
        int i = 0;
        while (true) {
            Boolean bool = null;
            if (i >= length) {
                return null;
            }
            zza zzaVar = zzaVarArr[i];
            if (bundle.containsKey(zzaVar.zze) && (string = bundle.getString(zzaVar.zze)) != null) {
                if (string != null) {
                    if (string.equals("granted")) {
                        bool = Boolean.TRUE;
                    } else if (string.equals("denied")) {
                        bool = Boolean.FALSE;
                    }
                }
                if (bool == null) {
                    return string;
                }
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    public final String zzg() {
        int iOrdinal;
        StringBuilder sb = new StringBuilder("G1");
        for (zza zzaVar : zzip.STORAGE.zza()) {
            zziq zziqVar = this.zzb.get(zzaVar);
            char c = '-';
            if (zziqVar != null && (iOrdinal = zziqVar.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c = '1';
                } else if (iOrdinal == 2) {
                    c = '0';
                } else if (iOrdinal == 3) {
                    c = '1';
                }
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public final String zzh() {
        StringBuilder sb = new StringBuilder("G1");
        for (zza zzaVar : zzip.STORAGE.zza()) {
            sb.append(zza(this.zzb.get(zzaVar)));
        }
        return sb.toString();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(zza(this.zzc));
        for (zza zzaVar : zzip.STORAGE.zzd) {
            sb.append(",");
            sb.append(zzaVar.zze);
            sb.append(Constants.compare);
            zziq zziqVar = this.zzb.get(zzaVar);
            if (zziqVar == null) {
                sb.append("uninitialized");
            } else {
                int iOrdinal = zziqVar.ordinal();
                if (iOrdinal == 0) {
                    sb.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb.append("default");
                } else if (iOrdinal == 2) {
                    sb.append("denied");
                } else if (iOrdinal == 3) {
                    sb.append("granted");
                }
            }
        }
        return sb.toString();
    }

    private zzin(EnumMap<zza, zziq> enumMap, int i) {
        EnumMap<zza, zziq> enumMap2 = new EnumMap<>(zza.class);
        this.zzb = enumMap2;
        enumMap2.putAll(enumMap);
        this.zzc = i;
    }

    public zzin(Boolean bool, Boolean bool2, int i) {
        EnumMap<zza, zziq> enumMap = new EnumMap<>(zza.class);
        this.zzb = enumMap;
        enumMap.put(zza.AD_STORAGE, zza(bool));
        enumMap.put(zza.ANALYTICS_STORAGE, zza(bool2));
        this.zzc = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzin)) {
            return false;
        }
        zzin zzinVar = (zzin) obj;
        for (zza zzaVar : zzip.STORAGE.zzd) {
            if (this.zzb.get(zzaVar) != zzinVar.zzb.get(zzaVar)) {
                return false;
            }
        }
        return this.zzc == zzinVar.zzc;
    }

    public final boolean zza(zzin zzinVar, zza... zzaVarArr) {
        for (zza zzaVar : zzaVarArr) {
            if (!zzinVar.zza(zzaVar) && zza(zzaVar)) {
                return true;
            }
        }
        return false;
    }

    public final boolean zzi() {
        return zza(zza.AD_STORAGE);
    }

    public final boolean zza(zza zzaVar) {
        return this.zzb.get(zzaVar) != zziq.DENIED;
    }

    public final boolean zzj() {
        return zza(zza.ANALYTICS_STORAGE);
    }

    public final boolean zzk() {
        Iterator<zziq> it2 = this.zzb.values().iterator();
        while (it2.hasNext()) {
            if (it2.next() != zziq.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final boolean zzc(zzin zzinVar) {
        return zzb(zzinVar, (zza[]) this.zzb.keySet().toArray(new zza[0]));
    }

    public final boolean zzb(zzin zzinVar, zza... zzaVarArr) {
        for (zza zzaVar : zzaVarArr) {
            zziq zziqVar = this.zzb.get(zzaVar);
            zziq zziqVar2 = zzinVar.zzb.get(zzaVar);
            if (zziqVar == zziq.DENIED && zziqVar2 != zziq.DENIED) {
                return true;
            }
        }
        return false;
    }
}
