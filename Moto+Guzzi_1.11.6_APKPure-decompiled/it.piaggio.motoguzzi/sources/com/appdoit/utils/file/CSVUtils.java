package com.appdoit.utils.file;

import android.text.TextUtils;
import android.util.Log;
import com.facebook.share.internal.ShareInternalUtility;
import com.piaggio.bike.data.backupdata.BackupDataManagerImpl;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CSVUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u0004\u001a\u00020\u000526\u0010\u0006\u001a2\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t0\u0007j\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t`\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ(\u0010\f\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\"\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u000fJZ\u0010\r\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2B\u0010\u000e\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00050\u0013¨\u0006\u0019"}, d2 = {"Lcom/appdoit/utils/file/CSVUtils;", "", "<init>", "()V", "appendDataToCSVFile", "", "list", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", ShareInternalUtility.STAGING_PARAM, "Ljava/io/File;", "createCSVFileWithHeader", "readCSVFile", "f", "Lkotlin/Function1;", "inputStream", "Ljava/io/InputStream;", "delimiter", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", BackupDataManagerImpl.KEY_HEADER, "data", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CSVUtils {
    public static final CSVUtils INSTANCE = new CSVUtils();

    private CSVUtils() {
    }

    public final void appendDataToCSVFile(ArrayList<ArrayList<String>> list, File file) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (file == null) {
            return;
        }
        try {
            Writer outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file, true), Charsets.UTF_8);
            BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
            try {
                BufferedWriter bufferedWriter2 = bufferedWriter;
                Iterator<ArrayList<String>> it2 = list.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    ArrayList<String> next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    bufferedWriter2.append((CharSequence) TextUtils.join(";", next)).append('\n');
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedWriter, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedWriter, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.e("CVSUtils", "Append data to csv file error!", e);
        }
    }

    public final void createCSVFileWithHeader(ArrayList<String> list, File file) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (file == null) {
            return;
        }
        try {
            Writer outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), Charsets.UTF_8);
            BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
            try {
                bufferedWriter.append((CharSequence) TextUtils.join(";", list)).append('\n');
                CloseableKt.closeFinally(bufferedWriter, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedWriter, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.e("CVSUtils", "Create CSV File With Header error!", e);
        }
    }

    public final void readCSVFile(File file, Function1<? super String, Unit> f) {
        String line;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(f, "f");
        try {
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader bufferedReader2 = bufferedReader;
                do {
                    line = bufferedReader2.readLine();
                    if (line != null) {
                        f.invoke(line);
                    } else {
                        line = null;
                    }
                } while (line != null);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.e("CVSUtils", "Read CSV File error!", e);
        }
    }

    public final void readCSVFile(InputStream inputStream, String delimiter, Function2<? super List<String>, ? super List<String>, Unit> f) {
        List listSplit$default;
        String line;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(f, "f");
        try {
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader bufferedReader2 = bufferedReader;
                String line2 = bufferedReader2.readLine();
                if (line2 != null && (listSplit$default = StringsKt.split$default((CharSequence) line2, new String[]{delimiter}, false, 0, 6, (Object) null)) != null) {
                    do {
                        line = bufferedReader2.readLine();
                        if (line != null) {
                            f.invoke(listSplit$default, StringsKt.split$default((CharSequence) line, new String[]{delimiter}, false, 0, 6, (Object) null));
                        } else {
                            line = null;
                        }
                    } while (line != null);
                    Unit unit = Unit.INSTANCE;
                }
                CloseableKt.closeFinally(bufferedReader, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.e("CVSUtils", "Read CSV File error!", e);
        }
    }
}
