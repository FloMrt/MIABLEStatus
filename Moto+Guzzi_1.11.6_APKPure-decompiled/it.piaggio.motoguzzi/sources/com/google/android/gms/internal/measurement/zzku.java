package com.google.android.gms.internal.measurement;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import com.here.posclient.PositionEstimate;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.jexl2.parser.ParserConstants;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.0.1 */
/* JADX INFO: loaded from: classes3.dex */
final class zzku<T> implements zzli<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzmh.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzkq zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzky zzn;
    private final zzka zzo;
    private final zzmc<?, ?> zzp;
    private final zziz<?> zzq;
    private final zzkn zzr;

    private static <T> double zza(T t, long j) {
        return ((Double) zzmh.zze(t, j)).doubleValue();
    }

    private static boolean zzg(int i) {
        return (i & PositionEstimate.Value.CELL_NETWORK_TYPE) != 0;
    }

    private static <T> float zzb(T t, long j) {
        return ((Float) zzmh.zze(t, j)).floatValue();
    }

    private static int zza(byte[] bArr, int i, int i2, zzmo zzmoVar, Class<?> cls, zzhw zzhwVar) throws IOException {
        switch (zzkx.zza[zzmoVar.ordinal()]) {
            case 1:
                int iZzd = zzht.zzd(bArr, i, zzhwVar);
                zzhwVar.zzc = Boolean.valueOf(zzhwVar.zzb != 0);
                return iZzd;
            case 2:
                return zzht.zza(bArr, i, zzhwVar);
            case 3:
                zzhwVar.zzc = Double.valueOf(zzht.zza(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzhwVar.zzc = Integer.valueOf(zzht.zzc(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzhwVar.zzc = Long.valueOf(zzht.zzd(bArr, i));
                return i + 8;
            case 8:
                zzhwVar.zzc = Float.valueOf(zzht.zzb(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iZzc = zzht.zzc(bArr, i, zzhwVar);
                zzhwVar.zzc = Integer.valueOf(zzhwVar.zza);
                return iZzc;
            case 12:
            case 13:
                int iZzd2 = zzht.zzd(bArr, i, zzhwVar);
                zzhwVar.zzc = Long.valueOf(zzhwVar.zzb);
                return iZzd2;
            case 14:
                return zzht.zza(zzle.zza().zza((Class) cls), bArr, i, i2, zzhwVar);
            case 15:
                int iZzc2 = zzht.zzc(bArr, i, zzhwVar);
                zzhwVar.zzc = Integer.valueOf(zzil.zza(zzhwVar.zza));
                return iZzc2;
            case 16:
                int iZzd3 = zzht.zzd(bArr, i, zzhwVar);
                zzhwVar.zzc = Long.valueOf(zzil.zza(zzhwVar.zzb));
                return iZzd3;
            case 17:
                return zzht.zzb(bArr, i, zzhwVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:201:0x04d0 A[PHI: r0 r1
      0x04d0: PHI (r0v7 com.google.android.gms.internal.measurement.zzku<T>) = 
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v29 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v35 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzku<T>)
     binds: [B:18:0x0053, B:199:0x04c6, B:165:0x0420, B:197:0x04bc, B:192:0x04a6, B:141:0x0399, B:119:0x02bb, B:116:0x02a6, B:113:0x0291, B:110:0x027c, B:107:0x0267, B:104:0x0252, B:101:0x023c, B:98:0x0226, B:95:0x0210, B:92:0x01fa, B:89:0x01e4, B:86:0x01ce, B:83:0x01b8, B:80:0x01a2, B:75:0x016e, B:72:0x0162, B:69:0x0152, B:66:0x0142, B:63:0x0132, B:60:0x0126, B:57:0x011a, B:54:0x010e, B:48:0x00f0, B:45:0x00dc, B:42:0x00ca, B:39:0x00ba, B:36:0x00aa, B:33:0x009e, B:30:0x0092, B:27:0x0082, B:24:0x0072, B:21:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x04d0: PHI (r1v7 T) = 
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v8 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
     binds: [B:18:0x0053, B:199:0x04c6, B:165:0x0420, B:197:0x04bc, B:192:0x04a6, B:141:0x0399, B:119:0x02bb, B:116:0x02a6, B:113:0x0291, B:110:0x027c, B:107:0x0267, B:104:0x0252, B:101:0x023c, B:98:0x0226, B:95:0x0210, B:92:0x01fa, B:89:0x01e4, B:86:0x01ce, B:83:0x01b8, B:80:0x01a2, B:75:0x016e, B:72:0x0162, B:69:0x0152, B:66:0x0142, B:63:0x0132, B:60:0x0126, B:57:0x011a, B:54:0x010e, B:48:0x00f0, B:45:0x00dc, B:42:0x00ca, B:39:0x00ba, B:36:0x00aa, B:33:0x009e, B:30:0x0092, B:27:0x0082, B:24:0x0072, B:21:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.measurement.zzli
    public final int zza(T t) {
        int i;
        int iZza;
        int iZza2;
        int iZzb;
        int iZzd;
        int iZzf;
        int iZzg;
        zzku<T> zzkuVar = this;
        T t2 = t;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i3 < zzkuVar.zzc.length) {
            int iZzc = zzkuVar.zzc(i3);
            int i7 = (267386880 & iZzc) >>> 20;
            int[] iArr = zzkuVar.zzc;
            int i8 = iArr[i3];
            int i9 = iArr[i3 + 2];
            int i10 = i9 & i2;
            if (i7 <= 17) {
                if (i10 != i6) {
                    i4 = i10 == i2 ? 0 : unsafe.getInt(t2, i10);
                    i6 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            long j = iZzc & i2;
            if (i7 >= zzjf.DOUBLE_LIST_PACKED.zza()) {
                zzjf.SINT64_LIST_PACKED.zza();
            }
            int i11 = i5;
            switch (i7) {
                case 0:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZza = zzir.zza(i8, 0.0d);
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 1:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZza2 = zzir.zza(i8, 0.0f);
                        i5 = i11 + iZza2;
                        zzkuVar = this;
                        t2 = t;
                    }
                    zzkuVar = this;
                    t2 = t;
                    i5 = i11;
                    break;
                case 2:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZzb = zzir.zzb(i8, unsafe.getLong(t2, j));
                        i5 = i11 + iZzb;
                        zzkuVar = this;
                    }
                    zzkuVar = this;
                    i5 = i11;
                    break;
                case 3:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZzb = zzir.zze(i8, unsafe.getLong(t2, j));
                        i5 = i11 + iZzb;
                        zzkuVar = this;
                    }
                    zzkuVar = this;
                    i5 = i11;
                    break;
                case 4:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZzb = zzir.zzc(i8, unsafe.getInt(t2, j));
                        i5 = i11 + iZzb;
                        zzkuVar = this;
                    }
                    zzkuVar = this;
                    i5 = i11;
                    break;
                case 5:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZza2 = zzir.zza(i8, 0L);
                        i5 = i11 + iZza2;
                        zzkuVar = this;
                        t2 = t;
                    }
                    zzkuVar = this;
                    t2 = t;
                    i5 = i11;
                    break;
                case 6:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZza2 = zzir.zzb(i8, 0);
                        i5 = i11 + iZza2;
                        zzkuVar = this;
                        t2 = t;
                    }
                    zzkuVar = this;
                    t2 = t;
                    i5 = i11;
                    break;
                case 7:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZza2 = zzir.zza(i8, true);
                        i5 = i11 + iZza2;
                        zzkuVar = this;
                        t2 = t;
                    }
                    zzkuVar = this;
                    t2 = t;
                    i5 = i11;
                    break;
                case 8:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        Object object = unsafe.getObject(t2, j);
                        if (object instanceof zzhx) {
                            iZzb = zzir.zza(i8, (zzhx) object);
                        } else {
                            iZzb = zzir.zza(i8, (String) object);
                        }
                        i5 = i11 + iZzb;
                        zzkuVar = this;
                    }
                    zzkuVar = this;
                    i5 = i11;
                    break;
                case 9:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZza = zzlk.zza(i8, unsafe.getObject(t2, j), zzkuVar.zze(i3));
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 10:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZzb = zzir.zza(i8, (zzhx) unsafe.getObject(t2, j));
                        i5 = i11 + iZzb;
                        zzkuVar = this;
                    }
                    zzkuVar = this;
                    i5 = i11;
                    break;
                case 11:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZzb = zzir.zzf(i8, unsafe.getInt(t2, j));
                        i5 = i11 + iZzb;
                        zzkuVar = this;
                    }
                    zzkuVar = this;
                    i5 = i11;
                    break;
                case 12:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZzb = zzir.zza(i8, unsafe.getInt(t2, j));
                        i5 = i11 + iZzb;
                        zzkuVar = this;
                    }
                    zzkuVar = this;
                    i5 = i11;
                    break;
                case 13:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZza2 = zzir.zzd(i8, 0);
                        i5 = i11 + iZza2;
                        zzkuVar = this;
                        t2 = t;
                    }
                    zzkuVar = this;
                    t2 = t;
                    i5 = i11;
                    break;
                case 14:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZza2 = zzir.zzc(i8, 0L);
                        i5 = i11 + iZza2;
                        zzkuVar = this;
                        t2 = t;
                    }
                    zzkuVar = this;
                    t2 = t;
                    i5 = i11;
                    break;
                case 15:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZzb = zzir.zze(i8, unsafe.getInt(t2, j));
                        i5 = i11 + iZzb;
                        zzkuVar = this;
                    }
                    zzkuVar = this;
                    i5 = i11;
                    break;
                case 16:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZzb = zzir.zzd(i8, unsafe.getLong(t2, j));
                        i5 = i11 + iZzb;
                        zzkuVar = this;
                    }
                    zzkuVar = this;
                    i5 = i11;
                    break;
                case 17:
                    if (zzkuVar.zza(t2, i3, i6, i4, i)) {
                        iZza = zzir.zza(i8, (zzkq) unsafe.getObject(t2, j), zzkuVar.zze(i3));
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 18:
                    iZza = zzlk.zzd(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 19:
                    iZza = zzlk.zzc(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 20:
                    iZza = zzlk.zzf(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 21:
                    iZza = zzlk.zzj(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 22:
                    iZza = zzlk.zze(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 23:
                    iZza = zzlk.zzd(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 24:
                    iZza = zzlk.zzc(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 25:
                    iZza = zzlk.zza(i8, (List<?>) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 26:
                    iZza = zzlk.zzb(i8, (List) unsafe.getObject(t2, j));
                    i5 = i11 + iZza;
                    break;
                case 27:
                    iZza = zzlk.zzb(i8, (List<?>) unsafe.getObject(t2, j), zzkuVar.zze(i3));
                    i5 = i11 + iZza;
                    break;
                case 28:
                    iZza = zzlk.zza(i8, (List<zzhx>) unsafe.getObject(t2, j));
                    i5 = i11 + iZza;
                    break;
                case 29:
                    iZza = zzlk.zzi(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 30:
                    iZza = zzlk.zzb(i8, (List<Integer>) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 31:
                    iZza = zzlk.zzc(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 32:
                    iZza = zzlk.zzd(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 33:
                    iZza = zzlk.zzg(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 34:
                    iZza = zzlk.zzh(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iZza;
                    break;
                case 35:
                    iZzd = zzlk.zzd((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 36:
                    iZzd = zzlk.zzc((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 37:
                    iZzd = zzlk.zzf((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 38:
                    iZzd = zzlk.zzj((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 39:
                    iZzd = zzlk.zze((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 40:
                    iZzd = zzlk.zzd((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 41:
                    iZzd = zzlk.zzc((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 42:
                    iZzd = zzlk.zza((List<?>) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 43:
                    iZzd = zzlk.zzi((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 44:
                    iZzd = zzlk.zzb((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 45:
                    iZzd = zzlk.zzc((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 46:
                    iZzd = zzlk.zzd((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 47:
                    iZzd = zzlk.zzg((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 48:
                    iZzd = zzlk.zzh((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzir.zzf(i8);
                        iZzg = zzir.zzg(iZzd);
                        i5 = i11 + iZzf + iZzg + iZzd;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 49:
                    iZza = zzlk.zza(i8, (List<zzkq>) unsafe.getObject(t2, j), zzkuVar.zze(i3));
                    i5 = i11 + iZza;
                    break;
                case 50:
                    iZza = zzkuVar.zzr.zza(i8, unsafe.getObject(t2, j), zzkuVar.zzf(i3));
                    i5 = i11 + iZza;
                    break;
                case 51:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zza(i8, 0.0d);
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 52:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zza(i8, 0.0f);
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 53:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zzb(i8, zzd(t2, j));
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 54:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zze(i8, zzd(t2, j));
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 55:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zzc(i8, zzc(t2, j));
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case ParserConstants.IDENTIFIER /* 56 */:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zza(i8, 0L);
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case ParserConstants.LETTER /* 57 */:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zzb(i8, 0);
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case ParserConstants.DIGIT /* 58 */:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zza(i8, true);
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case ParserConstants.REGISTER /* 59 */:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        Object object2 = unsafe.getObject(t2, j);
                        if (object2 instanceof zzhx) {
                            iZza = zzir.zza(i8, (zzhx) object2);
                        } else {
                            iZza = zzir.zza(i8, (String) object2);
                        }
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 60:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzlk.zza(i8, unsafe.getObject(t2, j), zzkuVar.zze(i3));
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 61:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zza(i8, (zzhx) unsafe.getObject(t2, j));
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case ParserConstants.STRING_LITERAL /* 62 */:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zzf(i8, zzc(t2, j));
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zza(i8, zzc(t2, j));
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 64:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zzd(i8, 0);
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zzc(i8, 0L);
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zze(i8, zzc(t2, j));
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zzd(i8, zzd(t2, j));
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                case 68:
                    if (zzkuVar.zzc(t2, i8, i3)) {
                        iZza = zzir.zza(i8, (zzkq) unsafe.getObject(t2, j), zzkuVar.zze(i3));
                        i5 = i11 + iZza;
                    } else {
                        i5 = i11;
                    }
                    break;
                default:
                    i5 = i11;
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        zzmc<?, ?> zzmcVar = zzkuVar.zzp;
        int iZza3 = i5 + zzmcVar.zza(zzmcVar.zzd(t2));
        if (!zzkuVar.zzh) {
            return iZza3;
        }
        zzja<T> zzjaVarZza = zzkuVar.zzq.zza(t2);
        int iZza4 = 0;
        for (int i12 = 0; i12 < zzjaVarZza.zza.zzb(); i12++) {
            Map.Entry entryZzb = zzjaVarZza.zza.zzb(i12);
            iZza4 += zzja.zza((zzjc<?>) entryZzb.getKey(), entryZzb.getValue());
        }
        for (Map.Entry entry : zzjaVarZza.zza.zzc()) {
            iZza4 += zzja.zza((zzjc<?>) entry.getKey(), entry.getValue());
        }
        return iZza3 + iZza4;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final int zzb(T t) {
        int i;
        int iZza;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzc = zzc(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzc;
            int iHashCode = 37;
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZza = zzjn.zza(Double.doubleToLongBits(zzmh.zza(t, j)));
                    i2 = i + iZza;
                    break;
                case 1:
                    i = i2 * 53;
                    iZza = Float.floatToIntBits(zzmh.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 2:
                    i = i2 * 53;
                    iZza = zzjn.zza(zzmh.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 3:
                    i = i2 * 53;
                    iZza = zzjn.zza(zzmh.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 4:
                    i = i2 * 53;
                    iZza = zzmh.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 5:
                    i = i2 * 53;
                    iZza = zzjn.zza(zzmh.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 6:
                    i = i2 * 53;
                    iZza = zzmh.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 7:
                    i = i2 * 53;
                    iZza = zzjn.zza(zzmh.zzh(t, j));
                    i2 = i + iZza;
                    break;
                case 8:
                    i = i2 * 53;
                    iZza = ((String) zzmh.zze(t, j)).hashCode();
                    i2 = i + iZza;
                    break;
                case 9:
                    Object objZze = zzmh.zze(t, j);
                    if (objZze != null) {
                        iHashCode = objZze.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZza = zzmh.zze(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 11:
                    i = i2 * 53;
                    iZza = zzmh.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 12:
                    i = i2 * 53;
                    iZza = zzmh.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 13:
                    i = i2 * 53;
                    iZza = zzmh.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 14:
                    i = i2 * 53;
                    iZza = zzjn.zza(zzmh.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 15:
                    i = i2 * 53;
                    iZza = zzmh.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 16:
                    i = i2 * 53;
                    iZza = zzjn.zza(zzmh.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 17:
                    Object objZze2 = zzmh.zze(t, j);
                    if (objZze2 != null) {
                        iHashCode = objZze2.hashCode();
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
                    iZza = zzmh.zze(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 50:
                    i = i2 * 53;
                    iZza = zzmh.zze(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 51:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjn.zza(Double.doubleToLongBits(zza(t, j)));
                        i2 = i + iZza;
                    }
                    break;
                case 52:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = Float.floatToIntBits(zzb(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 53:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjn.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 54:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjn.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 55:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case ParserConstants.IDENTIFIER /* 56 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjn.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case ParserConstants.LETTER /* 57 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case ParserConstants.DIGIT /* 58 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjn.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case ParserConstants.REGISTER /* 59 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = ((String) zzmh.zze(t, j)).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 60:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzmh.zze(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 61:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzmh.zze(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case ParserConstants.STRING_LITERAL /* 62 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 64:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjn.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzjn.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 68:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzmh.zze(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzp.zzd(t).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzq.zza(t).hashCode() : iHashCode2;
    }

    private static <T> int zzc(T t, long j) {
        return ((Integer) zzmh.zze(t, j)).intValue();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 34801. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int zza(T r29, byte[] r30, int r31, int r32, int r33, com.google.android.gms.internal.measurement.zzhw r34) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzku.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzhw):int");
    }

    private final int zza(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zza(i, 0);
    }

    private final int zzb(int i) {
        return this.zzc[i + 2];
    }

    private final int zza(int i, int i2) {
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

    private final int zzc(int i) {
        return this.zzc[i + 1];
    }

    private static <T> long zzd(T t, long j) {
        return ((Long) zzmh.zze(t, j)).longValue();
    }

    private final zzjp zzd(int i) {
        return (zzjp) this.zzd[((i / 3) << 1) + 1];
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0262  */
    /* JADX WARN: Code duplicated, block: B:127:0x0279  */
    /* JADX WARN: Code duplicated, block: B:128:0x027c  */
    /* JADX WARN: Code duplicated, block: B:165:0x032c  */
    /* JADX WARN: Code duplicated, block: B:180:0x037a  */
    /* JADX WARN: Code duplicated, block: B:183:0x0388  */
    static <T> zzku<T> zza(Class<T> cls, zzko zzkoVar, zzky zzkyVar, zzka zzkaVar, zzmc<?, ?> zzmcVar, zziz<?> zzizVar, zzkn zzknVar) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int[] iArr2;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        Field fieldZza;
        char cCharAt9;
        int i21;
        int i22;
        int i23;
        Object obj;
        Field fieldZza2;
        int i24;
        Object obj2;
        Field fieldZza3;
        int i25;
        char cCharAt10;
        int i26;
        char cCharAt11;
        int i27;
        char cCharAt12;
        int i28;
        char cCharAt13;
        if (zzkoVar instanceof zzlg) {
            zzlg zzlgVar = (zzlg) zzkoVar;
            String strZzd = zzlgVar.zzd();
            int length = strZzd.length();
            char c = 55296;
            boolean z = true;
            if (strZzd.charAt(0) >= 55296) {
                int i29 = 1;
                while (true) {
                    i = i29 + 1;
                    if (strZzd.charAt(i29) < 55296) {
                        break;
                    }
                    i29 = i;
                }
            } else {
                i = 1;
            }
            int i30 = i + 1;
            int iCharAt2 = strZzd.charAt(i);
            if (iCharAt2 >= 55296) {
                int i31 = iCharAt2 & 8191;
                int i32 = 13;
                while (true) {
                    i28 = i30 + 1;
                    cCharAt13 = strZzd.charAt(i30);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i31 |= (cCharAt13 & 8191) << i32;
                    i32 += 13;
                    i30 = i28;
                }
                iCharAt2 = i31 | (cCharAt13 << i32);
                i30 = i28;
            }
            if (iCharAt2 == 0) {
                i4 = 0;
                iCharAt = 0;
                i3 = 0;
                i7 = 0;
                i2 = 0;
                i6 = 0;
                iArr = zza;
                i5 = 0;
            } else {
                int i33 = i30 + 1;
                int iCharAt3 = strZzd.charAt(i30);
                if (iCharAt3 >= 55296) {
                    int i34 = iCharAt3 & 8191;
                    int i35 = 13;
                    while (true) {
                        i15 = i33 + 1;
                        cCharAt8 = strZzd.charAt(i33);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i34 |= (cCharAt8 & 8191) << i35;
                        i35 += 13;
                        i33 = i15;
                    }
                    iCharAt3 = i34 | (cCharAt8 << i35);
                    i33 = i15;
                }
                int i36 = i33 + 1;
                int iCharAt4 = strZzd.charAt(i33);
                if (iCharAt4 >= 55296) {
                    int i37 = iCharAt4 & 8191;
                    int i38 = 13;
                    while (true) {
                        i14 = i36 + 1;
                        cCharAt7 = strZzd.charAt(i36);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i37 |= (cCharAt7 & 8191) << i38;
                        i38 += 13;
                        i36 = i14;
                    }
                    iCharAt4 = i37 | (cCharAt7 << i38);
                    i36 = i14;
                }
                int i39 = i36 + 1;
                int iCharAt5 = strZzd.charAt(i36);
                if (iCharAt5 >= 55296) {
                    int i40 = iCharAt5 & 8191;
                    int i41 = 13;
                    while (true) {
                        i13 = i39 + 1;
                        cCharAt6 = strZzd.charAt(i39);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i40 |= (cCharAt6 & 8191) << i41;
                        i41 += 13;
                        i39 = i13;
                    }
                    iCharAt5 = i40 | (cCharAt6 << i41);
                    i39 = i13;
                }
                int i42 = i39 + 1;
                int iCharAt6 = strZzd.charAt(i39);
                if (iCharAt6 >= 55296) {
                    int i43 = iCharAt6 & 8191;
                    int i44 = 13;
                    while (true) {
                        i12 = i42 + 1;
                        cCharAt5 = strZzd.charAt(i42);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i43 |= (cCharAt5 & 8191) << i44;
                        i44 += 13;
                        i42 = i12;
                    }
                    iCharAt6 = i43 | (cCharAt5 << i44);
                    i42 = i12;
                }
                int i45 = i42 + 1;
                iCharAt = strZzd.charAt(i42);
                if (iCharAt >= 55296) {
                    int i46 = iCharAt & 8191;
                    int i47 = 13;
                    while (true) {
                        i11 = i45 + 1;
                        cCharAt4 = strZzd.charAt(i45);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i46 |= (cCharAt4 & 8191) << i47;
                        i47 += 13;
                        i45 = i11;
                    }
                    iCharAt = i46 | (cCharAt4 << i47);
                    i45 = i11;
                }
                int i48 = i45 + 1;
                int iCharAt7 = strZzd.charAt(i45);
                if (iCharAt7 >= 55296) {
                    int i49 = iCharAt7 & 8191;
                    int i50 = 13;
                    while (true) {
                        i10 = i48 + 1;
                        cCharAt3 = strZzd.charAt(i48);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i49 |= (cCharAt3 & 8191) << i50;
                        i50 += 13;
                        i48 = i10;
                    }
                    iCharAt7 = i49 | (cCharAt3 << i50);
                    i48 = i10;
                }
                int i51 = i48 + 1;
                int iCharAt8 = strZzd.charAt(i48);
                if (iCharAt8 >= 55296) {
                    int i52 = iCharAt8 & 8191;
                    int i53 = 13;
                    while (true) {
                        i9 = i51 + 1;
                        cCharAt2 = strZzd.charAt(i51);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i52 |= (cCharAt2 & 8191) << i53;
                        i53 += 13;
                        i51 = i9;
                    }
                    iCharAt8 = i52 | (cCharAt2 << i53);
                    i51 = i9;
                }
                int i54 = i51 + 1;
                int iCharAt9 = strZzd.charAt(i51);
                if (iCharAt9 >= 55296) {
                    int i55 = iCharAt9 & 8191;
                    int i56 = 13;
                    while (true) {
                        i8 = i54 + 1;
                        cCharAt = strZzd.charAt(i54);
                        if (cCharAt < 55296) {
                            break;
                        }
                        i55 |= (cCharAt & 8191) << i56;
                        i56 += 13;
                        i54 = i8;
                    }
                    iCharAt9 = i55 | (cCharAt << i56);
                    i54 = i8;
                }
                int[] iArr3 = new int[iCharAt9 + iCharAt7 + iCharAt8];
                i2 = (iCharAt3 << 1) + iCharAt4;
                int i57 = iCharAt7;
                i3 = iCharAt5;
                i4 = i57;
                i5 = iCharAt3;
                iArr = iArr3;
                i6 = iCharAt9;
                i30 = i54;
                i7 = iCharAt6;
            }
            Unsafe unsafe = zzb;
            Object[] objArrZze = zzlgVar.zze();
            Class<?> cls2 = zzlgVar.zza().getClass();
            int[] iArr4 = new int[iCharAt * 3];
            Object[] objArr = new Object[iCharAt << 1];
            int i58 = i6 + i4;
            int i59 = i6;
            int i60 = i58;
            int i61 = 0;
            int i62 = 0;
            while (i30 < length) {
                int i63 = i30 + 1;
                int iCharAt10 = strZzd.charAt(i30);
                if (iCharAt10 >= c) {
                    int i64 = iCharAt10 & 8191;
                    int i65 = i63;
                    int i66 = 13;
                    while (true) {
                        i27 = i65 + 1;
                        cCharAt12 = strZzd.charAt(i65);
                        if (cCharAt12 < c) {
                            break;
                        }
                        i64 |= (cCharAt12 & 8191) << i66;
                        i66 += 13;
                        i65 = i27;
                    }
                    iCharAt10 = i64 | (cCharAt12 << i66);
                    i16 = i27;
                } else {
                    i16 = i63;
                }
                int i67 = i16 + 1;
                int iCharAt11 = strZzd.charAt(i16);
                if (iCharAt11 >= c) {
                    int i68 = iCharAt11 & 8191;
                    int i69 = i67;
                    int i70 = 13;
                    while (true) {
                        i26 = i69 + 1;
                        cCharAt11 = strZzd.charAt(i69);
                        if (cCharAt11 < c) {
                            break;
                        }
                        i68 |= (cCharAt11 & 8191) << i70;
                        i70 += 13;
                        i69 = i26;
                    }
                    iCharAt11 = i68 | (cCharAt11 << i70);
                    i17 = i26;
                } else {
                    i17 = i67;
                }
                int i71 = iCharAt11 & 255;
                zzlg zzlgVar2 = zzlgVar;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i62] = i61;
                    i62++;
                }
                int i72 = length;
                if (i71 >= 51) {
                    int i73 = i17 + 1;
                    int iCharAt12 = strZzd.charAt(i17);
                    char c2 = 55296;
                    if (iCharAt12 >= 55296) {
                        int i74 = iCharAt12 & 8191;
                        int i75 = 13;
                        while (true) {
                            i25 = i73 + 1;
                            cCharAt10 = strZzd.charAt(i73);
                            if (cCharAt10 < c2) {
                                break;
                            }
                            i74 |= (cCharAt10 & 8191) << i75;
                            i75 += 13;
                            i73 = i25;
                            c2 = 55296;
                        }
                        iCharAt12 = i74 | (cCharAt10 << i75);
                        i73 = i25;
                    }
                    int i76 = i71 - 51;
                    int i77 = i73;
                    if (i76 == 9 || i76 == 17) {
                        i22 = i2 + 1;
                        objArr[((i61 / 3) << 1) + 1] = objArrZze[i2];
                    } else {
                        if (i76 == 12 && (zzlgVar2.zzb().equals(zzlf.PROTO2) || (iCharAt11 & 2048) != 0)) {
                            i22 = i2 + 1;
                            objArr[((i61 / 3) << 1) + 1] = objArrZze[i2];
                        }
                        i23 = iCharAt12 << 1;
                        obj = objArrZze[i23];
                        if (obj instanceof Field) {
                            fieldZza2 = (Field) obj;
                        } else {
                            fieldZza2 = zza(cls2, (String) obj);
                            objArrZze[i23] = fieldZza2;
                        }
                        iArr2 = iArr4;
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza2);
                        i24 = i23 + 1;
                        obj2 = objArrZze[i24];
                        if (obj2 instanceof Field) {
                            fieldZza3 = (Field) obj2;
                        } else {
                            fieldZza3 = zza(cls2, (String) obj2);
                            objArrZze[i24] = fieldZza3;
                        }
                        iObjectFieldOffset = iObjectFieldOffset3;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                        strZzd = strZzd;
                        i19 = i77;
                        i20 = 0;
                    }
                    i2 = i22;
                    i23 = iCharAt12 << 1;
                    obj = objArrZze[i23];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZze[i23] = fieldZza2;
                    }
                    iArr2 = iArr4;
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZza2);
                    i24 = i23 + 1;
                    obj2 = objArrZze[i24];
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZze[i24] = fieldZza3;
                    }
                    iObjectFieldOffset = iObjectFieldOffset4;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                    strZzd = strZzd;
                    i19 = i77;
                    i20 = 0;
                } else {
                    iArr2 = iArr4;
                    int i78 = i2 + 1;
                    Field fieldZza4 = zza(cls2, (String) objArrZze[i2]);
                    if (i71 == 9 || i71 == 17) {
                        i18 = i78;
                        objArr[((i61 / 3) << 1) + 1] = fieldZza4.getType();
                    } else {
                        if (i71 == 27 || i71 == 49) {
                            i21 = i2 + 2;
                            objArr[((i61 / 3) << 1) + 1] = objArrZze[i78];
                        } else if (i71 == 12 || i71 == 30 || i71 == 44) {
                            i18 = i78;
                            if (zzlgVar2.zzb() == zzlf.PROTO2 || (iCharAt11 & 2048) != 0) {
                                i21 = i2 + 2;
                                objArr[((i61 / 3) << 1) + 1] = objArrZze[i18];
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                            if ((iCharAt11 & 4096) != 0 || i71 > 17) {
                                iObjectFieldOffset2 = 1048575;
                                i19 = i17;
                                i20 = 0;
                            } else {
                                int i79 = i17 + 1;
                                int iCharAt13 = strZzd.charAt(i17);
                                if (iCharAt13 >= 55296) {
                                    int i80 = iCharAt13 & 8191;
                                    int i81 = 13;
                                    while (true) {
                                        i19 = i79 + 1;
                                        cCharAt9 = strZzd.charAt(i79);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i80 |= (cCharAt9 & 8191) << i81;
                                        i81 += 13;
                                        i79 = i19;
                                    }
                                    iCharAt13 = i80 | (cCharAt9 << i81);
                                } else {
                                    i19 = i79;
                                }
                                int i82 = (i5 << 1) + (iCharAt13 / 32);
                                Object obj3 = objArrZze[i82];
                                if (obj3 instanceof Field) {
                                    fieldZza = (Field) obj3;
                                } else {
                                    fieldZza = zza(cls2, (String) obj3);
                                    objArrZze[i82] = fieldZza;
                                }
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                                i20 = iCharAt13 % 32;
                            }
                            if (i71 >= 18 && i71 <= 49) {
                                iArr[i60] = iObjectFieldOffset;
                                i60++;
                            }
                        } else if (i71 == 50) {
                            int i83 = i59 + 1;
                            iArr[i59] = i61;
                            int i84 = (i61 / 3) << 1;
                            i18 = i2 + 2;
                            objArr[i84] = objArrZze[i78];
                            if ((iCharAt11 & 2048) != 0) {
                                i2 += 3;
                                objArr[i84 + 1] = objArrZze[i18];
                                i59 = i83;
                            } else {
                                i59 = i83;
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                            if ((iCharAt11 & 4096) != 0) {
                                iObjectFieldOffset2 = 1048575;
                                i19 = i17;
                                i20 = 0;
                            } else {
                                iObjectFieldOffset2 = 1048575;
                                i19 = i17;
                                i20 = 0;
                            }
                            if (i71 >= 18) {
                                iArr[i60] = iObjectFieldOffset;
                                i60++;
                            }
                        } else {
                            i18 = i78;
                        }
                        i2 = i21;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i19 = i17;
                            i20 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i19 = i17;
                            i20 = 0;
                        }
                        if (i71 >= 18) {
                            iArr[i60] = iObjectFieldOffset;
                            i60++;
                        }
                    }
                    i2 = i18;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i19 = i17;
                        i20 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i19 = i17;
                        i20 = 0;
                    }
                    if (i71 >= 18) {
                        iArr[i60] = iObjectFieldOffset;
                        i60++;
                    }
                }
                int i85 = i61 + 1;
                iArr2[i61] = iCharAt10;
                int i86 = i61 + 2;
                int i87 = iObjectFieldOffset2;
                iArr2[i85] = ((iCharAt11 & 256) != 0 ? PositionEstimate.Value.GNSS_QUALITY : 0) | ((iCharAt11 & 512) != 0 ? PositionEstimate.Value.CELL_NETWORK_TYPE : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i71 << 20) | iObjectFieldOffset;
                i61 += 3;
                iArr2[i86] = (i20 << 20) | i87;
                z = z;
                zzlgVar = zzlgVar2;
                i30 = i19;
                strZzd = strZzd;
                length = i72;
                iArr4 = iArr2;
                c = 55296;
            }
            zzlg zzlgVar3 = zzlgVar;
            return new zzku<>(iArr4, objArr, i3, i7, zzlgVar3.zza(), zzlgVar3.zzb(), false, iArr, i6, i58, zzkyVar, zzkaVar, zzmcVar, zzizVar, zzknVar);
        }
        throw new NoSuchMethodError();
    }

    private final zzli zze(int i) {
        int i2 = (i / 3) << 1;
        zzli zzliVar = (zzli) this.zzd[i2];
        if (zzliVar != null) {
            return zzliVar;
        }
        zzli<T> zzliVarZza = zzle.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zzliVarZza;
        return zzliVarZza;
    }

    private static zzmf zze(Object obj) {
        zzjk zzjkVar = (zzjk) obj;
        zzmf zzmfVar = zzjkVar.zzb;
        if (zzmfVar != zzmf.zzc()) {
            return zzmfVar;
        }
        zzmf zzmfVarZzd = zzmf.zzd();
        zzjkVar.zzb = zzmfVarZzd;
        return zzmfVarZzd;
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzmc<UT, UB> zzmcVar, Object obj2) {
        zzjp zzjpVarZzd;
        int i2 = this.zzc[i];
        Object objZze = zzmh.zze(obj, zzc(i) & 1048575);
        return (objZze == null || (zzjpVarZzd = zzd(i)) == null) ? ub : (UB) zza(i, i2, this.zzr.zze(objZze), zzjpVarZzd, ub, zzmcVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzjp zzjpVar, UB ub, zzmc<UT, UB> zzmcVar, Object obj) {
        zzkl<?, ?> zzklVarZza = this.zzr.zza(zzf(i));
        Iterator<Map.Entry<K, V>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<K, V> next = it2.next();
            if (!zzjpVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzmcVar.zzc(obj);
                }
                zzig zzigVarZzc = zzhx.zzc(zzki.zza(zzklVarZza, next.getKey(), next.getValue()));
                try {
                    zzki.zza(zzigVarZzc.zzb(), zzklVarZza, next.getKey(), next.getValue());
                    zzmcVar.zza(ub, i2, zzigVarZzc.zza());
                    it2.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private final Object zzf(int i) {
        return this.zzd[(i / 3) << 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i) {
        zzli zzliVarZze = zze(i);
        long jZzc = zzc(i) & 1048575;
        if (!zzc((Object) t, i)) {
            return zzliVarZze.zza();
        }
        Object object = zzb.getObject(t, jZzc);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzliVarZze.zza();
        if (object != null) {
            zzliVarZze.zza(objZza, object);
        }
        return objZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i, int i2) {
        zzli zzliVarZze = zze(i2);
        if (!zzc(t, i, i2)) {
            return zzliVarZze.zza();
        }
        Object object = zzb.getObject(t, zzc(i2) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzliVarZze.zza();
        if (object != null) {
            zzliVarZze.zza(objZza, object);
        }
        return objZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private zzku(int[] iArr, Object[] objArr, int i, int i2, zzkq zzkqVar, zzlf zzlfVar, boolean z, int[] iArr2, int i3, int i4, zzky zzkyVar, zzka zzkaVar, zzmc<?, ?> zzmcVar, zziz<?> zzizVar, zzkn zzknVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzkqVar instanceof zzjk;
        this.zzh = zzizVar != null && zzizVar.zza(zzkqVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i3;
        this.zzm = i4;
        this.zzn = zzkyVar;
        this.zzo = zzkaVar;
        this.zzp = zzmcVar;
        this.zzq = zzizVar;
        this.zzg = zzkqVar;
        this.zzr = zzknVar;
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + String.valueOf(obj));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzc(T t) {
        if (zzg(t)) {
            if (t instanceof zzjk) {
                zzjk zzjkVar = (zzjk) t;
                zzjkVar.zzc(Integer.MAX_VALUE);
                zzjkVar.zza = 0;
                zzjkVar.zzci();
            }
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int iZzc = zzc(i);
                long j = 1048575 & iZzc;
                int i2 = (iZzc & 267386880) >>> 20;
                if (i2 != 9) {
                    if (i2 != 60 && i2 != 68) {
                        switch (i2) {
                            case 17:
                                if (zzc((Object) t, i)) {
                                    zze(i).zzc(zzb.getObject(t, j));
                                }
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
                                this.zzo.zzb(t, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(t, j);
                                if (object != null) {
                                    unsafe.putObject(t, j, this.zzr.zzc(object));
                                }
                                break;
                        }
                    } else if (zzc(t, this.zzc[i], i)) {
                        zze(i).zzc(zzb.getObject(t, j));
                    }
                } else if (zzc((Object) t, i)) {
                    zze(i).zzc(zzb.getObject(t, j));
                }
            }
            this.zzp.zzf(t);
            if (this.zzh) {
                this.zzq.zzc(t);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zza(T t, T t2) {
        zzf(t);
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzc = zzc(i);
            long j = 1048575 & iZzc;
            int i2 = this.zzc[i];
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza(t, j, zzmh.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 1:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza((Object) t, j, zzmh.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 2:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza((Object) t, j, zzmh.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 3:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza((Object) t, j, zzmh.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 4:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza((Object) t, j, zzmh.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 5:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza((Object) t, j, zzmh.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 6:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza((Object) t, j, zzmh.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 7:
                    if (zzc((Object) t2, i)) {
                        zzmh.zzc(t, j, zzmh.zzh(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 8:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza(t, j, zzmh.zze(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza(t, j, zzmh.zze(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 11:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza((Object) t, j, zzmh.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 12:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza((Object) t, j, zzmh.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 13:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza((Object) t, j, zzmh.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 14:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza((Object) t, j, zzmh.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 15:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza((Object) t, j, zzmh.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 16:
                    if (zzc((Object) t2, i)) {
                        zzmh.zza((Object) t, j, zzmh.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 17:
                    zza(t, t2, i);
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
                    this.zzo.zza(t, t2, j);
                    break;
                case 50:
                    zzlk.zza(this.zzr, t, t2, j);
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
                    if (zzc(t2, i2, i)) {
                        zzmh.zza(t, j, zzmh.zze(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 60:
                    zzb(t, t2, i);
                    break;
                case 61:
                case ParserConstants.STRING_LITERAL /* 62 */:
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                case 64:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzc(t2, i2, i)) {
                        zzmh.zza(t, j, zzmh.zze(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzlk.zza(this.zzp, t, t2);
        if (this.zzh) {
            zzlk.zza(this.zzq, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:187:0x05d3 A[Catch: all -> 0x05fa, TryCatch #13 {all -> 0x05fa, blocks: (B:185:0x05ce, B:187:0x05d3, B:188:0x05d8), top: B:235:0x05ce }] */
    /* JADX WARN: Code duplicated, block: B:193:0x05e5 A[LOOP:1: B:191:0x05e1->B:193:0x05e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:195:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:197:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:208:0x060b A[LOOP:2: B:206:0x0607->B:208:0x060b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x0619  */
    /* JADX WARN: Code duplicated, block: B:245:0x05de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zza(T t, zzlj zzljVar, zzix zzixVar) throws Throwable {
        zzku<T> zzkuVar;
        T t2;
        Throwable th;
        int i;
        Object objZza;
        T t3;
        zzlj zzljVar2;
        zzix zzixVar2;
        zzja zzjaVar;
        T t4;
        Object objZza2;
        int i2;
        Object objZza3;
        zzixVar.getClass();
        zzf(t);
        zzmc zzmcVar = this.zzp;
        zziz<?> zzizVar = this.zzq;
        Object objZzc = null;
        zzja zzjaVarZzb = null;
        while (true) {
            try {
                int iZzc = zzljVar.zzc();
                int iZza = this.zza(iZzc);
                if (iZza < 0) {
                    if (iZzc == Integer.MAX_VALUE) {
                        int i3 = this.zzl;
                        Object objZza4 = objZzc;
                        while (i3 < this.zzm) {
                            T t5 = t;
                            objZza4 = this.zza(t5, this.zzk[i3], objZza4, (zzmc<UT, Object>) zzmcVar, t);
                            i3++;
                            t = t5;
                        }
                        T t6 = t;
                        if (objZza4 != null) {
                            zzmcVar.zzb(t6, objZza4);
                            return;
                        }
                        return;
                    }
                    T t7 = t;
                    try {
                        Object objZza5 = !this.zzh ? null : zzizVar.zza(zzixVar, this.zzg, iZzc);
                        if (objZza5 != null) {
                            if (zzjaVarZzb == null) {
                                try {
                                    zzjaVarZzb = zzizVar.zzb(t7);
                                } catch (Throwable th2) {
                                    th = th2;
                                    t2 = t7;
                                    zzkuVar = this;
                                    objZza = objZzc;
                                    while (i < zzkuVar.zzm) {
                                        objZza = zzkuVar.zza(t2, zzkuVar.zzk[i], objZza, (zzmc<UT, Object>) zzmcVar, t2);
                                    }
                                    if (objZza != null) {
                                        zzmcVar.zzb(t2, objZza);
                                        throw th;
                                    }
                                    throw th;
                                }
                            }
                            zzja zzjaVar2 = zzjaVarZzb;
                            zzmc zzmcVar2 = zzmcVar;
                            zzlj zzljVar3 = zzljVar;
                            zzix zzixVar3 = zzixVar;
                            try {
                                objZzc = zzizVar.zza(t7, zzljVar3, objZza5, zzixVar3, zzjaVar2, objZzc, zzmcVar2);
                                zzjaVar = zzjaVar2;
                                zzmcVar = zzmcVar2;
                                zzljVar2 = zzljVar3;
                                zzixVar2 = zzixVar3;
                                t2 = t7;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                            } catch (Throwable th3) {
                                th = th3;
                                t2 = t7;
                                zzmcVar = zzmcVar2;
                                th = th;
                                zzkuVar = this;
                                objZza = objZzc;
                                while (i < zzkuVar.zzm) {
                                    objZza = zzkuVar.zza(t2, zzkuVar.zzk[i], objZza, (zzmc<UT, Object>) zzmcVar, t2);
                                }
                                if (objZza != null) {
                                    zzmcVar.zzb(t2, objZza);
                                    throw th;
                                }
                                throw th;
                            }
                        } else {
                            zzljVar2 = zzljVar;
                            zzixVar2 = zzixVar;
                            t2 = t7;
                            try {
                                zzmcVar.zza(zzljVar2);
                                if (objZzc == null) {
                                    try {
                                        objZzc = zzmcVar.zzc(t2);
                                    } catch (Throwable th4) {
                                        th = th4;
                                        th = th;
                                        zzkuVar = this;
                                        objZza = objZzc;
                                        while (i < zzkuVar.zzm) {
                                            objZza = zzkuVar.zza(t2, zzkuVar.zzk[i], objZza, (zzmc<UT, Object>) zzmcVar, t2);
                                        }
                                        if (objZza != null) {
                                            zzmcVar.zzb(t2, objZza);
                                            throw th;
                                        }
                                        throw th;
                                    }
                                }
                                zzjaVar = zzjaVarZzb;
                                if (!zzmcVar.zza(objZzc, zzljVar2)) {
                                    Object objZza6 = objZzc;
                                    for (int i4 = this.zzl; i4 < this.zzm; i4++) {
                                        objZza6 = this.zza(t2, this.zzk[i4], objZza6, (zzmc<UT, Object>) zzmcVar, t2);
                                    }
                                    if (objZza6 != null) {
                                        zzmcVar.zzb(t2, objZza6);
                                        return;
                                    }
                                    return;
                                }
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        t3 = t7;
                        th = th;
                        zzkuVar = this;
                        t2 = t3;
                        objZza = objZzc;
                        while (i < zzkuVar.zzm) {
                            objZza = zzkuVar.zza(t2, zzkuVar.zzk[i], objZza, (zzmc<UT, Object>) zzmcVar, t2);
                        }
                        if (objZza != null) {
                            zzmcVar.zzb(t2, objZza);
                            throw th;
                        }
                        throw th;
                    }
                } else {
                    zzix zzixVar4 = zzixVar;
                    t3 = t;
                    zzljVar2 = zzljVar;
                    zzixVar2 = zzixVar4;
                    try {
                        int iZzc2 = this.zzc(iZza);
                        switch ((267386880 & iZzc2) >>> 20) {
                            case 0:
                                t2 = t3;
                                zzmh.zza(t2, iZzc2 & 1048575, zzljVar2.zza());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 1:
                                t2 = t3;
                                zzmh.zza((Object) t2, iZzc2 & 1048575, zzljVar2.zzb());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 2:
                                t2 = t3;
                                zzmh.zza((Object) t2, iZzc2 & 1048575, zzljVar2.zzl());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 3:
                                t2 = t3;
                                zzmh.zza((Object) t2, iZzc2 & 1048575, zzljVar2.zzo());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 4:
                                t2 = t3;
                                zzmh.zza((Object) t2, iZzc2 & 1048575, zzljVar2.zzg());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 5:
                                t2 = t3;
                                zzmh.zza((Object) t2, iZzc2 & 1048575, zzljVar2.zzk());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 6:
                                t2 = t3;
                                zzmh.zza((Object) t2, iZzc2 & 1048575, zzljVar2.zzf());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 7:
                                t2 = t3;
                                zzmh.zzc(t2, iZzc2 & 1048575, zzljVar2.zzs());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 8:
                                t2 = t3;
                                this.zza((Object) t2, iZzc2, zzljVar2);
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 9:
                                t2 = t3;
                                zzkq zzkqVar = (zzkq) this.zza((Object) t2, iZza);
                                zzljVar2.zzb(zzkqVar, (zzli<zzkq>) this.zze(iZza), zzixVar2);
                                this.zza(t2, iZza, zzkqVar);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 10:
                                t2 = t3;
                                zzmh.zza(t2, iZzc2 & 1048575, zzljVar2.zzp());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 11:
                                t2 = t3;
                                zzmh.zza((Object) t2, iZzc2 & 1048575, zzljVar2.zzj());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 12:
                                t2 = t3;
                                int iZze = zzljVar2.zze();
                                zzjp zzjpVarZzd = this.zzd(iZza);
                                if (zzjpVarZzd == null || zzjpVarZzd.zza(iZze)) {
                                    zzmh.zza((Object) t2, iZzc2 & 1048575, iZze);
                                    this.zzb((Object) t2, iZza);
                                    zzjaVar = zzjaVarZzb;
                                } else {
                                    objZzc = zzlk.zza(t2, iZzc, iZze, objZzc, zzmcVar);
                                    zzjaVar = zzjaVarZzb;
                                }
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 13:
                                t2 = t3;
                                zzmh.zza((Object) t2, iZzc2 & 1048575, zzljVar2.zzh());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 14:
                                t2 = t3;
                                zzmh.zza((Object) t2, iZzc2 & 1048575, zzljVar2.zzm());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 15:
                                t2 = t3;
                                zzmh.zza((Object) t2, iZzc2 & 1048575, zzljVar2.zzi());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 16:
                                t2 = t3;
                                zzmh.zza((Object) t2, iZzc2 & 1048575, zzljVar2.zzn());
                                this.zzb((Object) t2, iZza);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 17:
                                t2 = t3;
                                zzkq zzkqVar2 = (zzkq) this.zza((Object) t2, iZza);
                                zzljVar2.zza(zzkqVar2, (zzli<zzkq>) this.zze(iZza), zzixVar2);
                                this.zza(t2, iZza, zzkqVar2);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 18:
                                t2 = t3;
                                zzljVar2.zzc(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 19:
                                t2 = t3;
                                zzljVar2.zzg(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 20:
                                t2 = t3;
                                zzljVar2.zzi(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 21:
                                t2 = t3;
                                zzljVar2.zzq(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 22:
                                t2 = t3;
                                zzljVar2.zzh(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 23:
                                t2 = t3;
                                zzljVar2.zzf(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 24:
                                t2 = t3;
                                zzljVar2.zze(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 25:
                                t2 = t3;
                                zzljVar2.zza(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 26:
                                t2 = t3;
                                if (zzg(iZzc2)) {
                                    zzljVar2.zzo(this.zzo.zza(t2, iZzc2 & 1048575));
                                    zzjaVar = zzjaVarZzb;
                                } else {
                                    zzljVar2.zzn(this.zzo.zza(t2, iZzc2 & 1048575));
                                    zzjaVar = zzjaVarZzb;
                                }
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 27:
                                t2 = t3;
                                zzljVar2.zzb((List) this.zzo.zza(t2, iZzc2 & 1048575), (zzli) this.zze(iZza), zzixVar2);
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 28:
                                t2 = t3;
                                zzljVar2.zzb(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 29:
                                t2 = t3;
                                zzljVar2.zzp(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 30:
                                List<Integer> listZza = this.zzo.zza(t3, iZzc2 & 1048575);
                                zzljVar2.zzd(listZza);
                                zzjp zzjpVarZzd2 = this.zzd(iZza);
                                Object obj = objZzc;
                                zzmc zzmcVar3 = zzmcVar;
                                t4 = t3;
                                try {
                                    objZza2 = zzlk.zza(t4, iZzc, listZza, zzjpVarZzd2, obj, zzmcVar3);
                                    t2 = t4;
                                    zzmcVar = zzmcVar3;
                                    objZzc = objZza2;
                                    zzjaVar = zzjaVarZzb;
                                    zzixVar = zzixVar2;
                                    zzjaVarZzb = zzjaVar;
                                } catch (zzjs unused) {
                                    objZzc = obj;
                                    zzmcVar = zzmcVar3;
                                    t2 = t4;
                                    zzkuVar = this;
                                    try {
                                        zzmcVar.zza(zzljVar2);
                                        if (objZzc == null) {
                                            objZzc = zzmcVar.zzc(t2);
                                        }
                                        if (!zzmcVar.zza(objZzc, zzljVar2)) {
                                            objZza3 = objZzc;
                                            for (i2 = zzkuVar.zzl; i2 < zzkuVar.zzm; i2++) {
                                                objZza3 = zzkuVar.zza(t2, zzkuVar.zzk[i2], objZza3, (zzmc<UT, Object>) zzmcVar, t2);
                                            }
                                            if (objZza3 != null) {
                                                zzmcVar.zzb(t2, objZza3);
                                                return;
                                            }
                                            return;
                                        }
                                        zzixVar = zzixVar2;
                                        this = zzkuVar;
                                        zzjaVarZzb = zzjaVarZzb;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        th = th;
                                        objZza = objZzc;
                                        for (i = zzkuVar.zzl; i < zzkuVar.zzm; i++) {
                                            objZza = zzkuVar.zza(t2, zzkuVar.zzk[i], objZza, (zzmc<UT, Object>) zzmcVar, t2);
                                        }
                                        if (objZza != null) {
                                            zzmcVar.zzb(t2, objZza);
                                            throw th;
                                        }
                                        throw th;
                                    }
                                }
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 31:
                                t2 = t3;
                                zzljVar2.zzj(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 32:
                                t2 = t3;
                                zzljVar2.zzk(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 33:
                                t2 = t3;
                                zzljVar2.zzl(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 34:
                                t2 = t3;
                                zzljVar2.zzm(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 35:
                                t2 = t3;
                                zzljVar2.zzc(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 36:
                                t2 = t3;
                                zzljVar2.zzg(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 37:
                                t2 = t3;
                                zzljVar2.zzi(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 38:
                                t2 = t3;
                                zzljVar2.zzq(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 39:
                                t2 = t3;
                                zzljVar2.zzh(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 40:
                                t2 = t3;
                                zzljVar2.zzf(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 41:
                                t2 = t3;
                                zzljVar2.zze(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 42:
                                t2 = t3;
                                zzljVar2.zza(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 43:
                                t2 = t3;
                                zzljVar2.zzp(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 44:
                                try {
                                    List<Integer> listZza2 = this.zzo.zza(t3, iZzc2 & 1048575);
                                    zzljVar2.zzd(listZza2);
                                    zzjp zzjpVarZzd3 = this.zzd(iZza);
                                    Object obj2 = objZzc;
                                    zzmc zzmcVar4 = zzmcVar;
                                    t4 = t3;
                                    try {
                                        try {
                                            objZza2 = zzlk.zza(t4, iZzc, listZza2, zzjpVarZzd3, obj2, zzmcVar4);
                                            t2 = t4;
                                            zzmcVar = zzmcVar4;
                                            objZzc = objZza2;
                                            zzjaVar = zzjaVarZzb;
                                            zzixVar = zzixVar2;
                                            zzjaVarZzb = zzjaVar;
                                        } catch (zzjs unused2) {
                                            objZzc = obj2;
                                            zzmcVar = zzmcVar4;
                                            t2 = t4;
                                            zzkuVar = this;
                                            zzmcVar.zza(zzljVar2);
                                            if (objZzc == null) {
                                                objZzc = zzmcVar.zzc(t2);
                                            }
                                            if (!zzmcVar.zza(objZzc, zzljVar2)) {
                                                objZza3 = objZzc;
                                                while (i2 < zzkuVar.zzm) {
                                                    objZza3 = zzkuVar.zza(t2, zzkuVar.zzk[i2], objZza3, (zzmc<UT, Object>) zzmcVar, t2);
                                                }
                                                if (objZza3 != null) {
                                                    zzmcVar.zzb(t2, objZza3);
                                                    return;
                                                }
                                                return;
                                            }
                                            zzixVar = zzixVar2;
                                            this = zzkuVar;
                                            zzjaVarZzb = zzjaVarZzb;
                                        }
                                        zzljVar = zzljVar2;
                                        t = t2;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        objZzc = obj2;
                                        zzmcVar = zzmcVar4;
                                        t2 = t4;
                                        th = th;
                                        zzkuVar = this;
                                        objZza = objZzc;
                                        while (i < zzkuVar.zzm) {
                                            objZza = zzkuVar.zza(t2, zzkuVar.zzk[i], objZza, (zzmc<UT, Object>) zzmcVar, t2);
                                        }
                                        if (objZza != null) {
                                            zzmcVar.zzb(t2, objZza);
                                            throw th;
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    t2 = t3;
                                }
                                break;
                            case 45:
                                zzljVar2.zzj(this.zzo.zza(t3, iZzc2 & 1048575));
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 46:
                                zzljVar2.zzk(this.zzo.zza(t3, iZzc2 & 1048575));
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 47:
                                zzljVar2.zzl(this.zzo.zza(t3, iZzc2 & 1048575));
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 48:
                                zzljVar2.zzm(this.zzo.zza(t3, iZzc2 & 1048575));
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 49:
                                zzljVar2.zza((List) this.zzo.zza(t3, iZzc2 & 1048575), (zzli) this.zze(iZza), zzixVar2);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 50:
                                Object objZzf = this.zzf(iZza);
                                long jZzc = this.zzc(iZza) & 1048575;
                                Object objZze = zzmh.zze(t3, jZzc);
                                if (objZze == null) {
                                    objZze = this.zzr.zzb(objZzf);
                                    zzmh.zza(t3, jZzc, objZze);
                                } else if (this.zzr.zzf(objZze)) {
                                    Object objZzb = this.zzr.zzb(objZzf);
                                    this.zzr.zza(objZzb, objZze);
                                    zzmh.zza(t3, jZzc, objZzb);
                                    objZze = objZzb;
                                }
                                zzljVar2.zza(this.zzr.zze(objZze), this.zzr.zza(objZzf), zzixVar2);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 51:
                                zzmh.zza(t3, iZzc2 & 1048575, Double.valueOf(zzljVar2.zza()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 52:
                                zzmh.zza(t3, iZzc2 & 1048575, Float.valueOf(zzljVar2.zzb()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 53:
                                zzmh.zza(t3, iZzc2 & 1048575, Long.valueOf(zzljVar2.zzl()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 54:
                                zzmh.zza(t3, iZzc2 & 1048575, Long.valueOf(zzljVar2.zzo()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 55:
                                zzmh.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzljVar2.zzg()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case ParserConstants.IDENTIFIER /* 56 */:
                                zzmh.zza(t3, iZzc2 & 1048575, Long.valueOf(zzljVar2.zzk()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case ParserConstants.LETTER /* 57 */:
                                zzmh.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzljVar2.zzf()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case ParserConstants.DIGIT /* 58 */:
                                zzmh.zza(t3, iZzc2 & 1048575, Boolean.valueOf(zzljVar2.zzs()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case ParserConstants.REGISTER /* 59 */:
                                this.zza((Object) t3, iZzc2, zzljVar2);
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 60:
                                zzkq zzkqVar3 = (zzkq) this.zza(t3, iZzc, iZza);
                                zzljVar2.zzb(zzkqVar3, (zzli<zzkq>) this.zze(iZza), zzixVar2);
                                this.zza(t3, iZzc, iZza, zzkqVar3);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 61:
                                zzmh.zza(t3, iZzc2 & 1048575, zzljVar2.zzp());
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case ParserConstants.STRING_LITERAL /* 62 */:
                                zzmh.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzljVar2.zzj()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                int iZze2 = zzljVar2.zze();
                                zzjp zzjpVarZzd4 = this.zzd(iZza);
                                if (zzjpVarZzd4 == null || zzjpVarZzd4.zza(iZze2)) {
                                    zzmh.zza(t3, iZzc2 & 1048575, Integer.valueOf(iZze2));
                                    this.zzb(t3, iZzc, iZza);
                                    t2 = t3;
                                    zzjaVar = zzjaVarZzb;
                                    zzixVar = zzixVar2;
                                    zzjaVarZzb = zzjaVar;
                                    zzljVar = zzljVar2;
                                    t = t2;
                                } else {
                                    objZzc = zzlk.zza(t3, iZzc, iZze2, objZzc, zzmcVar);
                                    zzljVar = zzljVar2;
                                    t = t3;
                                    zzixVar = zzixVar2;
                                }
                                break;
                            case 64:
                                zzmh.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzljVar2.zzh()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                                zzmh.zza(t3, iZzc2 & 1048575, Long.valueOf(zzljVar2.zzm()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                zzmh.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzljVar2.zzi()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                                zzmh.zza(t3, iZzc2 & 1048575, Long.valueOf(zzljVar2.zzn()));
                                this.zzb(t3, iZzc, iZza);
                                t2 = t3;
                                zzjaVar = zzjaVarZzb;
                                zzixVar = zzixVar2;
                                zzjaVarZzb = zzjaVar;
                                zzljVar = zzljVar2;
                                t = t2;
                                break;
                            case 68:
                                try {
                                    try {
                                        zzkq zzkqVar4 = (zzkq) this.zza(t3, iZzc, iZza);
                                        zzljVar2.zza(zzkqVar4, (zzli<zzkq>) this.zze(iZza), zzixVar2);
                                        this.zza(t3, iZzc, iZza, zzkqVar4);
                                        t2 = t3;
                                        zzjaVar = zzjaVarZzb;
                                        zzixVar = zzixVar2;
                                        zzjaVarZzb = zzjaVar;
                                    } catch (zzjs unused3) {
                                        t2 = t3;
                                        zzkuVar = this;
                                        zzmcVar.zza(zzljVar2);
                                        if (objZzc == null) {
                                            objZzc = zzmcVar.zzc(t2);
                                        }
                                        if (!zzmcVar.zza(objZzc, zzljVar2)) {
                                            objZza3 = objZzc;
                                            while (i2 < zzkuVar.zzm) {
                                                objZza3 = zzkuVar.zza(t2, zzkuVar.zzk[i2], objZza3, (zzmc<UT, Object>) zzmcVar, t2);
                                            }
                                            if (objZza3 != null) {
                                                zzmcVar.zzb(t2, objZza3);
                                                return;
                                            }
                                            return;
                                        }
                                        zzixVar = zzixVar2;
                                        this = zzkuVar;
                                        zzjaVarZzb = zzjaVarZzb;
                                    }
                                    zzljVar = zzljVar2;
                                    t = t2;
                                } catch (Throwable th10) {
                                    th = th10;
                                    th = th;
                                    zzkuVar = this;
                                    t2 = t3;
                                    objZza = objZzc;
                                    while (i < zzkuVar.zzm) {
                                        objZza = zzkuVar.zza(t2, zzkuVar.zzk[i], objZza, (zzmc<UT, Object>) zzmcVar, t2);
                                    }
                                    if (objZza != null) {
                                        zzmcVar.zzb(t2, objZza);
                                        throw th;
                                    }
                                    throw th;
                                }
                                break;
                            default:
                                t2 = t3;
                                if (objZzc == null) {
                                    try {
                                        objZzc = zzmcVar.zzc(t2);
                                    } catch (zzjs unused4) {
                                        zzkuVar = this;
                                        zzmcVar.zza(zzljVar2);
                                        if (objZzc == null) {
                                            objZzc = zzmcVar.zzc(t2);
                                        }
                                        if (!zzmcVar.zza(objZzc, zzljVar2)) {
                                            objZza3 = objZzc;
                                            while (i2 < zzkuVar.zzm) {
                                                objZza3 = zzkuVar.zza(t2, zzkuVar.zzk[i2], objZza3, (zzmc<UT, Object>) zzmcVar, t2);
                                            }
                                            if (objZza3 != null) {
                                                zzmcVar.zzb(t2, objZza3);
                                                return;
                                            }
                                            return;
                                        }
                                        zzixVar = zzixVar2;
                                        this = zzkuVar;
                                        zzjaVarZzb = zzjaVarZzb;
                                    }
                                }
                                try {
                                    zzjaVar = zzjaVarZzb;
                                    if (!zzmcVar.zza(objZzc, zzljVar2)) {
                                        Object objZza7 = objZzc;
                                        for (int i5 = this.zzl; i5 < this.zzm; i5++) {
                                            objZza7 = this.zza(t2, this.zzk[i5], objZza7, (zzmc<UT, Object>) zzmcVar, t2);
                                        }
                                        if (objZza7 != null) {
                                            zzmcVar.zzb(t2, objZza7);
                                            return;
                                        }
                                        return;
                                    }
                                    zzixVar = zzixVar2;
                                    zzjaVarZzb = zzjaVar;
                                    zzljVar = zzljVar2;
                                    t = t2;
                                } catch (Throwable th11) {
                                    th = th11;
                                    zzkuVar = this;
                                    th = th;
                                    objZza = objZzc;
                                    while (i < zzkuVar.zzm) {
                                        objZza = zzkuVar.zza(t2, zzkuVar.zzk[i], objZza, (zzmc<UT, Object>) zzmcVar, t2);
                                    }
                                    if (objZza != null) {
                                        zzmcVar.zzb(t2, objZza);
                                        throw th;
                                    }
                                    throw th;
                                }
                                break;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        zzkuVar = this;
                        t2 = t3;
                    }
                }
            } catch (Throwable th13) {
                th = th13;
                zzkuVar = this;
                t2 = t;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zza(T t, byte[] bArr, int i, int i2, zzhw zzhwVar) throws IOException {
        zza(t, bArr, i, i2, 0, zzhwVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t, T t2, int i) {
        if (zzc((Object) t2, i)) {
            long jZzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, jZzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
            }
            zzli zzliVarZze = zze(i);
            if (!zzc((Object) t, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(t, jZzc, object);
                } else {
                    Object objZza = zzliVarZze.zza();
                    zzliVarZze.zza(objZza, object);
                    unsafe.putObject(t, jZzc, objZza);
                }
                zzb((Object) t, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jZzc);
            if (!zzg(object2)) {
                Object objZza2 = zzliVarZze.zza();
                zzliVarZze.zza(objZza2, object2);
                unsafe.putObject(t, jZzc, objZza2);
                object2 = objZza2;
            }
            zzliVarZze.zza(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t, T t2, int i) {
        int i2 = this.zzc[i];
        if (zzc(t2, i2, i)) {
            long jZzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, jZzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
            }
            zzli zzliVarZze = zze(i);
            if (!zzc(t, i2, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(t, jZzc, object);
                } else {
                    Object objZza = zzliVarZze.zza();
                    zzliVarZze.zza(objZza, object);
                    unsafe.putObject(t, jZzc, objZza);
                }
                zzb(t, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jZzc);
            if (!zzg(object2)) {
                Object objZza2 = zzliVarZze.zza();
                zzliVarZze.zza(objZza2, object2);
                unsafe.putObject(t, jZzc, objZza2);
                object2 = objZza2;
            }
            zzliVarZze.zza(object2, object);
        }
    }

    private final void zza(Object obj, int i, zzlj zzljVar) throws IOException {
        if (zzg(i)) {
            zzmh.zza(obj, i & 1048575, zzljVar.zzr());
        } else if (this.zzi) {
            zzmh.zza(obj, i & 1048575, zzljVar.zzq());
        } else {
            zzmh.zza(obj, i & 1048575, zzljVar.zzp());
        }
    }

    private final void zzb(T t, int i) {
        int iZzb = zzb(i);
        long j = 1048575 & iZzb;
        if (j == 1048575) {
            return;
        }
        zzmh.zza((Object) t, j, (1 << (iZzb >>> 20)) | zzmh.zzc(t, j));
    }

    private final void zzb(T t, int i, int i2) {
        zzmh.zza((Object) t, zzb(i2) & 1048575, i);
    }

    private final void zza(T t, int i, Object obj) {
        zzb.putObject(t, zzc(i) & 1048575, obj);
        zzb((Object) t, i);
    }

    private final void zza(T t, int i, int i2, Object obj) {
        zzb.putObject(t, zzc(i2) & 1048575, obj);
        zzb(t, i, i2);
    }

    private final <K, V> void zza(zzmx zzmxVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzmxVar.zza(i, this.zzr.zza(zzf(i2)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i, Object obj, zzmx zzmxVar) throws IOException {
        if (obj instanceof String) {
            zzmxVar.zza(i, (String) obj);
        } else {
            zzmxVar.zza(i, (zzhx) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:176:0x054b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zza(T t, zzmx zzmxVar) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it2;
        int i;
        int i2;
        int i3;
        Iterator itZzc;
        Map.Entry<?, ?> entry2;
        zzku<T> zzkuVar = this;
        int i4 = 267386880;
        boolean z = true;
        int i5 = 1048575;
        if (zzmxVar.zza() == 2) {
            zza(zzkuVar.zzp, t, zzmxVar);
            if (zzkuVar.zzh) {
                zzja<T> zzjaVarZza = zzkuVar.zzq.zza(t);
                if (zzjaVarZza.zza.isEmpty()) {
                    itZzc = null;
                    entry2 = null;
                } else {
                    itZzc = zzjaVarZza.zzc();
                    entry2 = (Map.Entry) itZzc.next();
                }
            } else {
                itZzc = null;
                entry2 = null;
            }
            for (int length = zzkuVar.zzc.length - 3; length >= 0; length -= 3) {
                int iZzc = zzkuVar.zzc(length);
                int i6 = zzkuVar.zzc[length];
                while (entry2 != null && zzkuVar.zzq.zza(entry2) > i6) {
                    zzkuVar.zzq.zza(zzmxVar, entry2);
                    entry2 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
                }
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zza(i6, zzmh.zza(t, iZzc & 1048575));
                        }
                        break;
                    case 1:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zza(i6, zzmh.zzb(t, iZzc & 1048575));
                        }
                        break;
                    case 2:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zzb(i6, zzmh.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 3:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zze(i6, zzmh.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 4:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zzc(i6, zzmh.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 5:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zza(i6, zzmh.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 6:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zzb(i6, zzmh.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 7:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zza(i6, zzmh.zzh(t, iZzc & 1048575));
                        }
                        break;
                    case 8:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zza(i6, zzmh.zze(t, iZzc & 1048575), zzmxVar);
                        }
                        break;
                    case 9:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zzb(i6, zzmh.zze(t, iZzc & 1048575), zzkuVar.zze(length));
                        }
                        break;
                    case 10:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zza(i6, (zzhx) zzmh.zze(t, iZzc & 1048575));
                        }
                        break;
                    case 11:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zzf(i6, zzmh.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 12:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zza(i6, zzmh.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 13:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zzd(i6, zzmh.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 14:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zzc(i6, zzmh.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 15:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zze(i6, zzmh.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 16:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zzd(i6, zzmh.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 17:
                        if (zzkuVar.zzc((Object) t, length)) {
                            zzmxVar.zza(i6, zzmh.zze(t, iZzc & 1048575), zzkuVar.zze(length));
                        }
                        break;
                    case 18:
                        zzlk.zzb(zzkuVar.zzc[length], (List<Double>) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 19:
                        zzlk.zzf(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 20:
                        zzlk.zzh(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 21:
                        zzlk.zzn(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 22:
                        zzlk.zzg(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 23:
                        zzlk.zze(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 24:
                        zzlk.zzd(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 25:
                        zzlk.zza(zzkuVar.zzc[length], (List<Boolean>) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 26:
                        zzlk.zzb(zzkuVar.zzc[length], (List<String>) zzmh.zze(t, iZzc & 1048575), zzmxVar);
                        break;
                    case 27:
                        zzlk.zzb(zzkuVar.zzc[length], (List<?>) zzmh.zze(t, iZzc & 1048575), zzmxVar, zzkuVar.zze(length));
                        break;
                    case 28:
                        zzlk.zza(zzkuVar.zzc[length], (List<zzhx>) zzmh.zze(t, iZzc & 1048575), zzmxVar);
                        break;
                    case 29:
                        zzlk.zzm(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 30:
                        zzlk.zzc(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 31:
                        zzlk.zzi(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 32:
                        zzlk.zzj(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 33:
                        zzlk.zzk(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 34:
                        zzlk.zzl(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, false);
                        break;
                    case 35:
                        zzlk.zzb(zzkuVar.zzc[length], (List<Double>) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 36:
                        zzlk.zzf(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 37:
                        zzlk.zzh(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 38:
                        zzlk.zzn(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 39:
                        zzlk.zzg(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 40:
                        zzlk.zze(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 41:
                        zzlk.zzd(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 42:
                        zzlk.zza(zzkuVar.zzc[length], (List<Boolean>) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 43:
                        zzlk.zzm(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 44:
                        zzlk.zzc(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 45:
                        zzlk.zzi(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 46:
                        zzlk.zzj(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 47:
                        zzlk.zzk(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 48:
                        zzlk.zzl(zzkuVar.zzc[length], (List) zzmh.zze(t, iZzc & 1048575), zzmxVar, true);
                        break;
                    case 49:
                        zzlk.zza(zzkuVar.zzc[length], (List<?>) zzmh.zze(t, iZzc & 1048575), zzmxVar, zzkuVar.zze(length));
                        break;
                    case 50:
                        zzkuVar.zza(zzmxVar, i6, zzmh.zze(t, iZzc & 1048575), length);
                        break;
                    case 51:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zza(i6, zza(t, iZzc & 1048575));
                        }
                        break;
                    case 52:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zza(i6, zzb(t, iZzc & 1048575));
                        }
                        break;
                    case 53:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zzb(i6, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 54:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zze(i6, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 55:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zzc(i6, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case ParserConstants.IDENTIFIER /* 56 */:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zza(i6, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case ParserConstants.LETTER /* 57 */:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zzb(i6, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case ParserConstants.DIGIT /* 58 */:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zza(i6, zze(t, iZzc & 1048575));
                        }
                        break;
                    case ParserConstants.REGISTER /* 59 */:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zza(i6, zzmh.zze(t, iZzc & 1048575), zzmxVar);
                        }
                        break;
                    case 60:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zzb(i6, zzmh.zze(t, iZzc & 1048575), zzkuVar.zze(length));
                        }
                        break;
                    case 61:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zza(i6, (zzhx) zzmh.zze(t, iZzc & 1048575));
                        }
                        break;
                    case ParserConstants.STRING_LITERAL /* 62 */:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zzf(i6, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zza(i6, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 64:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zzd(i6, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zzc(i6, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zze(i6, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zzd(i6, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 68:
                        if (zzkuVar.zzc(t, i6, length)) {
                            zzmxVar.zza(i6, zzmh.zze(t, iZzc & 1048575), zzkuVar.zze(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                zzkuVar.zzq.zza(zzmxVar, entry2);
                entry2 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
            }
            return;
        }
        if (zzkuVar.zzh) {
            zzja<T> zzjaVarZza2 = zzkuVar.zzq.zza(t);
            if (zzjaVarZza2.zza.isEmpty()) {
                entry = null;
                it2 = null;
            } else {
                Iterator itZzd = zzjaVarZza2.zzd();
                entry = (Map.Entry) itZzd.next();
                it2 = itZzd;
            }
        } else {
            entry = null;
            it2 = null;
        }
        int length2 = zzkuVar.zzc.length;
        Unsafe unsafe = zzb;
        int i7 = 0;
        int i8 = 0;
        int i9 = 1048575;
        while (i7 < length2) {
            int iZzc2 = zzkuVar.zzc(i7);
            int i10 = i4;
            int[] iArr = zzkuVar.zzc;
            int i11 = iArr[i7];
            int i12 = (iZzc2 & i10) >>> 20;
            boolean z2 = z;
            if (i12 <= 17) {
                int i13 = iArr[i7 + 2];
                int i14 = i13 & i5;
                if (i14 != i9) {
                    i8 = i14 == i5 ? 0 : unsafe.getInt(t, i14);
                    i9 = i14;
                }
                i = i9;
                i2 = i8;
                i3 = (z2 ? 1 : 0) << (i13 >>> 20);
            } else {
                i = i9;
                i2 = i8;
                i3 = 0;
            }
            while (entry != null && zzkuVar.zzq.zza(entry) <= i11) {
                zzkuVar.zzq.zza(zzmxVar, entry);
                entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
            }
            Iterator it3 = it2;
            long j = iZzc2 & i5;
            switch (i12) {
                case 0:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zza(i11, zzmh.zza(t, j));
                    }
                    break;
                case 1:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zza(i11, zzmh.zzb(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 2:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zzb(i11, unsafe.getLong(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 3:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zze(i11, unsafe.getLong(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 4:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zzc(i11, unsafe.getInt(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 5:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zza(i11, unsafe.getLong(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 6:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zzb(i11, unsafe.getInt(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 7:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zza(i11, zzmh.zzh(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 8:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zza(i11, unsafe.getObject(t, j), zzmxVar);
                    }
                    zzkuVar = this;
                    break;
                case 9:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zzb(i11, unsafe.getObject(t, j), zzkuVar.zze(i7));
                    }
                    break;
                case 10:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zza(i11, (zzhx) unsafe.getObject(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 11:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zzf(i11, unsafe.getInt(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 12:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zza(i11, unsafe.getInt(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 13:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zzd(i11, unsafe.getInt(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 14:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zzc(i11, unsafe.getLong(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 15:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zze(i11, unsafe.getInt(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 16:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zzd(i11, unsafe.getLong(t, j));
                    }
                    zzkuVar = this;
                    break;
                case 17:
                    z = z2 ? 1 : 0;
                    if (zzkuVar.zza(t, i7, i, i2, i3)) {
                        zzmxVar.zza(i11, unsafe.getObject(t, j), zzkuVar.zze(i7));
                    }
                    break;
                case 18:
                    z = z2 ? 1 : 0;
                    zzlk.zzb(zzkuVar.zzc[i7], (List<Double>) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 19:
                    z = z2 ? 1 : 0;
                    zzlk.zzf(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 20:
                    z = z2 ? 1 : 0;
                    zzlk.zzh(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 21:
                    z = z2 ? 1 : 0;
                    zzlk.zzn(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 22:
                    z = z2 ? 1 : 0;
                    zzlk.zzg(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 23:
                    z = z2 ? 1 : 0;
                    zzlk.zze(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 24:
                    z = z2 ? 1 : 0;
                    zzlk.zzd(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 25:
                    z = z2 ? 1 : 0;
                    zzlk.zza(zzkuVar.zzc[i7], (List<Boolean>) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 26:
                    z = z2 ? 1 : 0;
                    zzlk.zzb(zzkuVar.zzc[i7], (List<String>) unsafe.getObject(t, j), zzmxVar);
                    break;
                case 27:
                    z = z2 ? 1 : 0;
                    zzlk.zzb(zzkuVar.zzc[i7], (List<?>) unsafe.getObject(t, j), zzmxVar, zzkuVar.zze(i7));
                    break;
                case 28:
                    z = z2 ? 1 : 0;
                    zzlk.zza(zzkuVar.zzc[i7], (List<zzhx>) unsafe.getObject(t, j), zzmxVar);
                    break;
                case 29:
                    z = z2 ? 1 : 0;
                    zzlk.zzm(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 30:
                    z = z2 ? 1 : 0;
                    zzlk.zzc(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 31:
                    z = z2 ? 1 : 0;
                    zzlk.zzi(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 32:
                    z = z2 ? 1 : 0;
                    zzlk.zzj(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 33:
                    z = z2 ? 1 : 0;
                    zzlk.zzk(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 34:
                    z = z2 ? 1 : 0;
                    zzlk.zzl(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, false);
                    break;
                case 35:
                    z = z2 ? 1 : 0;
                    zzlk.zzb(zzkuVar.zzc[i7], (List<Double>) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 36:
                    z = z2 ? 1 : 0;
                    zzlk.zzf(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 37:
                    z = z2 ? 1 : 0;
                    zzlk.zzh(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 38:
                    z = z2 ? 1 : 0;
                    zzlk.zzn(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 39:
                    z = z2 ? 1 : 0;
                    zzlk.zzg(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 40:
                    z = z2 ? 1 : 0;
                    zzlk.zze(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 41:
                    z = z2 ? 1 : 0;
                    zzlk.zzd(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 42:
                    z = z2 ? 1 : 0;
                    zzlk.zza(zzkuVar.zzc[i7], (List<Boolean>) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 43:
                    z = z2 ? 1 : 0;
                    zzlk.zzm(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 44:
                    z = z2 ? 1 : 0;
                    zzlk.zzc(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 45:
                    z = z2 ? 1 : 0;
                    zzlk.zzi(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 46:
                    z = z2 ? 1 : 0;
                    zzlk.zzj(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 47:
                    z = z2 ? 1 : 0;
                    zzlk.zzk(zzkuVar.zzc[i7], (List) unsafe.getObject(t, j), zzmxVar, z);
                    break;
                case 48:
                    int i15 = zzkuVar.zzc[i7];
                    List list = (List) unsafe.getObject(t, j);
                    z = z2 ? 1 : 0;
                    zzlk.zzl(i15, list, zzmxVar, z);
                    break;
                case 49:
                    zzlk.zza(zzkuVar.zzc[i7], (List<?>) unsafe.getObject(t, j), zzmxVar, zzkuVar.zze(i7));
                    z = z2 ? 1 : 0;
                    break;
                case 50:
                    zzkuVar.zza(zzmxVar, i11, unsafe.getObject(t, j), i7);
                    z = z2 ? 1 : 0;
                    break;
                case 51:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zza(i11, zza(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 52:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zza(i11, zzb(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 53:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zzb(i11, zzd(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 54:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zze(i11, zzd(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 55:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zzc(i11, zzc(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case ParserConstants.IDENTIFIER /* 56 */:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zza(i11, zzd(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case ParserConstants.LETTER /* 57 */:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zzb(i11, zzc(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case ParserConstants.DIGIT /* 58 */:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zza(i11, zze(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case ParserConstants.REGISTER /* 59 */:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zza(i11, unsafe.getObject(t, j), zzmxVar);
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 60:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zzb(i11, unsafe.getObject(t, j), zzkuVar.zze(i7));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 61:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zza(i11, (zzhx) unsafe.getObject(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case ParserConstants.STRING_LITERAL /* 62 */:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zzf(i11, zzc(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zza(i11, zzc(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 64:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zzd(i11, zzc(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zzc(i11, zzd(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zze(i11, zzc(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zzd(i11, zzd(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 68:
                    if (zzkuVar.zzc(t, i11, i7)) {
                        zzmxVar.zza(i11, unsafe.getObject(t, j), zzkuVar.zze(i7));
                    }
                    z = z2 ? 1 : 0;
                    break;
                default:
                    z = z2 ? 1 : 0;
                    break;
            }
            i7 += 3;
            i8 = i2;
            it2 = it3;
            i5 = 1048575;
            i9 = i;
            entry = entry;
            i4 = i10;
        }
        Iterator it4 = it2;
        while (entry != null) {
            zzkuVar.zzq.zza(zzmxVar, entry);
            entry = it4.hasNext() ? (Map.Entry) it4.next() : null;
        }
        zza(zzkuVar.zzp, t, zzmxVar);
    }

    private static <UT, UB> void zza(zzmc<UT, UB> zzmcVar, T t, zzmx zzmxVar) throws IOException {
        zzmcVar.zzb(zzmcVar.zzd(t), zzmxVar);
    }

    private final boolean zzc(T t, T t2, int i) {
        return zzc((Object) t, i) == zzc((Object) t2, i);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c1  */
    @Override // com.google.android.gms.internal.measurement.zzli
    public final boolean zzb(T t, T t2) {
        int length = this.zzc.length;
        int i = 0;
        while (true) {
            boolean zZza = true;
            if (i < length) {
                int iZzc = zzc(i);
                long j = iZzc & 1048575;
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (!zzc(t, t2, i) || Double.doubleToLongBits(zzmh.zza(t, j)) != Double.doubleToLongBits(zzmh.zza(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i) || Float.floatToIntBits(zzmh.zzb(t, j)) != Float.floatToIntBits(zzmh.zzb(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i) || zzmh.zzd(t, j) != zzmh.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i) || zzmh.zzd(t, j) != zzmh.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i) || zzmh.zzc(t, j) != zzmh.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i) || zzmh.zzd(t, j) != zzmh.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i) || zzmh.zzc(t, j) != zzmh.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i) || zzmh.zzh(t, j) != zzmh.zzh(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i) || !zzlk.zza(zzmh.zze(t, j), zzmh.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i) || !zzlk.zza(zzmh.zze(t, j), zzmh.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i) || !zzlk.zza(zzmh.zze(t, j), zzmh.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i) || zzmh.zzc(t, j) != zzmh.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i) || zzmh.zzc(t, j) != zzmh.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i) || zzmh.zzc(t, j) != zzmh.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i) || zzmh.zzd(t, j) != zzmh.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i) || zzmh.zzc(t, j) != zzmh.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i) || zzmh.zzd(t, j) != zzmh.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i) || !zzlk.zza(zzmh.zze(t, j), zzmh.zze(t2, j))) {
                            zZza = false;
                        }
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
                        zZza = zzlk.zza(zzmh.zze(t, j), zzmh.zze(t2, j));
                        break;
                    case 50:
                        zZza = zzlk.zza(zzmh.zze(t, j), zzmh.zze(t2, j));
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
                        long jZzb = zzb(i) & 1048575;
                        if (zzmh.zzc(t, jZzb) != zzmh.zzc(t2, jZzb) || !zzlk.zza(zzmh.zze(t, j), zzmh.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                }
                if (!zZza) {
                    return false;
                }
                i += 3;
            } else {
                if (!this.zzp.zzd(t).equals(this.zzp.zzd(t2))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzq.zza(t).equals(this.zzq.zza(t2));
                }
                return true;
            }
        }
    }

    private final boolean zzc(T t, int i) {
        int iZzb = zzb(i);
        long j = iZzb & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzb >>> 20)) & zzmh.zzc(t, j)) != 0;
        }
        int iZzc = zzc(i);
        long j2 = iZzc & 1048575;
        switch ((iZzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzmh.zza(t, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzmh.zzb(t, j2)) != 0;
            case 2:
                return zzmh.zzd(t, j2) != 0;
            case 3:
                return zzmh.zzd(t, j2) != 0;
            case 4:
                return zzmh.zzc(t, j2) != 0;
            case 5:
                return zzmh.zzd(t, j2) != 0;
            case 6:
                return zzmh.zzc(t, j2) != 0;
            case 7:
                return zzmh.zzh(t, j2);
            case 8:
                Object objZze = zzmh.zze(t, j2);
                if (objZze instanceof String) {
                    return !((String) objZze).isEmpty();
                }
                if (objZze instanceof zzhx) {
                    return !zzhx.zza.equals(objZze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzmh.zze(t, j2) != null;
            case 10:
                return !zzhx.zza.equals(zzmh.zze(t, j2));
            case 11:
                return zzmh.zzc(t, j2) != 0;
            case 12:
                return zzmh.zzc(t, j2) != 0;
            case 13:
                return zzmh.zzc(t, j2) != 0;
            case 14:
                return zzmh.zzd(t, j2) != 0;
            case 15:
                return zzmh.zzc(t, j2) != 0;
            case 16:
                return zzmh.zzd(t, j2) != 0;
            case 17:
                return zzmh.zze(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzc((Object) t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec A[LOOP:2: B:53:0x00db->B:58:0x00ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21, types: [com.google.android.gms.internal.measurement.zzli] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v7, types: [com.google.android.gms.internal.measurement.zzli] */
    @Override // com.google.android.gms.internal.measurement.zzli
    public final boolean zzd(T t) {
        int i;
        int i2;
        zzku<T> zzkuVar;
        T t2;
        List list;
        ?? Zze;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < this.zzl) {
            int i7 = this.zzk[i5];
            int i8 = this.zzc[i7];
            int iZzc = this.zzc(i7);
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
            if ((268435456 & iZzc) != 0) {
                zzkuVar = this;
                t2 = t;
                if (!zzkuVar.zza(t2, i7, i, i2, i11)) {
                    return false;
                }
            } else {
                zzkuVar = this;
                t2 = t;
            }
            int i12 = (267386880 & iZzc) >>> 20;
            if (i12 == 9 || i12 == 17) {
                if (zzkuVar.zza(t2, i7, i, i2, i11) && !zza((Object) t2, iZzc, zzkuVar.zze(i7))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) zzmh.zze(t2, iZzc & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zze = zzkuVar.zze(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!Zze.zzd(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (i12 == 60 || i12 == 68) {
                if (zzkuVar.zzc(t2, i8, i7) && !zza((Object) t2, iZzc, zzkuVar.zze(i7))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) zzmh.zze(t2, iZzc & 1048575);
                if (list.isEmpty()) {
                    Zze = zzkuVar.zze(i7);
                    while (i3 < list.size()) {
                        if (!Zze.zzd(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i12 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzd = zzkuVar.zzr.zzd(zzmh.zze(t2, iZzc & 1048575));
                if (mapZzd.isEmpty()) {
                    continue;
                } else if (zzkuVar.zzr.zza(zzkuVar.zzf(i7)).zzc.zzb() == zzmy.MESSAGE) {
                    ?? Zza = 0;
                    for (Object obj : mapZzd.values()) {
                        if (Zza == 0) {
                            Zza = Zza;
                            Zza = zzle.zza().zza((Class) obj.getClass());
                        }
                        Zza = Zza;
                        if (!Zza.zzd(obj)) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            }
            i5++;
            this = zzkuVar;
            t = t2;
            i4 = i;
            i6 = i2;
        }
        zzku<T> zzkuVar2 = this;
        return !zzkuVar2.zzh || zzkuVar2.zzq.zza(t).zzg();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzli zzliVar) {
        return zzliVar.zzd(zzmh.zze(obj, i & 1048575));
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzjk) {
            return ((zzjk) obj).zzcj();
        }
        return true;
    }

    private final boolean zzc(T t, int i, int i2) {
        return zzmh.zzc(t, (long) (zzb(i2) & 1048575)) == i;
    }

    private static <T> boolean zze(T t, long j) {
        return ((Boolean) zzmh.zze(t, j)).booleanValue();
    }
}
