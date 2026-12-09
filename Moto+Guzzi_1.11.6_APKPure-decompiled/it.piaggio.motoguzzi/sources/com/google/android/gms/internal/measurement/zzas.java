package com.google.android.gms.internal.measurement;

import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzas implements zzaq, Iterable<zzaq> {
    private final String zza;

    public final int hashCode() {
        return this.zza.hashCode();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x0166 A[PHI: r6
      0x0166: PHI (r6v4 java.lang.String) = (r6v2 java.lang.String), (r6v3 java.lang.String), (r6v5 java.lang.String) binds: [B:105:0x0164, B:101:0x0155, B:97:0x0146] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzaq
    public final zzaq zza(String str, zzh zzhVar, List<zzaq> list) {
        String str2;
        String str3;
        int i;
        zzas zzasVar;
        String strZzf;
        String strZzf2;
        double dMin;
        double dMin2;
        int i2;
        boolean zIsEmpty;
        int length;
        zzh zzhVar2;
        String strZzf3;
        String str4 = "hasOwnProperty";
        if (!"charAt".equals(str) && !"concat".equals(str) && !str4.equals(str) && !"indexOf".equals(str) && !"lastIndexOf".equals(str) && !"match".equals(str) && !"replace".equals(str) && !"search".equals(str) && !"slice".equals(str) && !"split".equals(str) && !"substring".equals(str) && !"toLowerCase".equals(str) && !"toLocaleLowerCase".equals(str) && !"toString".equals(str) && !"toUpperCase".equals(str) && !"toLocaleUpperCase".equals(str)) {
            if (!"trim".equals(str)) {
                throw new IllegalArgumentException(String.format("%s is not a String function", str));
            }
        }
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1789698943:
                str4 = str4;
                str2 = "charAt";
                str3 = "toString";
                if (str.equals(str4)) {
                    b = 0;
                }
                break;
            case -1776922004:
                str2 = "charAt";
                if (str.equals("toString")) {
                    b = 1;
                }
                str3 = "toString";
                break;
            case -1464939364:
                str2 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    b = 2;
                }
                str3 = "toString";
                break;
            case -1361633751:
                str2 = "charAt";
                if (str.equals(str2)) {
                    b = 3;
                }
                str3 = "toString";
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    b = 4;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    b = 5;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            case -906336856:
                if (str.equals("search")) {
                    b = 6;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    b = 7;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b = 8;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    b = 9;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            case 3568674:
                if (str.equals("trim")) {
                    b = 10;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            case 103668165:
                if (str.equals("match")) {
                    b = Ascii.VT;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b = Ascii.FF;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            case 109648666:
                if (str.equals("split")) {
                    b = Ascii.CR;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b = Ascii.SO;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    b = Ascii.SI;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b = Ascii.DLE;
                }
                str2 = "charAt";
                str3 = "toString";
                break;
            default:
                str2 = "charAt";
                str3 = "toString";
                break;
        }
        switch (b) {
            case 0:
                zzg.zza(str4, 1, list);
                String str5 = this.zza;
                zzaq zzaqVarZza = zzhVar.zza(list.get(0));
                if ("length".equals(zzaqVarZza.zzf())) {
                    return zzag.zzh;
                }
                double dDoubleValue = zzaqVarZza.zze().doubleValue();
                if (dDoubleValue == Math.floor(dDoubleValue) && (i = (int) dDoubleValue) >= 0 && i < str5.length()) {
                    return zzag.zzh;
                }
                return zzag.zzi;
            case 1:
                zzg.zza(str3, 0, list);
                return this;
            case 2:
                zzg.zza("toLocaleLowerCase", 0, list);
                return new zzas(this.zza.toLowerCase());
            case 3:
                zzg.zzc(str2, 1, list);
                int iZza = !list.isEmpty() ? (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue()) : 0;
                String str6 = this.zza;
                if (iZza < 0 || iZza >= str6.length()) {
                    return zzaq.zzj;
                }
                return new zzas(String.valueOf(str6.charAt(iZza)));
            case 4:
                zzasVar = this;
                if (!list.isEmpty()) {
                    StringBuilder sb = new StringBuilder(zzasVar.zza);
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        sb.append(zzhVar.zza(list.get(i3)).zzf());
                    }
                    return new zzas(sb.toString());
                }
                return zzasVar;
            case 5:
                zzg.zza("toLowerCase", 0, list);
                return new zzas(this.zza.toLowerCase(Locale.ENGLISH));
            case 6:
                zzg.zzc("search", 1, list);
                if (!list.isEmpty()) {
                    strZzf = zzhVar.zza(list.get(0)).zzf();
                } else {
                    strZzf = zzaq.zzc.zzf();
                }
                Matcher matcher = Pattern.compile(strZzf).matcher(this.zza);
                if (matcher.find()) {
                    return new zzai(Double.valueOf(matcher.start()));
                }
                return new zzai(Double.valueOf(-1.0d));
            case 7:
                zzg.zza("toLocaleUpperCase", 0, list);
                return new zzas(this.zza.toUpperCase());
            case 8:
                zzg.zzc("lastIndexOf", 2, list);
                String str7 = this.zza;
                if (list.size() <= 0) {
                    strZzf2 = zzaq.zzc.zzf();
                } else {
                    strZzf2 = zzhVar.zza(list.get(0)).zzf();
                }
                double dDoubleValue2 = list.size() < 2 ? Double.NaN : zzhVar.zza(list.get(1)).zze().doubleValue();
                return new zzai(Double.valueOf(str7.lastIndexOf(strZzf2, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : zzg.zza(dDoubleValue2)))));
            case 9:
                zzg.zza("toUpperCase", 0, list);
                return new zzas(this.zza.toUpperCase(Locale.ENGLISH));
            case 10:
                zzg.zza("toUpperCase", 0, list);
                return new zzas(this.zza.trim());
            case 11:
                zzg.zzc("match", 1, list);
                Matcher matcher2 = Pattern.compile(list.size() <= 0 ? "" : zzhVar.zza(list.get(0)).zzf()).matcher(this.zza);
                if (matcher2.find()) {
                    return new zzaf(new zzas(matcher2.group()));
                }
                return zzaq.zzd;
            case 12:
                zzg.zzc("slice", 2, list);
                String str8 = this.zza;
                double dZza = zzg.zza(!list.isEmpty() ? zzhVar.zza(list.get(0)).zze().doubleValue() : 0.0d);
                if (dZza < 0.0d) {
                    dMin = Math.max(((double) str8.length()) + dZza, 0.0d);
                } else {
                    dMin = Math.min(dZza, str8.length());
                }
                int i4 = (int) dMin;
                double dZza2 = zzg.zza(list.size() > 1 ? zzhVar.zza(list.get(1)).zze().doubleValue() : str8.length());
                if (dZza2 < 0.0d) {
                    dMin2 = Math.max(((double) str8.length()) + dZza2, 0.0d);
                } else {
                    dMin2 = Math.min(dZza2, str8.length());
                }
                return new zzas(str8.substring(i4, Math.max(0, ((int) dMin2) - i4) + i4));
            case 13:
                zzg.zzc("split", 2, list);
                String str9 = this.zza;
                if (str9.length() == 0) {
                    return new zzaf(this);
                }
                ArrayList arrayList = new ArrayList();
                if (list.isEmpty()) {
                    arrayList.add(this);
                } else {
                    String strZzf4 = zzhVar.zza(list.get(0)).zzf();
                    long jZzc = list.size() > 1 ? zzg.zzc(zzhVar.zza(list.get(1)).zze().doubleValue()) : 2147483647L;
                    if (jZzc == 0) {
                        return new zzaf();
                    }
                    String[] strArrSplit = str9.split(Pattern.quote(strZzf4), ((int) jZzc) + 1);
                    int length2 = strArrSplit.length;
                    if (!strZzf4.isEmpty() || strArrSplit.length <= 0) {
                        i2 = 0;
                    } else {
                        zIsEmpty = strArrSplit[0].isEmpty();
                        if (strArrSplit[strArrSplit.length - 1].isEmpty()) {
                            i2 = zIsEmpty;
                            length2 = strArrSplit.length - 1;
                            i2 = zIsEmpty;
                        }
                    }
                    i2 = zIsEmpty;
                    if (strArrSplit.length > jZzc) {
                        length2--;
                    }
                    while (i2 < length2) {
                        arrayList.add(new zzas(strArrSplit[i2]));
                        i2++;
                    }
                }
                return new zzaf(arrayList);
            case 14:
                zzg.zzc("substring", 2, list);
                String str10 = this.zza;
                int iZza2 = !list.isEmpty() ? (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue()) : 0;
                if (list.size() > 1) {
                    length = (int) zzg.zza(zzhVar.zza(list.get(1)).zze().doubleValue());
                } else {
                    length = str10.length();
                }
                int iMin = Math.min(Math.max(iZza2, 0), str10.length());
                int iMin2 = Math.min(Math.max(length, 0), str10.length());
                return new zzas(str10.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
            case 15:
                zzasVar = this;
                zzg.zzc("replace", 2, list);
                String strZzf5 = zzaq.zzc.zzf();
                zzaq zzaqVarZza2 = zzaq.zzc;
                if (!list.isEmpty()) {
                    strZzf5 = zzhVar.zza(list.get(0)).zzf();
                    if (list.size() > 1) {
                        zzaqVarZza2 = zzhVar.zza(list.get(1));
                    }
                }
                String str11 = zzasVar.zza;
                int iIndexOf = str11.indexOf(strZzf5);
                if (iIndexOf >= 0) {
                    if (zzaqVarZza2 instanceof zzal) {
                        zzaqVarZza2 = ((zzal) zzaqVarZza2).zza(zzhVar, Arrays.asList(new zzas(strZzf5), new zzai(Double.valueOf(iIndexOf)), zzasVar));
                    }
                    return new zzas(str11.substring(0, iIndexOf) + zzaqVarZza2.zzf() + str11.substring(iIndexOf + strZzf5.length()));
                }
                return zzasVar;
            case 16:
                zzg.zzc("indexOf", 2, list);
                String str12 = this.zza;
                if (list.size() <= 0) {
                    strZzf3 = zzaq.zzc.zzf();
                    zzhVar2 = zzhVar;
                } else {
                    zzhVar2 = zzhVar;
                    strZzf3 = zzhVar2.zza(list.get(0)).zzf();
                }
                return new zzai(Double.valueOf(str12.indexOf(strZzf3, (int) zzg.zza(list.size() >= 2 ? zzhVar2.zza(list.get(1)).zze().doubleValue() : 0.0d))));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final zzaq zzc() {
        return new zzas(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Boolean zzd() {
        return Boolean.valueOf(!this.zza.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Double zze() {
        if (this.zza.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.zza);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final String zzf() {
        return this.zza;
    }

    public final String toString() {
        return "\"" + this.zza + "\"";
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Iterator<zzaq> zzh() {
        return new zzav(this);
    }

    @Override // java.lang.Iterable
    public final Iterator<zzaq> iterator() {
        return new zzau(this);
    }

    public zzas(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzas) {
            return this.zza.equals(((zzas) obj).zza);
        }
        return false;
    }
}
