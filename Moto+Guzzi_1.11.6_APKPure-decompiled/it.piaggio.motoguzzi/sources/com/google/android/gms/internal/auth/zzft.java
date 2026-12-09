package com.google.android.gms.internal.auth;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import com.here.posclient.PositionEstimate;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.jexl2.parser.ParserConstants;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* JADX INFO: loaded from: classes3.dex */
final class zzft<T> implements zzgb<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzgz.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfq zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzfe zzl;
    private final zzgp<?, ?> zzm;
    private final zzeh<?> zzn;
    private final zzfv zzo;
    private final zzfl zzp;

    /* JADX WARN: Multi-variable type inference failed */
    private zzft(int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, zzfq zzfqVar, boolean z, boolean z2, int[] iArr3, int i3, int i4, zzfv zzfvVar, zzfe zzfeVar, zzgp<?, ?> zzgpVar, zzeh<?> zzehVar, zzfl zzflVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i;
        this.zzh = zzfqVar;
        this.zzi = z2;
        this.zzj = iArr3;
        this.zzk = i3;
        this.zzo = i4;
        this.zzl = zzfvVar;
        this.zzm = zzfeVar;
        this.zzn = zzgpVar;
        this.zzg = i2;
        this.zzp = zzehVar;
    }

    private static Field zzA(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    private final void zzB(T t, T t2, int i) {
        long jZzv = zzv(i) & 1048575;
        if (zzG(t2, i)) {
            Object objZzf = zzgz.zzf(t, jZzv);
            Object objZzf2 = zzgz.zzf(t2, jZzv);
            if (objZzf != null && objZzf2 != null) {
                zzgz.zzp(t, jZzv, zzev.zzg(objZzf, objZzf2));
                zzD(t, i);
            } else if (objZzf2 != null) {
                zzgz.zzp(t, jZzv, objZzf2);
                zzD(t, i);
            }
        }
    }

    private final void zzC(T t, T t2, int i) {
        int iZzv = zzv(i);
        int i2 = this.zzc[i];
        long j = iZzv & 1048575;
        if (zzJ(t2, i2, i)) {
            Object objZzf = zzJ(t, i2, i) ? zzgz.zzf(t, j) : null;
            Object objZzf2 = zzgz.zzf(t2, j);
            if (objZzf != null && objZzf2 != null) {
                zzgz.zzp(t, j, zzev.zzg(objZzf, objZzf2));
                zzE(t, i2, i);
            } else if (objZzf2 != null) {
                zzgz.zzp(t, j, objZzf2);
                zzE(t, i2, i);
            }
        }
    }

    private final void zzD(T t, int i) {
        int iZzs = zzs(i);
        long j = 1048575 & iZzs;
        if (j == 1048575) {
            return;
        }
        zzgz.zzn(t, j, (1 << (iZzs >>> 20)) | zzgz.zzc(t, j));
    }

    private final void zzE(T t, int i, int i2) {
        zzgz.zzn(t, zzs(i2) & 1048575, i);
    }

    private final boolean zzF(T t, T t2, int i) {
        return zzG(t, i) == zzG(t2, i);
    }

    private final boolean zzG(T t, int i) {
        int iZzs = zzs(i);
        long j = iZzs & 1048575;
        if (j != 1048575) {
            return (zzgz.zzc(t, j) & (1 << (iZzs >>> 20))) != 0;
        }
        int iZzv = zzv(i);
        long j2 = iZzv & 1048575;
        switch (zzu(iZzv)) {
            case 0:
                return zzgz.zza(t, j2) != 0.0d;
            case 1:
                return zzgz.zzb(t, j2) != 0.0f;
            case 2:
                return zzgz.zzd(t, j2) != 0;
            case 3:
                return zzgz.zzd(t, j2) != 0;
            case 4:
                return zzgz.zzc(t, j2) != 0;
            case 5:
                return zzgz.zzd(t, j2) != 0;
            case 6:
                return zzgz.zzc(t, j2) != 0;
            case 7:
                return zzgz.zzt(t, j2);
            case 8:
                Object objZzf = zzgz.zzf(t, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzeb) {
                    return !zzeb.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzgz.zzf(t, j2) != null;
            case 10:
                return !zzeb.zzb.equals(zzgz.zzf(t, j2));
            case 11:
                return zzgz.zzc(t, j2) != 0;
            case 12:
                return zzgz.zzc(t, j2) != 0;
            case 13:
                return zzgz.zzc(t, j2) != 0;
            case 14:
                return zzgz.zzd(t, j2) != 0;
            case 15:
                return zzgz.zzc(t, j2) != 0;
            case 16:
                return zzgz.zzd(t, j2) != 0;
            case 17:
                return zzgz.zzf(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzH(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzG(t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzI(Object obj, int i, zzgb zzgbVar) {
        return zzgbVar.zzi(zzgz.zzf(obj, i & 1048575));
    }

    private final boolean zzJ(T t, int i, int i2) {
        return zzgz.zzc(t, (long) (zzs(i2) & 1048575)) == i;
    }

    static zzgq zzc(Object obj) {
        zzeq zzeqVar = (zzeq) obj;
        zzgq zzgqVar = zzeqVar.zzc;
        if (zzgqVar != zzgq.zza()) {
            return zzgqVar;
        }
        zzgq zzgqVarZzc = zzgq.zzc();
        zzeqVar.zzc = zzgqVarZzc;
        return zzgqVarZzc;
    }

    static <T> zzft<T> zzj(Class<T> cls, zzfn zzfnVar, zzfv zzfvVar, zzfe zzfeVar, zzgp<?, ?> zzgpVar, zzeh<?> zzehVar, zzfl zzflVar) {
        if (zzfnVar instanceof zzga) {
            return zzk((zzga) zzfnVar, zzfvVar, zzfeVar, zzgpVar, zzehVar, zzflVar);
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0260  */
    /* JADX WARN: Code duplicated, block: B:127:0x0279  */
    /* JADX WARN: Code duplicated, block: B:128:0x027c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0373  */
    /* JADX WARN: Code duplicated, block: B:182:0x0388  */
    static <T> zzft<T> zzk(zzga zzgaVar, zzfv zzfvVar, zzfe zzfeVar, zzgp<?, ?> zzgpVar, zzeh<?> zzehVar, zzfl zzflVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        char cCharAt;
        int i6;
        char cCharAt2;
        int i7;
        char cCharAt3;
        int i8;
        char cCharAt4;
        int i9;
        char cCharAt5;
        int i10;
        char cCharAt6;
        int i11;
        char cCharAt7;
        int i12;
        char cCharAt8;
        int i13;
        int i14;
        int i15;
        int iObjectFieldOffset;
        int i16;
        int i17;
        int i18;
        Field fieldZzA;
        char cCharAt9;
        int i19;
        int i20;
        int i21;
        Object obj;
        Field fieldZzA2;
        int i22;
        Object obj2;
        Field fieldZzA3;
        int i23;
        char cCharAt10;
        int i24;
        int i25;
        char cCharAt11;
        int i26;
        char cCharAt12;
        int i27;
        char cCharAt13;
        boolean z = zzgaVar.zzc() == 2;
        String strZzd = zzgaVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i28 = 1;
            while (true) {
                i = i28 + 1;
                if (strZzd.charAt(i28) < 55296) {
                    break;
                }
                i28 = i;
            }
        } else {
            i = 1;
        }
        int i29 = i + 1;
        int iCharAt5 = strZzd.charAt(i);
        if (iCharAt5 >= 55296) {
            int i30 = iCharAt5 & 8191;
            int i31 = 13;
            while (true) {
                i27 = i29 + 1;
                cCharAt13 = strZzd.charAt(i29);
                if (cCharAt13 < 55296) {
                    break;
                }
                i30 |= (cCharAt13 & 8191) << i31;
                i31 += 13;
                i29 = i27;
            }
            iCharAt5 = i30 | (cCharAt13 << i31);
            i29 = i27;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i3 = 0;
            iCharAt4 = 0;
            i2 = 0;
            iArr = zza;
            i4 = 0;
        } else {
            int i32 = i29 + 1;
            int iCharAt6 = strZzd.charAt(i29);
            if (iCharAt6 >= 55296) {
                int i33 = iCharAt6 & 8191;
                int i34 = 13;
                while (true) {
                    i12 = i32 + 1;
                    cCharAt8 = strZzd.charAt(i32);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt8 & 8191) << i34;
                    i34 += 13;
                    i32 = i12;
                }
                iCharAt6 = i33 | (cCharAt8 << i34);
                i32 = i12;
            }
            int i35 = i32 + 1;
            int iCharAt7 = strZzd.charAt(i32);
            if (iCharAt7 >= 55296) {
                int i36 = iCharAt7 & 8191;
                int i37 = 13;
                while (true) {
                    i11 = i35 + 1;
                    cCharAt7 = strZzd.charAt(i35);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt7 & 8191) << i37;
                    i37 += 13;
                    i35 = i11;
                }
                iCharAt7 = i36 | (cCharAt7 << i37);
                i35 = i11;
            }
            int i38 = i35 + 1;
            iCharAt = strZzd.charAt(i35);
            if (iCharAt >= 55296) {
                int i39 = iCharAt & 8191;
                int i40 = 13;
                while (true) {
                    i10 = i38 + 1;
                    cCharAt6 = strZzd.charAt(i38);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt6 & 8191) << i40;
                    i40 += 13;
                    i38 = i10;
                }
                iCharAt = i39 | (cCharAt6 << i40);
                i38 = i10;
            }
            int i41 = i38 + 1;
            iCharAt2 = strZzd.charAt(i38);
            if (iCharAt2 >= 55296) {
                int i42 = iCharAt2 & 8191;
                int i43 = 13;
                while (true) {
                    i9 = i41 + 1;
                    cCharAt5 = strZzd.charAt(i41);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt5 & 8191) << i43;
                    i43 += 13;
                    i41 = i9;
                }
                iCharAt2 = i42 | (cCharAt5 << i43);
                i41 = i9;
            }
            int i44 = i41 + 1;
            iCharAt3 = strZzd.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i8 = i44 + 1;
                    cCharAt4 = strZzd.charAt(i44);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt4 & 8191) << i46;
                    i46 += 13;
                    i44 = i8;
                }
                iCharAt3 = i45 | (cCharAt4 << i46);
                i44 = i8;
            }
            int i47 = i44 + 1;
            int iCharAt8 = strZzd.charAt(i44);
            if (iCharAt8 >= 55296) {
                int i48 = iCharAt8 & 8191;
                int i49 = 13;
                while (true) {
                    i7 = i47 + 1;
                    cCharAt3 = strZzd.charAt(i47);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt3 & 8191) << i49;
                    i49 += 13;
                    i47 = i7;
                }
                iCharAt8 = i48 | (cCharAt3 << i49);
                i47 = i7;
            }
            int i50 = i47 + 1;
            int iCharAt9 = strZzd.charAt(i47);
            if (iCharAt9 >= 55296) {
                int i51 = iCharAt9 & 8191;
                int i52 = 13;
                while (true) {
                    i6 = i50 + 1;
                    cCharAt2 = strZzd.charAt(i50);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt2 & 8191) << i52;
                    i52 += 13;
                    i50 = i6;
                }
                iCharAt9 = i51 | (cCharAt2 << i52);
                i50 = i6;
            }
            int i53 = i50 + 1;
            iCharAt4 = strZzd.charAt(i50);
            if (iCharAt4 >= 55296) {
                int i54 = iCharAt4 & 8191;
                int i55 = 13;
                while (true) {
                    i5 = i53 + 1;
                    cCharAt = strZzd.charAt(i53);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i54 |= (cCharAt & 8191) << i55;
                    i55 += 13;
                    i53 = i5;
                }
                iCharAt4 = i54 | (cCharAt << i55);
                i53 = i5;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i2 = iCharAt6 + iCharAt6 + iCharAt7;
            i3 = iCharAt8;
            iArr = iArr2;
            i4 = iCharAt6;
            i29 = i53;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzgaVar.zze();
        Class<?> cls = zzgaVar.zza().getClass();
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 + iCharAt3];
        int i56 = i3 + iCharAt4;
        int i57 = i56;
        int i58 = iCharAt4;
        int i59 = 0;
        int i60 = 0;
        while (i29 < length) {
            int i61 = i29 + 1;
            int iCharAt10 = strZzd.charAt(i29);
            if (iCharAt10 >= c) {
                int i62 = iCharAt10 & 8191;
                int i63 = i61;
                int i64 = 13;
                while (true) {
                    i26 = i63 + 1;
                    cCharAt12 = strZzd.charAt(i63);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i62 |= (cCharAt12 & 8191) << i64;
                    i64 += 13;
                    i63 = i26;
                }
                iCharAt10 = i62 | (cCharAt12 << i64);
                i13 = i26;
            } else {
                i13 = i61;
            }
            int i65 = i13 + 1;
            int iCharAt11 = strZzd.charAt(i13);
            if (iCharAt11 >= c) {
                int i66 = iCharAt11 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i25 = i67 + 1;
                    cCharAt11 = strZzd.charAt(i67);
                    i14 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i66 |= (cCharAt11 & 8191) << i68;
                    i68 += 13;
                    i67 = i25;
                    length = i14;
                }
                iCharAt11 = i66 | (cCharAt11 << i68);
                i15 = i25;
            } else {
                i14 = length;
                i15 = i65;
            }
            int i69 = iCharAt11 & 255;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i60] = i59;
                i60++;
            }
            if (i69 >= 51) {
                int i70 = i15 + 1;
                int iCharAt12 = strZzd.charAt(i15);
                if (iCharAt12 >= 55296) {
                    int i71 = iCharAt12 & 8191;
                    int i72 = i70;
                    int i73 = 13;
                    while (true) {
                        i23 = i72 + 1;
                        cCharAt10 = strZzd.charAt(i72);
                        i24 = i71;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i71 = i24 | ((cCharAt10 & 8191) << i73);
                        i73 += 13;
                        i72 = i23;
                    }
                    iCharAt12 = i24 | (cCharAt10 << i73);
                    i19 = i23;
                } else {
                    i19 = i70;
                }
                int i74 = iCharAt12;
                int i75 = i69 - 51;
                int i76 = i19;
                if (i75 == 9 || i75 == 17) {
                    int i77 = i59 / 3;
                    i20 = i2 + 1;
                    objArr[i77 + i77 + 1] = objArrZze[i2];
                } else {
                    if (i75 == 12 && !z) {
                        int i78 = i59 / 3;
                        i20 = i2 + 1;
                        objArr[i78 + i78 + 1] = objArrZze[i2];
                    }
                    i21 = i74 + i74;
                    obj = objArrZze[i21];
                    if (obj instanceof Field) {
                        fieldZzA2 = (Field) obj;
                    } else {
                        fieldZzA2 = zzA(cls, (String) obj);
                        objArrZze[i21] = fieldZzA2;
                    }
                    int iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzA2);
                    i22 = i21 + 1;
                    obj2 = objArrZze[i22];
                    if (obj2 instanceof Field) {
                        fieldZzA3 = (Field) obj2;
                    } else {
                        fieldZzA3 = zzA(cls, (String) obj2);
                        objArrZze[i22] = fieldZzA3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzA3);
                    i17 = iObjectFieldOffset2;
                    strZzd = strZzd;
                    i29 = i76;
                    i16 = 0;
                }
                i2 = i20;
                i21 = i74 + i74;
                obj = objArrZze[i21];
                if (obj instanceof Field) {
                    fieldZzA2 = (Field) obj;
                } else {
                    fieldZzA2 = zzA(cls, (String) obj);
                    objArrZze[i21] = fieldZzA2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzA2);
                i22 = i21 + 1;
                obj2 = objArrZze[i22];
                if (obj2 instanceof Field) {
                    fieldZzA3 = (Field) obj2;
                } else {
                    fieldZzA3 = zzA(cls, (String) obj2);
                    objArrZze[i22] = fieldZzA3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzA3);
                i17 = iObjectFieldOffset3;
                strZzd = strZzd;
                i29 = i76;
                i16 = 0;
            } else {
                int i79 = i2 + 1;
                Field fieldZzA4 = zzA(cls, (String) objArrZze[i2]);
                if (i69 == 9 || i69 == 17) {
                    int i80 = i59 / 3;
                    objArr[i80 + i80 + 1] = fieldZzA4.getType();
                } else {
                    if (i69 == 27 || i69 == 49) {
                        int i81 = i59 / 3;
                        i2 += 2;
                        objArr[i81 + i81 + 1] = objArrZze[i79];
                    } else if (i69 == 12 || i69 == 30 || i69 == 44) {
                        if (!z) {
                            int i82 = i59 / 3;
                            i2 += 2;
                            objArr[i82 + i82 + 1] = objArrZze[i79];
                        }
                    } else if (i69 == 50) {
                        int i83 = i58 + 1;
                        iArr[i58] = i59;
                        int i84 = i59 / 3;
                        int i85 = i84 + i84;
                        int i86 = i2 + 2;
                        objArr[i85] = objArrZze[i79];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr[i85 + 1] = objArrZze[i86];
                            i2 += 3;
                        } else {
                            i2 = i86;
                        }
                        i58 = i83;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzA4);
                    iObjectFieldOffset = 1048575;
                    if ((iCharAt11 & 4096) == 4096 || i69 > 17) {
                        i29 = i15;
                        i16 = 0;
                    } else {
                        int i87 = i15 + 1;
                        int iCharAt13 = strZzd.charAt(i15);
                        if (iCharAt13 >= 55296) {
                            int i88 = iCharAt13 & 8191;
                            int i89 = 13;
                            while (true) {
                                i18 = i87 + 1;
                                cCharAt9 = strZzd.charAt(i87);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i88 |= (cCharAt9 & 8191) << i89;
                                i89 += 13;
                                i87 = i18;
                            }
                            iCharAt13 = i88 | (cCharAt9 << i89);
                        } else {
                            i18 = i87;
                        }
                        int i90 = i4 + i4 + (iCharAt13 / 32);
                        Object obj3 = objArrZze[i90];
                        if (obj3 instanceof Field) {
                            fieldZzA = (Field) obj3;
                        } else {
                            fieldZzA = zzA(cls, (String) obj3);
                            objArrZze[i90] = fieldZzA;
                        }
                        i16 = iCharAt13 % 32;
                        int i91 = i18;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzA);
                        i29 = i91;
                    }
                    if (i69 < 18 && i69 <= 49) {
                        iArr[i57] = iObjectFieldOffset4;
                        i57++;
                    }
                    i17 = iObjectFieldOffset4;
                }
                i2 = i79;
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldZzA4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 4096) {
                    i29 = i15;
                    i16 = 0;
                } else {
                    i29 = i15;
                    i16 = 0;
                }
                if (i69 < 18) {
                }
                i17 = iObjectFieldOffset5;
            }
            int i92 = i59 + 1;
            iArr4[i59] = iCharAt10;
            int i93 = i59 + 2;
            int i94 = i16;
            iArr4[i92] = ((iCharAt11 & 512) != 0 ? PositionEstimate.Value.CELL_NETWORK_TYPE : 0) | ((iCharAt11 & 256) != 0 ? PositionEstimate.Value.GNSS_QUALITY : 0) | (i69 << 20) | i17;
            i59 += 3;
            iArr4[i93] = (i94 << 20) | iObjectFieldOffset;
            iArr3 = iArr4;
            length = i14;
            strZzd = strZzd;
            c = 55296;
        }
        return new zzft<>(iArr3, objArr, iCharAt, iCharAt2, zzgaVar.zza(), z, false, iArr, iCharAt4, i56, zzfvVar, zzfeVar, zzgpVar, zzehVar, zzflVar, null);
    }

    private static <T> int zzl(T t, long j) {
        return ((Integer) zzgz.zzf(t, j)).intValue();
    }

    private final <K, V> int zzm(T t, byte[] bArr, int i, int i2, int i3, long j, zzdp zzdpVar) throws IOException {
        Unsafe unsafe = zzb;
        Object objZzz = zzz(i3);
        Object object = unsafe.getObject(t, j);
        if (!((zzfk) object).zze()) {
            zzfk<K, V> zzfkVarZzb = zzfk.zza().zzb();
            zzfl.zza(zzfkVarZzb, object);
            unsafe.putObject(t, j, zzfkVarZzb);
        }
        throw null;
    }

    private final int zzn(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzdp zzdpVar) throws IOException {
        Object object;
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(zzdq.zzn(bArr, i))));
                unsafe.putInt(t, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(zzdq.zzb(bArr, i))));
                unsafe.putInt(t, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iZzm = zzdq.zzm(bArr, i, zzdpVar);
                unsafe.putObject(t, j, Long.valueOf(zzdpVar.zzb));
                unsafe.putInt(t, j2, i4);
                return iZzm;
            case 55:
            case ParserConstants.STRING_LITERAL /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                int iZzj = zzdq.zzj(bArr, i, zzdpVar);
                unsafe.putObject(t, j, Integer.valueOf(zzdpVar.zza));
                unsafe.putInt(t, j2, i4);
                return iZzj;
            case ParserConstants.IDENTIFIER /* 56 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(zzdq.zzn(bArr, i)));
                unsafe.putInt(t, j2, i4);
                return i + 8;
            case ParserConstants.LETTER /* 57 */:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(zzdq.zzb(bArr, i)));
                unsafe.putInt(t, j2, i4);
                return i + 4;
            case ParserConstants.DIGIT /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                int iZzm2 = zzdq.zzm(bArr, i, zzdpVar);
                unsafe.putObject(t, j, Boolean.valueOf(zzdpVar.zzb != 0));
                unsafe.putInt(t, j2, i4);
                return iZzm2;
            case ParserConstants.REGISTER /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                int iZzj2 = zzdq.zzj(bArr, i, zzdpVar);
                int i9 = zzdpVar.zza;
                if (i9 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & PositionEstimate.Value.CELL_NETWORK_TYPE) != 0 && !zzhd.zzd(bArr, iZzj2, iZzj2 + i9)) {
                        throw zzew.zzb();
                    }
                    unsafe.putObject(t, j, new String(bArr, iZzj2, i9, zzev.zza));
                    iZzj2 += i9;
                }
                unsafe.putInt(t, j2, i4);
                return iZzj2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iZzd = zzdq.zzd(zzy(i8), bArr, i, i2, zzdpVar);
                object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, zzdpVar.zzc);
                } else {
                    unsafe.putObject(t, j, zzev.zzg(object, zzdpVar.zzc));
                }
                unsafe.putInt(t, j2, i4);
                return iZzd;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzdq.zza(bArr, i, zzdpVar);
                unsafe.putObject(t, j, zzdpVar.zzc);
                unsafe.putInt(t, j2, i4);
                return iZza;
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int iZzj3 = zzdq.zzj(bArr, i, zzdpVar);
                int i10 = zzdpVar.zza;
                zzet zzetVarZzx = zzx(i8);
                if (zzetVarZzx != null && !zzetVarZzx.zza()) {
                    zzc(t).zzf(i3, Long.valueOf(i10));
                    return iZzj3;
                }
                unsafe.putObject(t, j, Integer.valueOf(i10));
                unsafe.putInt(t, j2, i4);
                return iZzj3;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                int iZzj4 = zzdq.zzj(bArr, i, zzdpVar);
                unsafe.putObject(t, j, Integer.valueOf(zzee.zzb(zzdpVar.zza)));
                unsafe.putInt(t, j2, i4);
                return iZzj4;
            case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                int iZzm3 = zzdq.zzm(bArr, i, zzdpVar);
                unsafe.putObject(t, j, Long.valueOf(zzee.zzc(zzdpVar.zzb)));
                unsafe.putInt(t, j2, i4);
                return iZzm3;
            case 68:
                if (i5 == 3) {
                    int iZzc = zzdq.zzc(zzy(i8), bArr, i, i2, (i3 & (-8)) | 4, zzdpVar);
                    object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzdpVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzev.zzg(object, zzdpVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return iZzc;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x008d. Please report as an issue. */
    private final int zzo(T t, byte[] bArr, int i, int i2, zzdp zzdpVar) throws IOException {
        Unsafe unsafe;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int iZzj;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        zzft<T> zzftVar = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i16 = i2;
        zzdp zzdpVar2 = zzdpVar;
        Unsafe unsafe2 = zzb;
        int i17 = -1;
        int i18 = i;
        int i19 = -1;
        int i20 = 0;
        int i21 = 0;
        int i22 = 1048575;
        while (i18 < i16) {
            int iZzk = i18 + 1;
            int i23 = bArr2[i18];
            if (i23 < 0) {
                iZzk = zzdq.zzk(i23, bArr2, iZzk, zzdpVar2);
                i23 = zzdpVar2.zza;
            }
            int i24 = iZzk;
            int i25 = i23 >>> 3;
            int i26 = i23 & 7;
            int iZzr = i25 > i19 ? zzftVar.zzr(i25, i20 / 3) : zzftVar.zzq(i25);
            if (iZzr == i17) {
                t = t2;
                unsafe = unsafe2;
                i3 = i23;
                i4 = i17;
                i5 = i24;
                i6 = i25;
                i7 = 0;
            } else {
                int i27 = zzftVar.zzc[iZzr + 1];
                int iZzu = zzu(i27);
                int i28 = i23;
                int i29 = iZzr;
                long j = i27 & 1048575;
                if (iZzu <= 17) {
                    int i30 = zzftVar.zzc[i29 + 2];
                    int i31 = 1 << (i30 >>> 20);
                    int i32 = i30 & 1048575;
                    if (i32 != i22) {
                        if (i22 != 1048575) {
                            unsafe2.putInt(t2, i22, i21);
                            i10 = i32;
                            i9 = 1048575;
                        } else {
                            i9 = 1048575;
                            i10 = i32;
                        }
                        if (i10 != i9) {
                            i21 = unsafe2.getInt(t2, i10);
                        }
                        i22 = i10;
                    }
                    switch (iZzu) {
                        case 0:
                            i8 = i29;
                            if (i26 != 1) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                zzgz.zzl(t2, j, Double.longBitsToDouble(zzdq.zzn(bArr2, i24)));
                                i18 = i24 + 8;
                                i21 |= i31;
                                bArr2 = bArr;
                                i16 = i2;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 1:
                            i8 = i29;
                            if (i26 != 5) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                zzgz.zzm(t2, j, Float.intBitsToFloat(zzdq.zzb(bArr2, i24)));
                                i18 = i24 + 4;
                                i21 |= i31;
                                i16 = i2;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            i8 = i29;
                            if (i26 != 0) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                int iZzm = zzdq.zzm(bArr2, i24, zzdpVar2);
                                Unsafe unsafe3 = unsafe2;
                                T t3 = t2;
                                unsafe3.putLong(t3, j, zzdpVar2.zzb);
                                unsafe2 = unsafe3;
                                t2 = t3;
                                i21 |= i31;
                                i18 = iZzm;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                                i16 = i2;
                            }
                            break;
                        case 4:
                        case 11:
                            i8 = i29;
                            if (i26 != 0) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                iZzj = zzdq.zzj(bArr2, i24, zzdpVar2);
                                unsafe2.putInt(t2, j, zzdpVar2.zza);
                                i21 |= i31;
                                i16 = i2;
                                i18 = iZzj;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            i8 = i29;
                            if (i26 != 1) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                Unsafe unsafe4 = unsafe2;
                                T t4 = t2;
                                unsafe4.putLong(t4, j, zzdq.zzn(bArr2, i24));
                                unsafe2 = unsafe4;
                                t2 = t4;
                                i18 = i24 + 8;
                                i21 |= i31;
                                i16 = i2;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 6:
                        case 13:
                            i8 = i29;
                            if (i26 != 5) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                unsafe2.putInt(t2, j, zzdq.zzb(bArr2, i24));
                                i18 = i24 + 4;
                                i21 |= i31;
                                i16 = i2;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 7:
                            i8 = i29;
                            if (i26 != 0) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                int iZzm2 = zzdq.zzm(bArr2, i24, zzdpVar2);
                                zzgz.zzk(t2, j, zzdpVar2.zzb != 0);
                                i21 |= i31;
                                i18 = iZzm2;
                                i16 = i2;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 8:
                            i8 = i29;
                            if (i26 != 2) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                iZzj = (i27 & PositionEstimate.Value.CELL_NETWORK_TYPE) == 0 ? zzdq.zzg(bArr2, i24, zzdpVar2) : zzdq.zzh(bArr2, i24, zzdpVar2);
                                unsafe2.putObject(t2, j, zzdpVar2.zzc);
                                i21 |= i31;
                                i16 = i2;
                                i18 = iZzj;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 9:
                            i8 = i29;
                            if (i26 != 2) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                iZzj = zzdq.zzd(zzftVar.zzy(i8), bArr2, i24, i16, zzdpVar2);
                                Object object = unsafe2.getObject(t2, j);
                                if (object == null) {
                                    unsafe2.putObject(t2, j, zzdpVar2.zzc);
                                } else {
                                    unsafe2.putObject(t2, j, zzev.zzg(object, zzdpVar2.zzc));
                                }
                                i21 |= i31;
                                i18 = iZzj;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 10:
                            i8 = i29;
                            if (i26 != 2) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                iZzj = zzdq.zza(bArr2, i24, zzdpVar2);
                                unsafe2.putObject(t2, j, zzdpVar2.zzc);
                                i21 |= i31;
                                i18 = iZzj;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 12:
                            i8 = i29;
                            if (i26 != 0) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                iZzj = zzdq.zzj(bArr2, i24, zzdpVar2);
                                unsafe2.putInt(t2, j, zzdpVar2.zza);
                                i21 |= i31;
                                i18 = iZzj;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 15:
                            i8 = i29;
                            if (i26 != 0) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                iZzj = zzdq.zzj(bArr2, i24, zzdpVar2);
                                unsafe2.putInt(t2, j, zzee.zzb(zzdpVar2.zza));
                                i21 |= i31;
                                i18 = iZzj;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 16:
                            if (i26 != 0) {
                                i8 = i29;
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                int iZzm3 = zzdq.zzm(bArr2, i24, zzdpVar2);
                                Unsafe unsafe5 = unsafe2;
                                T t5 = t2;
                                unsafe5.putLong(t5, j, zzee.zzc(zzdpVar2.zzb));
                                unsafe2 = unsafe5;
                                t2 = t5;
                                i21 |= i31;
                                i18 = iZzm3;
                                i20 = i29;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        default:
                            i8 = i29;
                            i3 = i28 == true ? 1 : 0;
                            t = t2;
                            unsafe = unsafe2;
                            i5 = i24;
                            i6 = i25;
                            i4 = -1;
                            i7 = i8;
                            break;
                    }
                } else if (iZzu != 27) {
                    Unsafe unsafe6 = unsafe2;
                    if (iZzu <= 49) {
                        i11 = i21;
                        unsafe = unsafe6;
                        i4 = -1;
                        i14 = i22;
                        int iZzp = zzftVar.zzp(t, bArr, i24, i2, i28 == true ? 1 : 0, i25, i26, i29, i27, iZzu, j, zzdpVar);
                        i15 = i28 == true ? 1 : 0;
                        i13 = i25;
                        i7 = i29;
                        if (iZzp != i24) {
                            zzftVar = this;
                            t2 = t;
                            i16 = i2;
                            zzdpVar2 = zzdpVar;
                            i18 = iZzp;
                            i19 = i13;
                            i20 = i7;
                            i22 = i14;
                            i17 = -1;
                            unsafe2 = unsafe;
                            i21 = i11;
                            bArr2 = bArr;
                        } else {
                            i5 = iZzp;
                            i6 = i13;
                            i3 = i15;
                            i22 = i14;
                            i21 = i11;
                        }
                    } else {
                        i7 = i29;
                        i11 = i21;
                        unsafe = unsafe6;
                        i4 = -1;
                        i12 = i24;
                        i14 = i22;
                        i13 = i25;
                        i15 = i28 == true ? 1 : 0;
                        if (iZzu != 50) {
                            i6 = i13;
                            int iZzn = zzn(t, bArr, i12, i2, i15 == true ? 1 : 0, i6, i26, i27, iZzu, j, i7, zzdpVar);
                            t = t;
                            if (iZzn != i12) {
                                zzftVar = this;
                                zzdpVar2 = zzdpVar;
                                i19 = i6;
                                i18 = iZzn;
                                t2 = t;
                                i20 = i7;
                                i22 = i14;
                                i17 = -1;
                                unsafe2 = unsafe;
                                i21 = i11;
                                bArr2 = bArr;
                                i16 = i2;
                            } else {
                                i3 = i15 == true ? 1 : 0;
                                i5 = iZzn;
                                i22 = i14;
                                i21 = i11;
                            }
                        } else if (i26 == 2) {
                            int iZzm4 = zzm(t, bArr, i12, i2, i7, j, zzdpVar);
                            if (iZzm4 != i12) {
                                zzftVar = this;
                                t2 = t;
                                bArr2 = bArr;
                                i16 = i2;
                                zzdpVar2 = zzdpVar;
                                i18 = iZzm4;
                                i19 = i13;
                                i20 = i7;
                                i22 = i14;
                                i17 = -1;
                                unsafe2 = unsafe;
                                i21 = i11;
                            } else {
                                i5 = iZzm4;
                                i6 = i13;
                                i3 = i15;
                                i22 = i14;
                                i21 = i11;
                            }
                        } else {
                            i5 = i12;
                            i6 = i13;
                            i3 = i15;
                            i22 = i14;
                            i21 = i11;
                        }
                    }
                } else if (i26 == 2) {
                    zzeu zzeuVarZzd = (zzeu) unsafe2.getObject(t2, j);
                    if (!zzeuVarZzd.zzc()) {
                        int size = zzeuVarZzd.size();
                        zzeuVarZzd = zzeuVarZzd.zzd(size == 0 ? 10 : size + size);
                        unsafe2.putObject(t2, j, zzeuVarZzd);
                    }
                    int iZze = zzdq.zze(zzftVar.zzy(i29), i28 == true ? 1 : 0, bArr, i24, i2, zzeuVarZzd, zzdpVar2);
                    bArr2 = bArr;
                    zzdpVar2 = zzdpVar;
                    i18 = iZze;
                    i20 = i29;
                    i19 = i25;
                    unsafe2 = unsafe2;
                    i17 = -1;
                    t2 = t;
                    i16 = i2;
                } else {
                    i11 = i21;
                    i12 = i24;
                    i13 = i25;
                    unsafe = unsafe2;
                    i4 = -1;
                    i7 = i29;
                    i14 = i22;
                    i15 = i28 == true ? 1 : 0;
                    i5 = i12;
                    i6 = i13;
                    i3 = i15;
                    i22 = i14;
                    i21 = i11;
                }
            }
            int iZzi = zzdq.zzi(i3 == true ? 1 : 0, bArr, i5, i2, zzc(t), zzdpVar);
            bArr2 = bArr;
            zzdpVar2 = zzdpVar;
            i19 = i6;
            t2 = t;
            i20 = i7;
            i17 = i4;
            unsafe2 = unsafe;
            i16 = i2;
            i18 = iZzi;
            zzftVar = this;
        }
        Unsafe unsafe7 = unsafe2;
        int i33 = i16;
        int i34 = i22;
        int i35 = i21;
        T t6 = t2;
        if (i34 != 1048575) {
            unsafe7.putInt(t6, i34, i35);
        }
        if (i18 == i33) {
            return i18;
        }
        throw zzew.zzd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int zzp(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzdp zzdpVar) throws IOException {
        int iZzl;
        byte[] bArr2 = bArr;
        int i8 = i2;
        Unsafe unsafe = zzb;
        zzeu zzeuVarZzd = (zzeu) unsafe.getObject(t, j2);
        if (!zzeuVarZzd.zzc()) {
            int size = zzeuVarZzd.size();
            zzeuVarZzd = zzeuVarZzd.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(t, j2, zzeuVarZzd);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzef zzefVar = (zzef) zzeuVarZzd;
                    int iZzj = zzdq.zzj(bArr2, i, zzdpVar);
                    int i9 = zzdpVar.zza + iZzj;
                    while (iZzj < i9) {
                        zzefVar.zze(Double.longBitsToDouble(zzdq.zzn(bArr2, iZzj)));
                        iZzj += 8;
                    }
                    if (iZzj == i9) {
                        return iZzj;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 1) {
                    zzef zzefVar2 = (zzef) zzeuVarZzd;
                    zzefVar2.zze(Double.longBitsToDouble(zzdq.zzn(bArr, i)));
                    int i10 = i + 8;
                    while (i10 < i8) {
                        int iZzj2 = zzdq.zzj(bArr2, i10, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return i10;
                        }
                        zzefVar2.zze(Double.longBitsToDouble(zzdq.zzn(bArr2, iZzj2)));
                        i10 = iZzj2 + 8;
                    }
                    return i10;
                }
                return i;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzem zzemVar = (zzem) zzeuVarZzd;
                    int iZzj3 = zzdq.zzj(bArr2, i, zzdpVar);
                    int i11 = zzdpVar.zza + iZzj3;
                    while (iZzj3 < i11) {
                        zzemVar.zze(Float.intBitsToFloat(zzdq.zzb(bArr2, iZzj3)));
                        iZzj3 += 4;
                    }
                    if (iZzj3 == i11) {
                        return iZzj3;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 5) {
                    zzem zzemVar2 = (zzem) zzeuVarZzd;
                    zzemVar2.zze(Float.intBitsToFloat(zzdq.zzb(bArr, i)));
                    int i12 = i + 4;
                    while (i12 < i8) {
                        int iZzj4 = zzdq.zzj(bArr2, i12, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return i12;
                        }
                        zzemVar2.zze(Float.intBitsToFloat(zzdq.zzb(bArr2, iZzj4)));
                        i12 = iZzj4 + 4;
                    }
                    return i12;
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzff zzffVar = (zzff) zzeuVarZzd;
                    int iZzj5 = zzdq.zzj(bArr2, i, zzdpVar);
                    int i13 = zzdpVar.zza + iZzj5;
                    while (iZzj5 < i13) {
                        iZzj5 = zzdq.zzm(bArr2, iZzj5, zzdpVar);
                        zzffVar.zze(zzdpVar.zzb);
                    }
                    if (iZzj5 == i13) {
                        return iZzj5;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 0) {
                    zzff zzffVar2 = (zzff) zzeuVarZzd;
                    int iZzm = zzdq.zzm(bArr2, i, zzdpVar);
                    zzffVar2.zze(zzdpVar.zzb);
                    while (iZzm < i8) {
                        int iZzj6 = zzdq.zzj(bArr2, iZzm, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return iZzm;
                        }
                        iZzm = zzdq.zzm(bArr2, iZzj6, zzdpVar);
                        zzffVar2.zze(zzdpVar.zzb);
                    }
                    return iZzm;
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzdq.zzf(bArr2, i, zzeuVarZzd, zzdpVar);
                }
                if (i5 == 0) {
                    return zzdq.zzl(i3, bArr2, i, i8, zzeuVarZzd, zzdpVar);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzff zzffVar3 = (zzff) zzeuVarZzd;
                    int iZzj7 = zzdq.zzj(bArr2, i, zzdpVar);
                    int i14 = zzdpVar.zza + iZzj7;
                    while (iZzj7 < i14) {
                        zzffVar3.zze(zzdq.zzn(bArr2, iZzj7));
                        iZzj7 += 8;
                    }
                    if (iZzj7 == i14) {
                        return iZzj7;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 1) {
                    zzff zzffVar4 = (zzff) zzeuVarZzd;
                    zzffVar4.zze(zzdq.zzn(bArr, i));
                    int i15 = i + 8;
                    while (i15 < i8) {
                        int iZzj8 = zzdq.zzj(bArr2, i15, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return i15;
                        }
                        zzffVar4.zze(zzdq.zzn(bArr2, iZzj8));
                        i15 = iZzj8 + 8;
                    }
                    return i15;
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzer zzerVar = (zzer) zzeuVarZzd;
                    int iZzj9 = zzdq.zzj(bArr2, i, zzdpVar);
                    int i16 = zzdpVar.zza + iZzj9;
                    while (iZzj9 < i16) {
                        zzerVar.zze(zzdq.zzb(bArr2, iZzj9));
                        iZzj9 += 4;
                    }
                    if (iZzj9 == i16) {
                        return iZzj9;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 5) {
                    zzer zzerVar2 = (zzer) zzeuVarZzd;
                    zzerVar2.zze(zzdq.zzb(bArr, i));
                    int i17 = i + 4;
                    while (i17 < i8) {
                        int iZzj10 = zzdq.zzj(bArr2, i17, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return i17;
                        }
                        zzerVar2.zze(zzdq.zzb(bArr2, iZzj10));
                        i17 = iZzj10 + 4;
                    }
                    return i17;
                }
                return i;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzdr zzdrVar = (zzdr) zzeuVarZzd;
                    int iZzj11 = zzdq.zzj(bArr2, i, zzdpVar);
                    int i18 = zzdpVar.zza + iZzj11;
                    while (iZzj11 < i18) {
                        iZzj11 = zzdq.zzm(bArr2, iZzj11, zzdpVar);
                        zzdrVar.zze(zzdpVar.zzb != 0);
                    }
                    if (iZzj11 == i18) {
                        return iZzj11;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 0) {
                    zzdr zzdrVar2 = (zzdr) zzeuVarZzd;
                    int iZzm2 = zzdq.zzm(bArr2, i, zzdpVar);
                    zzdrVar2.zze(zzdpVar.zzb != 0);
                    while (iZzm2 < i8) {
                        int iZzj12 = zzdq.zzj(bArr2, iZzm2, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return iZzm2;
                        }
                        iZzm2 = zzdq.zzm(bArr2, iZzj12, zzdpVar);
                        zzdrVar2.zze(zzdpVar.zzb != 0);
                    }
                    return iZzm2;
                }
                return i;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int iZzj13 = zzdq.zzj(bArr2, i, zzdpVar);
                        int i19 = zzdpVar.zza;
                        if (i19 < 0) {
                            throw zzew.zzc();
                        }
                        if (i19 == 0) {
                            zzeuVarZzd.add("");
                        } else {
                            zzeuVarZzd.add(new String(bArr2, iZzj13, i19, zzev.zza));
                            iZzj13 += i19;
                        }
                        while (iZzj13 < i8) {
                            int iZzj14 = zzdq.zzj(bArr2, iZzj13, zzdpVar);
                            if (i3 != zzdpVar.zza) {
                                return iZzj13;
                            }
                            iZzj13 = zzdq.zzj(bArr2, iZzj14, zzdpVar);
                            int i20 = zzdpVar.zza;
                            if (i20 < 0) {
                                throw zzew.zzc();
                            }
                            if (i20 == 0) {
                                zzeuVarZzd.add("");
                            } else {
                                zzeuVarZzd.add(new String(bArr2, iZzj13, i20, zzev.zza));
                                iZzj13 += i20;
                            }
                        }
                        return iZzj13;
                    }
                    int iZzj15 = zzdq.zzj(bArr2, i, zzdpVar);
                    int i21 = zzdpVar.zza;
                    if (i21 < 0) {
                        throw zzew.zzc();
                    }
                    if (i21 == 0) {
                        zzeuVarZzd.add("");
                    } else {
                        int i22 = iZzj15 + i21;
                        if (!zzhd.zzd(bArr2, iZzj15, i22)) {
                            throw zzew.zzb();
                        }
                        zzeuVarZzd.add(new String(bArr2, iZzj15, i21, zzev.zza));
                        iZzj15 = i22;
                    }
                    while (iZzj15 < i8) {
                        int iZzj16 = zzdq.zzj(bArr2, iZzj15, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return iZzj15;
                        }
                        iZzj15 = zzdq.zzj(bArr2, iZzj16, zzdpVar);
                        int i23 = zzdpVar.zza;
                        if (i23 < 0) {
                            throw zzew.zzc();
                        }
                        if (i23 == 0) {
                            zzeuVarZzd.add("");
                        } else {
                            int i24 = iZzj15 + i23;
                            if (!zzhd.zzd(bArr2, iZzj15, i24)) {
                                throw zzew.zzb();
                            }
                            zzeuVarZzd.add(new String(bArr2, iZzj15, i23, zzev.zza));
                            iZzj15 = i24;
                        }
                    }
                    return iZzj15;
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return zzdq.zze(zzy(i6), i3, bArr2, i, i8, zzeuVarZzd, zzdpVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int iZzj17 = zzdq.zzj(bArr2, i, zzdpVar);
                    int i25 = zzdpVar.zza;
                    if (i25 < 0) {
                        throw zzew.zzc();
                    }
                    if (i25 > bArr2.length - iZzj17) {
                        throw zzew.zzf();
                    }
                    if (i25 == 0) {
                        zzeuVarZzd.add(zzeb.zzb);
                    } else {
                        zzeuVarZzd.add(zzeb.zzk(bArr2, iZzj17, i25));
                        iZzj17 += i25;
                    }
                    while (iZzj17 < i8) {
                        int iZzj18 = zzdq.zzj(bArr2, iZzj17, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return iZzj17;
                        }
                        iZzj17 = zzdq.zzj(bArr2, iZzj18, zzdpVar);
                        int i26 = zzdpVar.zza;
                        if (i26 < 0) {
                            throw zzew.zzc();
                        }
                        if (i26 > bArr2.length - iZzj17) {
                            throw zzew.zzf();
                        }
                        if (i26 == 0) {
                            zzeuVarZzd.add(zzeb.zzb);
                        } else {
                            zzeuVarZzd.add(zzeb.zzk(bArr2, iZzj17, i26));
                            iZzj17 += i26;
                        }
                    }
                    return iZzj17;
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZzl = zzdq.zzl(i3, bArr2, i, i8, zzeuVarZzd, zzdpVar);
                    }
                    return i;
                }
                iZzl = zzdq.zzf(bArr2, i, zzeuVarZzd, zzdpVar);
                zzeq zzeqVar = (zzeq) t;
                zzgq zzgqVar = zzeqVar.zzc;
                if (zzgqVar == zzgq.zza()) {
                    zzgqVar = null;
                }
                Object objZzd = zzgd.zzd(i4, zzeuVarZzd, zzx(i6), zzgqVar, this.zzm);
                if (objZzd == null) {
                    return iZzl;
                }
                zzeqVar.zzc = (zzgq) objZzd;
                return iZzl;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzer zzerVar3 = (zzer) zzeuVarZzd;
                    int iZzj19 = zzdq.zzj(bArr2, i, zzdpVar);
                    int i27 = zzdpVar.zza + iZzj19;
                    while (iZzj19 < i27) {
                        iZzj19 = zzdq.zzj(bArr2, iZzj19, zzdpVar);
                        zzerVar3.zze(zzee.zzb(zzdpVar.zza));
                    }
                    if (iZzj19 == i27) {
                        return iZzj19;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 0) {
                    zzer zzerVar4 = (zzer) zzeuVarZzd;
                    int iZzj20 = zzdq.zzj(bArr2, i, zzdpVar);
                    zzerVar4.zze(zzee.zzb(zzdpVar.zza));
                    while (iZzj20 < i8) {
                        int iZzj21 = zzdq.zzj(bArr2, iZzj20, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return iZzj20;
                        }
                        iZzj20 = zzdq.zzj(bArr2, iZzj21, zzdpVar);
                        zzerVar4.zze(zzee.zzb(zzdpVar.zza));
                    }
                    return iZzj20;
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzff zzffVar5 = (zzff) zzeuVarZzd;
                    int iZzj22 = zzdq.zzj(bArr2, i, zzdpVar);
                    int i28 = zzdpVar.zza + iZzj22;
                    while (iZzj22 < i28) {
                        iZzj22 = zzdq.zzm(bArr2, iZzj22, zzdpVar);
                        zzffVar5.zze(zzee.zzc(zzdpVar.zzb));
                    }
                    if (iZzj22 == i28) {
                        return iZzj22;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 0) {
                    zzff zzffVar6 = (zzff) zzeuVarZzd;
                    int iZzm3 = zzdq.zzm(bArr2, i, zzdpVar);
                    zzffVar6.zze(zzee.zzc(zzdpVar.zzb));
                    while (iZzm3 < i8) {
                        int iZzj23 = zzdq.zzj(bArr2, iZzm3, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return iZzm3;
                        }
                        iZzm3 = zzdq.zzm(bArr2, iZzj23, zzdpVar);
                        zzffVar6.zze(zzee.zzc(zzdpVar.zzb));
                    }
                    return iZzm3;
                }
                return i;
            default:
                if (i5 == 3) {
                    zzgb zzgbVarZzy = zzy(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int iZzc = zzdq.zzc(zzgbVarZzy, bArr2, i, i8, i29, zzdpVar);
                    zzeuVarZzd.add(zzdpVar.zzc);
                    while (iZzc < i8) {
                        int iZzj24 = zzdq.zzj(bArr2, iZzc, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return iZzc;
                        }
                        iZzc = zzdq.zzc(zzgbVarZzy, bArr2, iZzj24, i8, i29, zzdpVar);
                        zzeuVarZzd.add(zzdpVar.zzc);
                        bArr2 = bArr;
                        i8 = i2;
                    }
                    return iZzc;
                }
                return i;
        }
    }

    private final int zzq(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzt(i, 0);
    }

    private final int zzr(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzt(i, i2);
    }

    private final int zzs(int i) {
        return this.zzc[i + 2];
    }

    private final int zzt(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzu(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzv(int i) {
        return this.zzc[i + 1];
    }

    private static <T> long zzw(T t, long j) {
        return ((Long) zzgz.zzf(t, j)).longValue();
    }

    private final zzet zzx(int i) {
        int i2 = i / 3;
        return (zzet) this.zzd[i2 + i2 + 1];
    }

    private final zzgb zzy(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzgb zzgbVar = (zzgb) this.zzd[i3];
        if (zzgbVar != null) {
            return zzgbVar;
        }
        zzgb<T> zzgbVarZzb = zzfy.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzgbVarZzb;
        return zzgbVarZzb;
    }

    private final Object zzz(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    @Override // com.google.android.gms.internal.auth.zzgb
    public final int zza(T t) {
        int i;
        int iZzc;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzv = zzv(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzv;
            int iHashCode = 37;
            switch (zzu(iZzv)) {
                case 0:
                    i = i2 * 53;
                    iZzc = zzev.zzc(Double.doubleToLongBits(zzgz.zza(t, j)));
                    i2 = i + iZzc;
                    break;
                case 1:
                    i = i2 * 53;
                    iZzc = Float.floatToIntBits(zzgz.zzb(t, j));
                    i2 = i + iZzc;
                    break;
                case 2:
                    i = i2 * 53;
                    iZzc = zzev.zzc(zzgz.zzd(t, j));
                    i2 = i + iZzc;
                    break;
                case 3:
                    i = i2 * 53;
                    iZzc = zzev.zzc(zzgz.zzd(t, j));
                    i2 = i + iZzc;
                    break;
                case 4:
                    i = i2 * 53;
                    iZzc = zzgz.zzc(t, j);
                    i2 = i + iZzc;
                    break;
                case 5:
                    i = i2 * 53;
                    iZzc = zzev.zzc(zzgz.zzd(t, j));
                    i2 = i + iZzc;
                    break;
                case 6:
                    i = i2 * 53;
                    iZzc = zzgz.zzc(t, j);
                    i2 = i + iZzc;
                    break;
                case 7:
                    i = i2 * 53;
                    iZzc = zzev.zza(zzgz.zzt(t, j));
                    i2 = i + iZzc;
                    break;
                case 8:
                    i = i2 * 53;
                    iZzc = ((String) zzgz.zzf(t, j)).hashCode();
                    i2 = i + iZzc;
                    break;
                case 9:
                    Object objZzf = zzgz.zzf(t, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZzc = zzgz.zzf(t, j).hashCode();
                    i2 = i + iZzc;
                    break;
                case 11:
                    i = i2 * 53;
                    iZzc = zzgz.zzc(t, j);
                    i2 = i + iZzc;
                    break;
                case 12:
                    i = i2 * 53;
                    iZzc = zzgz.zzc(t, j);
                    i2 = i + iZzc;
                    break;
                case 13:
                    i = i2 * 53;
                    iZzc = zzgz.zzc(t, j);
                    i2 = i + iZzc;
                    break;
                case 14:
                    i = i2 * 53;
                    iZzc = zzev.zzc(zzgz.zzd(t, j));
                    i2 = i + iZzc;
                    break;
                case 15:
                    i = i2 * 53;
                    iZzc = zzgz.zzc(t, j);
                    i2 = i + iZzc;
                    break;
                case 16:
                    i = i2 * 53;
                    iZzc = zzev.zzc(zzgz.zzd(t, j));
                    i2 = i + iZzc;
                    break;
                case 17:
                    Object objZzf2 = zzgz.zzf(t, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iZzc = zzgz.zzf(t, j).hashCode();
                    i2 = i + iZzc;
                    break;
                case 50:
                    i = i2 * 53;
                    iZzc = zzgz.zzf(t, j).hashCode();
                    i2 = i + iZzc;
                    break;
                case 51:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zzc(Double.doubleToLongBits(((Double) zzgz.zzf(t, j)).doubleValue()));
                        i2 = i + iZzc;
                    }
                    break;
                case 52:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = Float.floatToIntBits(((Float) zzgz.zzf(t, j)).floatValue());
                        i2 = i + iZzc;
                    }
                    break;
                case 53:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zzc(zzw(t, j));
                        i2 = i + iZzc;
                    }
                    break;
                case 54:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zzc(zzw(t, j));
                        i2 = i + iZzc;
                    }
                    break;
                case 55:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzl(t, j);
                        i2 = i + iZzc;
                    }
                    break;
                case ParserConstants.IDENTIFIER /* 56 */:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zzc(zzw(t, j));
                        i2 = i + iZzc;
                    }
                    break;
                case ParserConstants.LETTER /* 57 */:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzl(t, j);
                        i2 = i + iZzc;
                    }
                    break;
                case ParserConstants.DIGIT /* 58 */:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zza(((Boolean) zzgz.zzf(t, j)).booleanValue());
                        i2 = i + iZzc;
                    }
                    break;
                case ParserConstants.REGISTER /* 59 */:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = ((String) zzgz.zzf(t, j)).hashCode();
                        i2 = i + iZzc;
                    }
                    break;
                case 60:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzgz.zzf(t, j).hashCode();
                        i2 = i + iZzc;
                    }
                    break;
                case 61:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzgz.zzf(t, j).hashCode();
                        i2 = i + iZzc;
                    }
                    break;
                case ParserConstants.STRING_LITERAL /* 62 */:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzl(t, j);
                        i2 = i + iZzc;
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzl(t, j);
                        i2 = i + iZzc;
                    }
                    break;
                case 64:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzl(t, j);
                        i2 = i + iZzc;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zzc(zzw(t, j));
                        i2 = i + iZzc;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzl(t, j);
                        i2 = i + iZzc;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zzc(zzw(t, j));
                        i2 = i + iZzc;
                    }
                    break;
                case 68:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzgz.zzf(t, j).hashCode();
                        i2 = i + iZzc;
                    }
                    break;
            }
        }
        return (i2 * 53) + this.zzm.zza(t).hashCode();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x008d. Please report as an issue. */
    final int zzb(T t, byte[] bArr, int i, int i2, int i3, zzdp zzdpVar) throws IOException {
        zzft<T> zzftVar;
        Unsafe unsafe;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iZzm;
        T t2;
        Unsafe unsafe2;
        int iZzm2;
        int i14;
        zzft<T> zzftVar2 = this;
        T t3 = t;
        byte[] bArr2 = bArr;
        int i15 = i2;
        zzdp zzdpVar2 = zzdpVar;
        Unsafe unsafe3 = zzb;
        int iZzg = i;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = -1;
        int i20 = 1048575;
        while (true) {
            if (iZzg < i15) {
                int iZzk = iZzg + 1;
                int i21 = bArr2[iZzg];
                if (i21 < 0) {
                    iZzk = zzdq.zzk(i21, bArr2, iZzk, zzdpVar2);
                    i21 = zzdpVar2.zza;
                }
                i16 = i21;
                int i22 = iZzk;
                int i23 = (i16 == true ? 1 : 0) >>> 3;
                int i24 = (i16 == true ? 1 : 0) & 7;
                int iZzr = i23 > i19 ? zzftVar2.zzr(i23, i17 / 3) : zzftVar2.zzq(i23);
                if (iZzr == -1) {
                    t3 = t3;
                    i6 = i23;
                    i7 = i16 == true ? 1 : 0;
                    i8 = 0;
                    i5 = 1048575;
                    zzftVar = zzftVar2;
                    unsafe = unsafe3;
                    i9 = i22;
                } else {
                    int i25 = zzftVar2.zzc[iZzr + 1];
                    int iZzu = zzu(i25);
                    i6 = i23;
                    int i26 = iZzr;
                    long j = i25 & 1048575;
                    if (iZzu <= 17) {
                        int i27 = zzftVar2.zzc[i26 + 2];
                        int i28 = 1 << (i27 >>> 20);
                        int i29 = i27 & 1048575;
                        if (i29 != i20) {
                            i5 = 1048575;
                            if (i20 != 1048575) {
                                unsafe3.putInt(t3, i20, i18);
                            }
                            i18 = unsafe3.getInt(t3, i29);
                            i20 = i29;
                        } else {
                            i5 = 1048575;
                        }
                        switch (iZzu) {
                            case 0:
                                i10 = i22;
                                i11 = i20;
                                i8 = i26;
                                i12 = i18;
                                if (i24 == 1) {
                                    zzgz.zzl(t3, j, Double.longBitsToDouble(zzdq.zzn(bArr2, i10)));
                                    iZzg = i10 + 8;
                                    i18 = i12 | i28;
                                    i20 = i11;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    t3 = t3;
                                    i22 = i10;
                                    Unsafe unsafe4 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe4;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            case 1:
                                i10 = i22;
                                i11 = i20;
                                i8 = i26;
                                i12 = i18;
                                if (i24 == 5) {
                                    zzgz.zzm(t3, j, Float.intBitsToFloat(zzdq.zzb(bArr2, i10)));
                                    iZzg = i10 + 4;
                                    i18 = i12 | i28;
                                    i20 = i11;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    t3 = t3;
                                    i22 = i10;
                                    Unsafe unsafe5 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe5;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            case 2:
                            case 3:
                                i13 = i22;
                                i8 = i26;
                                if (i24 == 0) {
                                    iZzm = zzdq.zzm(bArr2, i13, zzdpVar2);
                                    Unsafe unsafe6 = unsafe3;
                                    t2 = t3;
                                    unsafe2 = unsafe6;
                                    unsafe2.putLong(t2, j, zzdpVar2.zzb);
                                    T t4 = t2;
                                    unsafe3 = unsafe2;
                                    t3 = t4;
                                    i18 |= i28;
                                    iZzg = iZzm;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    i22 = i13;
                                    i11 = i20;
                                    i12 = i18;
                                    Unsafe unsafe7 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe7;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            case 4:
                            case 11:
                                i13 = i22;
                                i8 = i26;
                                if (i24 == 0) {
                                    int iZzj = zzdq.zzj(bArr2, i13, zzdpVar2);
                                    unsafe3.putInt(t3, j, zzdpVar2.zza);
                                    i18 |= i28;
                                    iZzg = iZzj;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    i22 = i13;
                                    i11 = i20;
                                    i12 = i18;
                                    Unsafe unsafe8 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe8;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            case 5:
                            case 14:
                                i8 = i26;
                                if (i24 == 1) {
                                    Unsafe unsafe9 = unsafe3;
                                    T t5 = t3;
                                    unsafe9.putLong(t5, j, zzdq.zzn(bArr2, i22));
                                    unsafe3 = unsafe9;
                                    t3 = t5;
                                    iZzg = i22 + 8;
                                    i18 |= i28;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    i11 = i20;
                                    i12 = i18;
                                    Unsafe unsafe10 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe10;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            case 6:
                            case 13:
                                i8 = i26;
                                if (i24 == 5) {
                                    unsafe3.putInt(t3, j, zzdq.zzb(bArr2, i22));
                                    iZzg = i22 + 4;
                                    i18 |= i28;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    i11 = i20;
                                    i12 = i18;
                                    Unsafe unsafe11 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe11;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            case 7:
                                i8 = i26;
                                if (i24 == 0) {
                                    iZzm2 = zzdq.zzm(bArr2, i22, zzdpVar2);
                                    zzgz.zzk(t3, j, zzdpVar2.zzb != 0);
                                    i18 |= i28;
                                    iZzg = iZzm2;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    i11 = i20;
                                    i12 = i18;
                                    Unsafe unsafe12 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe12;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            case 8:
                                i8 = i26;
                                if (i24 == 2) {
                                    iZzg = (i25 & PositionEstimate.Value.CELL_NETWORK_TYPE) == 0 ? zzdq.zzg(bArr2, i22, zzdpVar2) : zzdq.zzh(bArr2, i22, zzdpVar2);
                                    unsafe3.putObject(t3, j, zzdpVar2.zzc);
                                    i18 |= i28;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    i11 = i20;
                                    i12 = i18;
                                    Unsafe unsafe13 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe13;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            case 9:
                                i8 = i26;
                                if (i24 == 2) {
                                    iZzg = zzdq.zzd(zzftVar2.zzy(i8), bArr2, i22, i15, zzdpVar2);
                                    if ((i18 & i28) == 0) {
                                        unsafe3.putObject(t3, j, zzdpVar2.zzc);
                                    } else {
                                        unsafe3.putObject(t3, j, zzev.zzg(unsafe3.getObject(t3, j), zzdpVar2.zzc));
                                    }
                                    i18 |= i28;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    i11 = i20;
                                    i12 = i18;
                                    Unsafe unsafe14 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe14;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            case 10:
                                i8 = i26;
                                if (i24 == 2) {
                                    iZzg = zzdq.zza(bArr2, i22, zzdpVar2);
                                    unsafe3.putObject(t3, j, zzdpVar2.zzc);
                                    i18 |= i28;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    i11 = i20;
                                    i12 = i18;
                                    Unsafe unsafe15 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe15;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            case 12:
                                i8 = i26;
                                if (i24 == 0) {
                                    int iZzj2 = zzdq.zzj(bArr2, i22, zzdpVar2);
                                    int i30 = zzdpVar2.zza;
                                    zzet zzetVarZzx = zzftVar2.zzx(i8);
                                    if (zzetVarZzx == null || zzetVarZzx.zza()) {
                                        iZzm2 = iZzj2;
                                        unsafe3.putInt(t3, j, i30);
                                        i18 |= i28;
                                    } else {
                                        iZzm2 = iZzj2;
                                        zzc(t3).zzf(i16 == true ? 1 : 0, Long.valueOf(i30));
                                    }
                                    iZzg = iZzm2;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    i11 = i20;
                                    i12 = i18;
                                    Unsafe unsafe16 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe16;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            case 15:
                                i8 = i26;
                                if (i24 == 0) {
                                    iZzg = zzdq.zzj(bArr2, i22, zzdpVar2);
                                    unsafe3.putInt(t3, j, zzee.zzb(zzdpVar2.zza));
                                    i18 |= i28;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    i11 = i20;
                                    i12 = i18;
                                    Unsafe unsafe17 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe17;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            case 16:
                                if (i24 == 0) {
                                    iZzm = zzdq.zzm(bArr2, i22, zzdpVar2);
                                    Unsafe unsafe18 = unsafe3;
                                    t2 = t3;
                                    unsafe2 = unsafe18;
                                    i8 = i26;
                                    unsafe2.putLong(t2, j, zzee.zzc(zzdpVar2.zzb));
                                    T t6 = t2;
                                    unsafe3 = unsafe2;
                                    t3 = t6;
                                    i18 |= i28;
                                    iZzg = iZzm;
                                    i17 = i8;
                                    i19 = i6;
                                } else {
                                    i8 = i26;
                                    i11 = i20;
                                    i12 = i18;
                                    Unsafe unsafe19 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe19;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                            default:
                                i10 = i22;
                                i11 = i20;
                                i8 = i26;
                                i12 = i18;
                                if (i24 == 3) {
                                    zzdp zzdpVar3 = zzdpVar2;
                                    Unsafe unsafe20 = unsafe3;
                                    iZzg = zzdq.zzc(zzftVar2.zzy(i8), bArr2, i10, i15, (i6 << 3) | 4, zzdpVar3);
                                    if ((i12 & i28) == 0) {
                                        unsafe20.putObject(t, j, zzdpVar3.zzc);
                                    } else {
                                        unsafe20.putObject(t, j, zzev.zzg(unsafe20.getObject(t, j), zzdpVar3.zzc));
                                    }
                                    i18 = i12 | i28;
                                    bArr2 = bArr;
                                    i20 = i11;
                                    t3 = t;
                                    i17 = i8;
                                    unsafe3 = unsafe20;
                                    i15 = i2;
                                    zzdpVar2 = zzdpVar3;
                                    i19 = i6;
                                } else {
                                    t3 = t3;
                                    i22 = i10;
                                    Unsafe unsafe110 = unsafe3;
                                    i20 = i11;
                                    zzftVar = zzftVar2;
                                    i9 = i22;
                                    unsafe = unsafe110;
                                    i7 = i16 == true ? 1 : 0;
                                    i18 = i12;
                                }
                                break;
                        }
                    } else {
                        T t7 = t3;
                        zzdp zzdpVar4 = zzdpVar2;
                        i5 = 1048575;
                        Unsafe unsafe21 = unsafe3;
                        int i31 = i20;
                        int i32 = i18;
                        if (iZzu == 27) {
                            if (i24 == 2) {
                                zzeu zzeuVarZzd = (zzeu) unsafe21.getObject(t7, j);
                                if (!zzeuVarZzd.zzc()) {
                                    int size = zzeuVarZzd.size();
                                    zzeuVarZzd = zzeuVarZzd.zzd(size == 0 ? 10 : size + size);
                                    unsafe21.putObject(t7, j, zzeuVarZzd);
                                }
                                bArr2 = bArr;
                                iZzg = zzdq.zze(zzftVar2.zzy(i26), i16 == true ? 1 : 0, bArr, i22, i2, zzeuVarZzd, zzdpVar4);
                                i16 = i16 == true ? 1 : 0;
                                t3 = t7;
                                unsafe3 = unsafe21;
                                i17 = i26;
                                i19 = i6;
                                i20 = i31;
                                i18 = i32;
                                i15 = i2;
                                zzdpVar2 = zzdpVar;
                            } else {
                                i8 = i26;
                                i14 = i16 == true ? 1 : 0;
                                unsafe = unsafe21;
                                zzftVar = this;
                                t3 = t;
                                i9 = i22;
                                i7 = i14;
                                i20 = i31;
                                i18 = i32;
                            }
                        } else if (iZzu <= 49) {
                            unsafe = unsafe21;
                            int iZzp = zzftVar2.zzp(t7, bArr, i22, i2, i16 == true ? 1 : 0, i6, i24, i26, i25, iZzu, j, zzdpVar);
                            i8 = i26;
                            if (iZzp != i22) {
                                zzftVar2 = this;
                                t3 = t;
                                i15 = i2;
                                zzdpVar2 = zzdpVar;
                                iZzg = iZzp;
                                i16 = i16 == true ? 1 : 0;
                                i17 = i8;
                                unsafe3 = unsafe;
                                i19 = i6;
                                i20 = i31;
                                i18 = i32;
                                bArr2 = bArr;
                            } else {
                                zzftVar = this;
                                t3 = t;
                                i9 = iZzp;
                                i7 = i16 == true ? 1 : 0;
                                i20 = i31;
                                i18 = i32;
                            }
                        } else {
                            i14 = i16 == true ? 1 : 0;
                            unsafe = unsafe21;
                            i8 = i26;
                            if (iZzu != 50) {
                                i7 = i14 == true ? 1 : 0;
                                int iZzn = zzn(t, bArr, i22, i2, i7 == true ? 1 : 0, i6, i24, i25, iZzu, j, i8, zzdpVar);
                                t3 = t;
                                i8 = i8;
                                zzftVar = this;
                                if (iZzn != i22) {
                                    zzdpVar2 = zzdpVar;
                                    i16 = i7 == true ? 1 : 0;
                                    zzftVar2 = zzftVar;
                                    iZzg = iZzn;
                                    t3 = t3;
                                    i17 = i8;
                                    unsafe3 = unsafe;
                                    i19 = i6;
                                    i20 = i31;
                                    i18 = i32;
                                    bArr2 = bArr;
                                    i15 = i2;
                                } else {
                                    i9 = iZzn;
                                    i20 = i31;
                                    i18 = i32;
                                }
                            } else if (i24 == 2) {
                                int iZzm3 = zzm(t, bArr, i22, i2, i8, j, zzdpVar);
                                if (iZzm3 != i22) {
                                    zzftVar2 = this;
                                    t3 = t;
                                    bArr2 = bArr;
                                    i15 = i2;
                                    zzdpVar2 = zzdpVar;
                                    iZzg = iZzm3;
                                    i16 = i14 == true ? 1 : 0;
                                    i17 = i8;
                                    unsafe3 = unsafe;
                                    i19 = i6;
                                    i20 = i31;
                                    i18 = i32;
                                } else {
                                    t3 = t;
                                    i9 = iZzm3;
                                    i7 = i14 == true ? 1 : 0;
                                    i20 = i31;
                                    i18 = i32;
                                    zzftVar = this;
                                }
                            } else {
                                zzftVar = this;
                                t3 = t;
                                i9 = i22;
                                i7 = i14;
                                i20 = i31;
                                i18 = i32;
                            }
                        }
                    }
                }
                if (i7 != i3 || i3 == 0) {
                    int i33 = i7;
                    int iZzi = zzdq.zzi(i33 == true ? 1 : 0, bArr, i9, i2, zzc(t3), zzdpVar);
                    bArr2 = bArr;
                    zzdpVar2 = zzdpVar;
                    i16 = i33 == true ? 1 : 0;
                    zzftVar2 = zzftVar;
                    t3 = t3;
                    i17 = i8;
                    i19 = i6;
                    i15 = i2;
                    iZzg = iZzi;
                    unsafe3 = unsafe;
                } else {
                    i4 = i2;
                    iZzg = i9;
                    i16 = i7;
                }
            } else {
                i3 = i3;
                zzftVar = zzftVar2;
                unsafe = unsafe3;
                i4 = i15;
                i5 = 1048575;
                t3 = t3;
            }
        }
        if (i20 != i5) {
            unsafe.putInt(t3, i20, i18);
        }
        for (int i34 = zzftVar.zzj; i34 < zzftVar.zzk; i34++) {
            int i35 = zzftVar.zzi[i34];
            int i36 = zzftVar.zzc[i35];
            Object objZzf = zzgz.zzf(t3, zzftVar.zzv(i35) & i5);
            if (objZzf != null && zzftVar.zzx(i35) != null) {
                throw null;
            }
        }
        if (i3 == 0) {
            if (iZzg != i4) {
                throw zzew.zzd();
            }
        } else if (iZzg > i4 || i16 != i3) {
            throw zzew.zzd();
        }
        return iZzg;
    }

    @Override // com.google.android.gms.internal.auth.zzgb
    public final T zzd() {
        return (T) ((zzeq) this.zzg).zzj(4, null, null);
    }

    @Override // com.google.android.gms.internal.auth.zzgb
    public final void zze(T t) {
        int i;
        int i2 = this.zzj;
        while (true) {
            i = this.zzk;
            if (i2 >= i) {
                break;
            }
            long jZzv = zzv(this.zzi[i2]) & 1048575;
            Object objZzf = zzgz.zzf(t, jZzv);
            if (objZzf != null) {
                ((zzfk) objZzf).zzc();
                zzgz.zzp(t, jZzv, objZzf);
            }
            i2++;
        }
        int length = this.zzi.length;
        while (i < length) {
            this.zzl.zza(t, this.zzi[i]);
            i++;
        }
        this.zzm.zze(t);
    }

    @Override // com.google.android.gms.internal.auth.zzgb
    public final void zzg(T t, byte[] bArr, int i, int i2, zzdp zzdpVar) throws IOException {
        if (this.zzh) {
            zzo(t, bArr, i, i2, zzdpVar);
        } else {
            zzb(t, bArr, i, i2, 0, zzdpVar);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzgb
    public final boolean zzh(T t, T t2) {
        boolean zZzh;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzv = zzv(i);
            long j = iZzv & 1048575;
            switch (zzu(iZzv)) {
                case 0:
                    if (!zzF(t, t2, i) || Double.doubleToLongBits(zzgz.zza(t, j)) != Double.doubleToLongBits(zzgz.zza(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzF(t, t2, i) || Float.floatToIntBits(zzgz.zzb(t, j)) != Float.floatToIntBits(zzgz.zzb(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzF(t, t2, i) || zzgz.zzd(t, j) != zzgz.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzF(t, t2, i) || zzgz.zzd(t, j) != zzgz.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzF(t, t2, i) || zzgz.zzc(t, j) != zzgz.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzF(t, t2, i) || zzgz.zzd(t, j) != zzgz.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzF(t, t2, i) || zzgz.zzc(t, j) != zzgz.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzF(t, t2, i) || zzgz.zzt(t, j) != zzgz.zzt(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzF(t, t2, i) || !zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzF(t, t2, i) || !zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzF(t, t2, i) || !zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzF(t, t2, i) || zzgz.zzc(t, j) != zzgz.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzF(t, t2, i) || zzgz.zzc(t, j) != zzgz.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzF(t, t2, i) || zzgz.zzc(t, j) != zzgz.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzF(t, t2, i) || zzgz.zzd(t, j) != zzgz.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzF(t, t2, i) || zzgz.zzc(t, j) != zzgz.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzF(t, t2, i) || zzgz.zzd(t, j) != zzgz.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzF(t, t2, i) || !zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzh = zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j));
                    break;
                case 50:
                    zZzh = zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case ParserConstants.IDENTIFIER /* 56 */:
                case ParserConstants.LETTER /* 57 */:
                case ParserConstants.DIGIT /* 58 */:
                case ParserConstants.REGISTER /* 59 */:
                case 60:
                case 61:
                case ParserConstants.STRING_LITERAL /* 62 */:
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                case 64:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                case 68:
                    long jZzs = zzs(i) & 1048575;
                    if (zzgz.zzc(t, jZzs) != zzgz.zzc(t2, jZzs) || !zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzh) {
                return false;
            }
        }
        return this.zzm.zza(t).equals(this.zzm.zza(t2));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2 A[LOOP:1: B:45:0x00a1->B:50:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.zzgb
    public final boolean zzi(T t) {
        int i;
        int i2;
        List list;
        zzgb zzgbVarZzy;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < this.zzj) {
            int i7 = this.zzi[i5];
            int i8 = this.zzc[i7];
            int iZzv = this.zzv(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i6 = zzb.getInt(t, i10);
                }
                i2 = i6;
                i = i10;
            } else {
                i = i4;
                i2 = i6;
            }
            zzft<T> zzftVar = this;
            T t2 = t;
            if ((268435456 & iZzv) != 0 && !zzftVar.zzH(t2, i7, i, i2, i11)) {
                return false;
            }
            int iZzu = zzu(iZzv);
            if (iZzu == 9 || iZzu == 17) {
                if (zzftVar.zzH(t2, i7, i, i2, i11) && !zzI(t2, iZzv, zzftVar.zzy(i7))) {
                    return false;
                }
            } else if (iZzu == 27) {
                list = (List) zzgz.zzf(t2, iZzv & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgbVarZzy = zzftVar.zzy(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzgbVarZzy.zzi(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzu == 60 || iZzu == 68) {
                if (zzftVar.zzJ(t2, i8, i7) && !zzI(t2, iZzv, zzftVar.zzy(i7))) {
                    return false;
                }
            } else if (iZzu == 49) {
                list = (List) zzgz.zzf(t2, iZzv & 1048575);
                if (list.isEmpty()) {
                    zzgbVarZzy = zzftVar.zzy(i7);
                    while (i3 < list.size()) {
                        if (!zzgbVarZzy.zzi(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzu == 50 && !((zzfk) zzgz.zzf(t2, iZzv & 1048575)).isEmpty()) {
                throw null;
            }
            i5++;
            this = zzftVar;
            t = t2;
            i4 = i;
            i6 = i2;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.auth.zzgb
    public final void zzf(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzv = zzv(i);
            long j = 1048575 & iZzv;
            int i2 = this.zzc[i];
            switch (zzu(iZzv)) {
                case 0:
                    if (zzG(t2, i)) {
                        zzgz.zzl(t, j, zzgz.zza(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 1:
                    if (zzG(t2, i)) {
                        zzgz.zzm(t, j, zzgz.zzb(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 2:
                    if (zzG(t2, i)) {
                        zzgz.zzo(t, j, zzgz.zzd(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 3:
                    if (zzG(t2, i)) {
                        zzgz.zzo(t, j, zzgz.zzd(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 4:
                    if (zzG(t2, i)) {
                        zzgz.zzn(t, j, zzgz.zzc(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 5:
                    if (zzG(t2, i)) {
                        zzgz.zzo(t, j, zzgz.zzd(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 6:
                    if (zzG(t2, i)) {
                        zzgz.zzn(t, j, zzgz.zzc(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 7:
                    if (zzG(t2, i)) {
                        zzgz.zzk(t, j, zzgz.zzt(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 8:
                    if (zzG(t2, i)) {
                        zzgz.zzp(t, j, zzgz.zzf(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 9:
                    zzB(t, t2, i);
                    break;
                case 10:
                    if (zzG(t2, i)) {
                        zzgz.zzp(t, j, zzgz.zzf(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 11:
                    if (zzG(t2, i)) {
                        zzgz.zzn(t, j, zzgz.zzc(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 12:
                    if (zzG(t2, i)) {
                        zzgz.zzn(t, j, zzgz.zzc(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 13:
                    if (zzG(t2, i)) {
                        zzgz.zzn(t, j, zzgz.zzc(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 14:
                    if (zzG(t2, i)) {
                        zzgz.zzo(t, j, zzgz.zzd(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 15:
                    if (zzG(t2, i)) {
                        zzgz.zzn(t, j, zzgz.zzc(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 16:
                    if (zzG(t2, i)) {
                        zzgz.zzo(t, j, zzgz.zzd(t2, j));
                        zzD(t, i);
                    }
                    break;
                case 17:
                    zzB(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzl.zzb(t, t2, j);
                    break;
                case 50:
                    zzgd.zzi(this.zzp, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case ParserConstants.IDENTIFIER /* 56 */:
                case ParserConstants.LETTER /* 57 */:
                case ParserConstants.DIGIT /* 58 */:
                case ParserConstants.REGISTER /* 59 */:
                    if (zzJ(t2, i2, i)) {
                        zzgz.zzp(t, j, zzgz.zzf(t2, j));
                        zzE(t, i2, i);
                    }
                    break;
                case 60:
                    zzC(t, t2, i);
                    break;
                case 61:
                case ParserConstants.STRING_LITERAL /* 62 */:
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                case 64:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzJ(t2, i2, i)) {
                        zzgz.zzp(t, j, zzgz.zzf(t2, j));
                        zzE(t, i2, i);
                    }
                    break;
                case 68:
                    zzC(t, t2, i);
                    break;
            }
        }
        zzgd.zzf(this.zzm, t, t2);
    }
}
