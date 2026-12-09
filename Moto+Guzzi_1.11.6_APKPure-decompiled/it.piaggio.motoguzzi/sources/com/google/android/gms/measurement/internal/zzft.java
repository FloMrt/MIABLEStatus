package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.List;
import org.apache.olingo.odata2.core.ep.util.FormatXml;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.0.1 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzft extends zzg {
    private final zzfs zza;
    private boolean zzb;

    @Override // com.google.android.gms.measurement.internal.zzg
    protected final boolean zzz() {
        return false;
    }

    private static long zza(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{ExifInterface.GPS_MEASUREMENT_3D}, null, null, "rowid desc", AppEventsConstants.EVENT_PARAM_VALUE_YES);
            if (cursorQuery.moveToFirst()) {
                return cursorQuery.getLong(0);
            }
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzij, com.google.android.gms.measurement.internal.zzil
    @Pure
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    private final SQLiteDatabase zzad() throws SQLiteException {
        if (this.zzb) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.zza.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.zzb = true;
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.zzij, com.google.android.gms.measurement.internal.zzil
    @Pure
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zza zzc() {
        return super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzij, com.google.android.gms.measurement.internal.zzil
    @Pure
    public final /* bridge */ /* synthetic */ zzad zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    @Pure
    public final /* bridge */ /* synthetic */ zzae zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    @Pure
    public final /* bridge */ /* synthetic */ zzaz zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzfq zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzft zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    @Pure
    public final /* bridge */ /* synthetic */ zzfv zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzij, com.google.android.gms.measurement.internal.zzil
    @Pure
    public final /* bridge */ /* synthetic */ zzfw zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    @Pure
    public final /* bridge */ /* synthetic */ zzgl zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzij, com.google.android.gms.measurement.internal.zzil
    @Pure
    public final /* bridge */ /* synthetic */ zzhg zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zziz zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzks zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzlb zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzml zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    @Pure
    public final /* bridge */ /* synthetic */ zznt zzq() {
        return super.zzq();
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e2  */
    public final List<AbstractSafeParcelable> zza(int i) throws Throwable {
        SQLiteDatabase sQLiteDatabaseZzad;
        Cursor cursorQuery;
        String str;
        String[] strArr;
        zzno zznoVarCreateFromParcel;
        zzac zzacVarCreateFromParcel;
        zzt();
        Cursor cursor = null;
        if (this.zzb) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (zzae()) {
            int i2 = 5;
            for (int i3 = 0; i3 < 5; i3++) {
                try {
                    sQLiteDatabaseZzad = zzad();
                    if (sQLiteDatabaseZzad == null) {
                        this.zzb = true;
                        if (sQLiteDatabaseZzad != null) {
                            sQLiteDatabaseZzad.close();
                        }
                        return null;
                    }
                    try {
                        sQLiteDatabaseZzad.beginTransaction();
                        long jZza = zza(sQLiteDatabaseZzad);
                        long j = -1;
                        if (jZza != -1) {
                            strArr = new String[]{String.valueOf(jZza)};
                            str = "rowid<?";
                        } else {
                            str = null;
                            strArr = null;
                        }
                        cursorQuery = sQLiteDatabaseZzad.query("messages", new String[]{"rowid", "type", FormatXml.ATOM_ENTRY}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                        while (cursorQuery.moveToNext()) {
                            try {
                                j = cursorQuery.getLong(0);
                                int i4 = cursorQuery.getInt(1);
                                byte[] blob = cursorQuery.getBlob(2);
                                if (i4 == 0) {
                                    Parcel parcelObtain = Parcel.obtain();
                                    try {
                                        try {
                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                            parcelObtain.setDataPosition(0);
                                            zzbf zzbfVarCreateFromParcel = zzbf.CREATOR.createFromParcel(parcelObtain);
                                            parcelObtain.recycle();
                                            if (zzbfVarCreateFromParcel != null) {
                                                arrayList.add(zzbfVarCreateFromParcel);
                                            }
                                        } catch (SafeParcelReader.ParseException unused) {
                                            zzj().zzg().zza("Failed to load event from local database");
                                            parcelObtain.recycle();
                                        }
                                    } catch (Throwable th) {
                                        parcelObtain.recycle();
                                        throw th;
                                    }
                                } else if (i4 == 1) {
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        try {
                                            parcelObtain2.unmarshall(blob, 0, blob.length);
                                            parcelObtain2.setDataPosition(0);
                                            zznoVarCreateFromParcel = zzno.CREATOR.createFromParcel(parcelObtain2);
                                            parcelObtain2.recycle();
                                        } catch (SafeParcelReader.ParseException unused2) {
                                            zzj().zzg().zza("Failed to load user property from local database");
                                            parcelObtain2.recycle();
                                            zznoVarCreateFromParcel = null;
                                        }
                                        if (zznoVarCreateFromParcel != null) {
                                            arrayList.add(zznoVarCreateFromParcel);
                                        }
                                    } catch (Throwable th2) {
                                        parcelObtain2.recycle();
                                        throw th2;
                                    }
                                } else if (i4 == 2) {
                                    Parcel parcelObtain3 = Parcel.obtain();
                                    try {
                                        try {
                                            parcelObtain3.unmarshall(blob, 0, blob.length);
                                            parcelObtain3.setDataPosition(0);
                                            zzacVarCreateFromParcel = zzac.CREATOR.createFromParcel(parcelObtain3);
                                            parcelObtain3.recycle();
                                        } catch (SafeParcelReader.ParseException unused3) {
                                            zzj().zzg().zza("Failed to load conditional user property from local database");
                                            parcelObtain3.recycle();
                                            zzacVarCreateFromParcel = null;
                                        }
                                        if (zzacVarCreateFromParcel != null) {
                                            arrayList.add(zzacVarCreateFromParcel);
                                        }
                                    } catch (Throwable th3) {
                                        parcelObtain3.recycle();
                                        throw th3;
                                    }
                                } else if (i4 == 3) {
                                    zzj().zzu().zza("Skipping app launch break");
                                } else {
                                    zzj().zzg().zza("Unknown record type in local database");
                                }
                            } catch (SQLiteDatabaseLockedException unused4) {
                                SystemClock.sleep(i2);
                                i2 += 20;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (sQLiteDatabaseZzad != null) {
                                    sQLiteDatabaseZzad.close();
                                }
                            } catch (SQLiteFullException e) {
                                e = e;
                                zzj().zzg().zza("Error reading entries from local database", e);
                                this.zzb = true;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (sQLiteDatabaseZzad != null) {
                                    sQLiteDatabaseZzad.close();
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                if (sQLiteDatabaseZzad != null) {
                                    try {
                                        if (sQLiteDatabaseZzad.inTransaction()) {
                                            sQLiteDatabaseZzad.endTransaction();
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseZzad != null) {
                                            sQLiteDatabaseZzad.close();
                                        }
                                        throw th;
                                    }
                                }
                                zzj().zzg().zza("Error reading entries from local database", e);
                                this.zzb = true;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (sQLiteDatabaseZzad != null) {
                                    sQLiteDatabaseZzad.close();
                                }
                            }
                        }
                        if (sQLiteDatabaseZzad.delete("messages", "rowid <= ?", new String[]{Long.toString(j)}) < arrayList.size()) {
                            zzj().zzg().zza("Fewer entries removed from local database than expected");
                        }
                        sQLiteDatabaseZzad.setTransactionSuccessful();
                        sQLiteDatabaseZzad.endTransaction();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (sQLiteDatabaseZzad != null) {
                            sQLiteDatabaseZzad.close();
                        }
                    } catch (SQLiteDatabaseLockedException unused5) {
                        cursorQuery = null;
                    } catch (SQLiteFullException e3) {
                        e = e3;
                        cursorQuery = null;
                    } catch (SQLiteException e4) {
                        e = e4;
                        cursorQuery = null;
                    } catch (Throwable th5) {
                        th = th5;
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (sQLiteDatabaseZzad != null) {
                            sQLiteDatabaseZzad.close();
                        }
                        throw th;
                    }
                } catch (SQLiteDatabaseLockedException unused6) {
                    sQLiteDatabaseZzad = null;
                    cursorQuery = null;
                } catch (SQLiteFullException e5) {
                    e = e5;
                    sQLiteDatabaseZzad = null;
                    cursorQuery = null;
                } catch (SQLiteException e6) {
                    e = e6;
                    sQLiteDatabaseZzad = null;
                    cursorQuery = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteDatabaseZzad = null;
                }
            }
            zzj().zzu().zza("Failed to read events from database in reasonable time");
            return null;
        }
        return arrayList;
    }

    zzft(zzhj zzhjVar) {
        super(zzhjVar);
        this.zza = new zzfs(this, zza(), "google_app_measurement_local.db");
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzij
    public final /* bridge */ /* synthetic */ void zzr() {
        super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzij
    public final /* bridge */ /* synthetic */ void zzs() {
        super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzij
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    public final void zzaa() {
        int iDelete;
        zzt();
        try {
            SQLiteDatabase sQLiteDatabaseZzad = zzad();
            if (sQLiteDatabaseZzad == null || (iDelete = sQLiteDatabaseZzad.delete("messages", null, null)) <= 0) {
                return;
            }
            zzj().zzp().zza("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error resetting local analytics data. error", e);
        }
    }

    public final boolean zzab() {
        return zza(3, new byte[0]);
    }

    private final boolean zzae() {
        return zza().getDatabasePath("google_app_measurement_local.db").exists();
    }

    public final boolean zzac() {
        zzt();
        if (this.zzb || !zzae()) {
            return false;
        }
        int i = 5;
        for (int i2 = 0; i2 < 5; i2++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                SQLiteDatabase sQLiteDatabaseZzad = zzad();
                if (sQLiteDatabaseZzad == null) {
                    this.zzb = true;
                    if (sQLiteDatabaseZzad != null) {
                        sQLiteDatabaseZzad.close();
                    }
                    return false;
                }
                sQLiteDatabaseZzad.beginTransaction();
                sQLiteDatabaseZzad.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                sQLiteDatabaseZzad.setTransactionSuccessful();
                sQLiteDatabaseZzad.endTransaction();
                if (sQLiteDatabaseZzad != null) {
                    sQLiteDatabaseZzad.close();
                }
                return true;
            } catch (SQLiteDatabaseLockedException unused) {
                SystemClock.sleep(i);
                i += 20;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteFullException e) {
                zzj().zzg().zza("Error deleting app launch break from local database", e);
                this.zzb = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteException e2) {
                if (0 != 0) {
                    try {
                        if (sQLiteDatabase.inTransaction()) {
                            sQLiteDatabase.endTransaction();
                        }
                    } catch (Throwable th) {
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                        throw th;
                    }
                }
                zzj().zzg().zza("Error deleting app launch break from local database", e2);
                this.zzb = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        zzj().zzu().zza("Error deleting app launch break from local database in reasonable time");
        return false;
    }

    public final boolean zza(zzac zzacVar) {
        zzq();
        byte[] bArrZza = zznt.zza((Parcelable) zzacVar);
        if (bArrZza.length > 131072) {
            zzj().zzm().zza("Conditional user property too long for local database. Sending directly to service");
            return false;
        }
        return zza(2, bArrZza);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0161  */
    /* JADX WARN: Code duplicated, block: B:104:0x0166  */
    /* JADX WARN: Code duplicated, block: B:109:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x0098 A[Catch: all -> 0x0058, SQLiteException -> 0x005b, SQLiteDatabaseLockedException -> 0x005f, SQLiteFullException -> 0x00bb, TRY_LEAVE, TryCatch #16 {all -> 0x0058, blocks: (B:21:0x004d, B:23:0x0053, B:36:0x0074, B:38:0x0098, B:40:0x00a2, B:42:0x00aa, B:51:0x00c5), top: B:112:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x0102 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:73:0x00fc, B:75:0x0102, B:76:0x0105), top: B:109:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0118  */
    /* JADX WARN: Code duplicated, block: B:80:0x011d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0130  */
    /* JADX WARN: Code duplicated, block: B:91:0x0135  */
    /* JADX WARN: Code duplicated, block: B:96:0x014f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0154  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r16v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v26 */
    /* JADX WARN: Type inference failed for: r16v27 */
    /* JADX WARN: Type inference failed for: r16v28 */
    /* JADX WARN: Type inference failed for: r16v29 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v30 */
    /* JADX WARN: Type inference failed for: r16v31 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    private final boolean zza(int i, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabaseZzad;
        ?? r16;
        boolean z;
        ?? RawQuery;
        ?? r17;
        long j;
        long j2;
        long jDelete;
        zzt();
        ?? r2 = 0;
        if (this.zzb) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i));
        contentValues.put(FormatXml.ATOM_ENTRY, bArr);
        int i2 = 0;
        int i3 = 5;
        for (int i4 = 5; i2 < i4; i4 = 5) {
            ?? r7 = 0;
             = 0;
            r7 = 0;
             = 0;
             = 0;
            ?? r8 = 0;
            ?? r9 = 0;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                sQLiteDatabaseZzad = zzad();
                try {
                    if (sQLiteDatabaseZzad == null) {
                        try {
                            this.zzb = true;
                            if (sQLiteDatabaseZzad != null) {
                                sQLiteDatabaseZzad.close();
                            }
                            return r2;
                        } catch (SQLiteFullException e) {
                            e = e;
                            r16 = r2;
                            zzj().zzg().zza("Error writing entry; local database full", e);
                            this.zzb = true;
                            if (r9 != 0) {
                                r9.close();
                            }
                            if (sQLiteDatabaseZzad != null) {
                                sQLiteDatabaseZzad.close();
                            }
                            i2++;
                            r2 = r16;
                        } catch (SQLiteException e2) {
                            e = e2;
                            r17 = r2;
                            RawQuery = 0;
                            z = true;
                            sQLiteDatabase = sQLiteDatabaseZzad;
                            RawQuery = RawQuery;
                            r16 = r17;
                            if (sQLiteDatabase != null) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    sQLiteDatabaseZzad = sQLiteDatabase;
                                    r7 = RawQuery;
                                    if (r7 != 0) {
                                        r7.close();
                                    }
                                    if (sQLiteDatabaseZzad != null) {
                                        sQLiteDatabaseZzad.close();
                                    }
                                    throw th;
                                }
                            }
                            zzj().zzg().zza("Error writing entry to local database", e);
                            this.zzb = z;
                            if (RawQuery != 0) {
                                RawQuery.close();
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                            i2++;
                            r2 = r16;
                        }
                    } else {
                        try {
                            try {
                                sQLiteDatabaseZzad.beginTransaction();
                                RawQuery = sQLiteDatabaseZzad.rawQuery("select count(1) from messages", null);
                                if (RawQuery != 0) {
                                    try {
                                        try {
                                            try {
                                                if (RawQuery.moveToFirst()) {
                                                    j = RawQuery.getLong(r2);
                                                } else {
                                                    j = 0;
                                                }
                                                if (j >= 100000) {
                                                    try {
                                                        zzj().zzg().zza("Data loss, local db full");
                                                        j2 = 100001 - j;
                                                        jDelete = sQLiteDatabaseZzad.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                                        if (jDelete != j2) {
                                                            r17 = r2;
                                                            try {
                                                                try {
                                                                    z = true;
                                                                    try {
                                                                        zzj().zzg().zza("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                                                        r17 = r17;
                                                                    } catch (SQLiteFullException e3) {
                                                                        e = e3;
                                                                        r9 = RawQuery;
                                                                        r16 = r17;
                                                                        zzj().zzg().zza("Error writing entry; local database full", e);
                                                                        this.zzb = true;
                                                                        if (r9 != 0) {
                                                                            r9.close();
                                                                        }
                                                                        if (sQLiteDatabaseZzad != null) {
                                                                            sQLiteDatabaseZzad.close();
                                                                        }
                                                                        i2++;
                                                                        r2 = r16;
                                                                    } catch (SQLiteException e4) {
                                                                        e = e4;
                                                                        sQLiteDatabase = sQLiteDatabaseZzad;
                                                                        RawQuery = RawQuery;
                                                                        r16 = r17;
                                                                        if (sQLiteDatabase != null) {
                                                                            if (sQLiteDatabase.inTransaction()) {
                                                                                sQLiteDatabase.endTransaction();
                                                                            }
                                                                        }
                                                                        zzj().zzg().zza("Error writing entry to local database", e);
                                                                        this.zzb = z;
                                                                        if (RawQuery != 0) {
                                                                            RawQuery.close();
                                                                        }
                                                                        if (sQLiteDatabase != null) {
                                                                            sQLiteDatabase.close();
                                                                        }
                                                                        i2++;
                                                                        r2 = r16;
                                                                    }
                                                                } catch (SQLiteDatabaseLockedException unused) {
                                                                    r8 = RawQuery;
                                                                    r16 = r17;
                                                                    SystemClock.sleep(i3);
                                                                    i3 += 20;
                                                                    if (r8 != 0) {
                                                                        r8.close();
                                                                    }
                                                                    if (sQLiteDatabaseZzad != null) {
                                                                        sQLiteDatabaseZzad.close();
                                                                    }
                                                                    i2++;
                                                                    r2 = r16;
                                                                }
                                                            } catch (SQLiteFullException e5) {
                                                                e = e5;
                                                                r17 = r17;
                                                                r9 = RawQuery;
                                                                r16 = r17;
                                                                zzj().zzg().zza("Error writing entry; local database full", e);
                                                                this.zzb = true;
                                                                if (r9 != 0) {
                                                                    r9.close();
                                                                }
                                                                if (sQLiteDatabaseZzad != null) {
                                                                    sQLiteDatabaseZzad.close();
                                                                }
                                                                i2++;
                                                                r2 = r16;
                                                            } catch (SQLiteException e6) {
                                                                e = e6;
                                                                RawQuery = RawQuery;
                                                                r17 = r17;
                                                                z = true;
                                                                sQLiteDatabase = sQLiteDatabaseZzad;
                                                                RawQuery = RawQuery;
                                                                r16 = r17;
                                                                if (sQLiteDatabase != null) {
                                                                    if (sQLiteDatabase.inTransaction()) {
                                                                        sQLiteDatabase.endTransaction();
                                                                    }
                                                                }
                                                                zzj().zzg().zza("Error writing entry to local database", e);
                                                                this.zzb = z;
                                                                if (RawQuery != 0) {
                                                                    RawQuery.close();
                                                                }
                                                                if (sQLiteDatabase != null) {
                                                                    sQLiteDatabase.close();
                                                                }
                                                                i2++;
                                                                r2 = r16;
                                                            }
                                                        } else {
                                                            r17 = r2;
                                                            z = true;
                                                        }
                                                    } catch (SQLiteFullException e7) {
                                                        e = e7;
                                                        r17 = r2;
                                                    }
                                                } else {
                                                    r17 = r2;
                                                    z = true;
                                                }
                                                sQLiteDatabaseZzad.insertOrThrow("messages", null, contentValues);
                                                sQLiteDatabaseZzad.setTransactionSuccessful();
                                                sQLiteDatabaseZzad.endTransaction();
                                                if (RawQuery != 0) {
                                                    RawQuery.close();
                                                }
                                                if (sQLiteDatabaseZzad != null) {
                                                    sQLiteDatabaseZzad.close();
                                                }
                                                return z;
                                            } catch (SQLiteFullException e8) {
                                                e = e8;
                                                r17 = r2;
                                                r9 = RawQuery;
                                                r16 = r17;
                                                zzj().zzg().zza("Error writing entry; local database full", e);
                                                this.zzb = true;
                                                if (r9 != 0) {
                                                    r9.close();
                                                }
                                                if (sQLiteDatabaseZzad != null) {
                                                    sQLiteDatabaseZzad.close();
                                                }
                                                i2++;
                                                r2 = r16;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r7 = RawQuery;
                                            if (r7 != 0) {
                                                r7.close();
                                            }
                                            if (sQLiteDatabaseZzad != null) {
                                                sQLiteDatabaseZzad.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused2) {
                                        r17 = r2;
                                        r8 = RawQuery;
                                        r16 = r17;
                                        SystemClock.sleep(i3);
                                        i3 += 20;
                                        if (r8 != 0) {
                                            r8.close();
                                        }
                                        if (sQLiteDatabaseZzad != null) {
                                            sQLiteDatabaseZzad.close();
                                        }
                                        i2++;
                                        r2 = r16;
                                    } catch (SQLiteException e9) {
                                        e = e9;
                                        r17 = r2;
                                        RawQuery = RawQuery;
                                        z = true;
                                        sQLiteDatabase = sQLiteDatabaseZzad;
                                        RawQuery = RawQuery;
                                        r16 = r17;
                                        if (sQLiteDatabase != null) {
                                            if (sQLiteDatabase.inTransaction()) {
                                                sQLiteDatabase.endTransaction();
                                            }
                                        }
                                        zzj().zzg().zza("Error writing entry to local database", e);
                                        this.zzb = z;
                                        if (RawQuery != 0) {
                                            RawQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        i2++;
                                        r2 = r16;
                                    }
                                } else {
                                    j = 0;
                                    if (j >= 100000) {
                                        zzj().zzg().zza("Data loss, local db full");
                                        j2 = 100001 - j;
                                        jDelete = sQLiteDatabaseZzad.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                        if (jDelete != j2) {
                                            r17 = r2;
                                            z = true;
                                            zzj().zzg().zza("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                            r17 = r17;
                                        } else {
                                            r17 = r2;
                                            z = true;
                                        }
                                    } else {
                                        r17 = r2;
                                        z = true;
                                    }
                                    sQLiteDatabaseZzad.insertOrThrow("messages", null, contentValues);
                                    sQLiteDatabaseZzad.setTransactionSuccessful();
                                    sQLiteDatabaseZzad.endTransaction();
                                    if (RawQuery != 0) {
                                        RawQuery.close();
                                    }
                                    if (sQLiteDatabaseZzad != null) {
                                        sQLiteDatabaseZzad.close();
                                    }
                                    return z;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (SQLiteFullException e10) {
                            e = e10;
                            r16 = r2;
                        } catch (SQLiteException e11) {
                            e = e11;
                            r17 = r2;
                            z = true;
                            RawQuery = 0;
                        }
                        if (r7 != 0) {
                            r7.close();
                        }
                        if (sQLiteDatabaseZzad != null) {
                            sQLiteDatabaseZzad.close();
                        }
                        throw th;
                    }
                    th = th3;
                } catch (SQLiteDatabaseLockedException unused3) {
                    r16 = r2;
                }
            } catch (SQLiteDatabaseLockedException unused4) {
                r16 = r2;
                sQLiteDatabaseZzad = null;
            } catch (SQLiteFullException e12) {
                e = e12;
                r16 = r2;
                sQLiteDatabaseZzad = null;
            } catch (SQLiteException e13) {
                e = e13;
                r16 = r2;
                z = true;
                RawQuery = 0;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabaseZzad = null;
            }
            if (r7 != 0) {
                r7.close();
            }
            if (sQLiteDatabaseZzad != null) {
                sQLiteDatabaseZzad.close();
            }
            throw th;
        }
        ?? r18 = r2;
        zzj().zzp().zza("Failed to write entry to local database");
        return r18;
    }

    public final boolean zza(zzbf zzbfVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzbfVar.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length > 131072) {
            zzj().zzm().zza("Event is too long for local database. Sending event directly to service");
            return false;
        }
        return zza(0, bArrMarshall);
    }

    public final boolean zza(zzno zznoVar) {
        Parcel parcelObtain = Parcel.obtain();
        zznoVar.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length > 131072) {
            zzj().zzm().zza("User property too long for local database. Sending directly to service");
            return false;
        }
        return zza(1, bArrMarshall);
    }
}
