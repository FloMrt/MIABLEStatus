package com.dquid.sdk.core;

import android.util.Pair;
import android.util.SparseArray;
import com.dquid.sdk.utils.ByteUtils;
import com.dquid.sdk.utils.DQLog;
import com.dquid.sdk.utils.FormulaParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class DQV2DataTranslator {
    private static final String TAG = "DQV2DataTranslator";
    private ArrayList<FastStructuredReqMessage.FastReplyStructure> mStructuredConfiguration;
    private DQUnit mUnit;

    DQV2DataTranslator(DQUnit dQUnit) {
        this.mUnit = dQUnit;
    }

    void setFastStructuredMessageConfiguration(ArrayList<FastStructuredReqMessage.FastReplyStructure> arrayList) {
        this.mStructuredConfiguration = arrayList;
    }

    Pair<Integer, byte[]> getData(DQData dQData, DQProperty dQProperty) {
        byte[] bArrCopyOf;
        if (dQData == null || dQProperty == null) {
            DQLog.e(2, TAG, "getData error", new Object[0]);
            return null;
        }
        if (!dQProperty.isAvailable()) {
            DQLog.i(2, TAG, "DQProperty {} not available", dQProperty.getName());
            return null;
        }
        DQuidPropertyConfiguration writePropConf = ((DQuidProperty) dQProperty).getWritePropConf();
        if (!dQProperty.isWritable() || writePropConf == null) {
            DQLog.w(2, TAG, "Trying to write a non-writable DQProperty: {}", dQProperty.getName());
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] rawValue = dQData.getRawValue();
        if (rawValue == null || rawValue.length == 0) {
            DQLog.w(2, TAG, "Unable to get raw data from DQData", new Object[0]);
            return null;
        }
        if (writePropConf.payloadLength > 0) {
            int i = AnonymousClass1.$SwitchMap$com$dquid$sdk$core$DQDataType[writePropConf.dataType.ordinal()];
            if (i == 1) {
                bArrCopyOf = new byte[writePropConf.payloadLength];
                Arrays.fill(bArrCopyOf, rawValue[0]);
            } else if (i == 2) {
                bArrCopyOf = Arrays.copyOf(rawValue, writePropConf.payloadLength);
            } else {
                int length = rawValue.length - writePropConf.payloadLength;
                if (length > 0) {
                    bArrCopyOf = new byte[writePropConf.payloadLength];
                    System.arraycopy(rawValue, length, bArrCopyOf, 0, writePropConf.payloadLength);
                } else {
                    bArrCopyOf = new byte[rawValue.length];
                    System.arraycopy(rawValue, 0, bArrCopyOf, 0, rawValue.length);
                }
            }
            try {
                byteArrayOutputStream.write(bArrCopyOf);
            } catch (IOException e) {
                DQLog.e(2, TAG, e.getMessage(), new Object[0]);
                return null;
            }
        } else {
            try {
                byteArrayOutputStream.write(rawValue);
            } catch (IOException e2) {
                DQLog.e(2, TAG, e2.getMessage(), new Object[0]);
                return null;
            }
        }
        return new Pair<>(Integer.valueOf(writePropConf.identifier), byteArrayOutputStream.toByteArray());
    }

    /* JADX INFO: renamed from: com.dquid.sdk.core.DQV2DataTranslator$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dquid$sdk$core$DQDataType;

        static {
            int[] iArr = new int[DQDataType.values().length];
            $SwitchMap$com$dquid$sdk$core$DQDataType = iArr;
            try {
                iArr[DQDataType.DQ_BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$DQDataType[DQDataType.DQ_STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$DQDataType[DQDataType.DQ_NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    HashMap<DQuidProperty, List<DQData>> getDQData(List<byte[]> list, int i) {
        DQData dQData;
        if (list == null) {
            DQLog.wtf(TAG, "parseReceivedIDs() called with null datas", new Object[0]);
            return null;
        }
        if (this.mUnit == null) {
            DQLog.wtf(TAG, "getDQData() called with null DQUnit", new Object[0]);
            return null;
        }
        if (SharedObjects.MAIN_INSTANCE.getDQObjectFromId(this.mUnit.objectId) == null) {
            DQLog.wtf(TAG, "Cannot find a DQObject for the passed DQUnit {}", this.mUnit.toString());
            return null;
        }
        HashMap<DQuidProperty, List<DQData>> map = new HashMap<>();
        Iterator<byte[]> it2 = list.iterator();
        while (it2.hasNext()) {
            byte[] next = it2.next();
            DQuidProperty dQuidPropertyForReadIdentifier = DQuidProperty.getDQuidPropertyForReadIdentifier(this.mUnit, (short) i);
            if (dQuidPropertyForReadIdentifier == null) {
                DQLog.e(TAG, "Cannot find a DQuidProperty with read identifier {}", Integer.valueOf(i));
            } else if (!dQuidPropertyForReadIdentifier.isReadable()) {
                DQLog.e(TAG, "DQuidProperty {} is not readable! {}", dQuidPropertyForReadIdentifier.getName(), Integer.valueOf(i));
            } else {
                DQuidPropertyConfiguration readPropConf = dQuidPropertyForReadIdentifier.getReadPropConf();
                if (readPropConf == null) {
                    DQLog.e(TAG, "Why the hell a readable DQuidProperty doesn't contain a readPropConf???", new Object[0]);
                } else {
                    if (readPropConf.payloadLength != 0 && readPropConf.payloadLength != next.length && readPropConf.payloadLength <= next.length) {
                        DQLog.i(TAG, "taking the less significant {} bytes", Integer.valueOf(readPropConf.payloadLength));
                        next = ByteUtils.getLastBytes(next, readPropConf.payloadLength);
                    }
                    if (AnonymousClass1.$SwitchMap$com$dquid$sdk$core$DQDataType[dQuidPropertyForReadIdentifier.getReadDataType().ordinal()] == 3) {
                        dQData = new DQData(((Double) FormulaParser.compute(readPropConf.conversionFormula, DQData.longForRaw(next))).doubleValue());
                    } else {
                        dQData = new DQData(next);
                    }
                    if (map.get(dQuidPropertyForReadIdentifier) == null) {
                        map.put(dQuidPropertyForReadIdentifier, new ArrayList());
                    }
                    map.get(dQuidPropertyForReadIdentifier).add(dQData);
                }
            }
        }
        return map;
    }

    private HashMap<DQuidProperty, List<DQData>> getFastDQData(SparseArray<byte[]> sparseArray) {
        long jLongForRaw;
        String str;
        long jPow;
        DQData dQData;
        int i = 0;
        String str2 = TAG;
        if (sparseArray == null) {
            DQLog.wtf(TAG, "parseReceivedIDs() called with null datas", new Object[0]);
            return null;
        }
        if (this.mUnit == null) {
            DQLog.wtf(TAG, "getDQData() called with null DQUnit", new Object[0]);
            return null;
        }
        if (SharedObjects.MAIN_INSTANCE.getDQObjectFromId(this.mUnit.objectId) == null) {
            DQLog.wtf(TAG, "Cannot find a DQObject for the passed DQUnit {}", this.mUnit.toString());
            return null;
        }
        HashMap<DQuidProperty, List<DQData>> map = new HashMap<>();
        int i2 = 0;
        while (i2 < sparseArray.size()) {
            int iKeyAt = sparseArray.keyAt(i2);
            byte[] lastBytes = sparseArray.get(iKeyAt);
            DQuidProperty dQuidPropertyForReadIdentifier = DQuidProperty.getDQuidPropertyForReadIdentifier(this.mUnit, (short) iKeyAt);
            if (dQuidPropertyForReadIdentifier == null) {
                DQLog.e(str2, "Cannot find a DQuidProperty with read identifier {}", Integer.valueOf(iKeyAt));
            } else if (!dQuidPropertyForReadIdentifier.isReadable()) {
                DQLog.e(str2, "DQuidProperty {} is not readable! {}", dQuidPropertyForReadIdentifier.getName(), Integer.valueOf(iKeyAt));
            } else {
                DQuidPropertyConfiguration readPropConf = dQuidPropertyForReadIdentifier.getReadPropConf();
                if (readPropConf == null) {
                    DQLog.e(str2, "Why the hell a readable DQuidProperty doesn't contain a readPropConf???", new Object[i]);
                } else {
                    if (readPropConf.payloadLength != 0 && readPropConf.payloadLength != lastBytes.length && readPropConf.payloadLength <= lastBytes.length) {
                        DQLog.i(str2, "taking the less significant {} bytes", Integer.valueOf(readPropConf.payloadLength));
                        lastBytes = ByteUtils.getLastBytes(lastBytes, readPropConf.payloadLength);
                    }
                    if (AnonymousClass1.$SwitchMap$com$dquid$sdk$core$DQDataType[dQuidPropertyForReadIdentifier.getReadDataType().ordinal()] == 3) {
                        JSONObject jSONObject = dQuidPropertyForReadIdentifier.getChannelProperty().configuration;
                        long jLongForRaw2 = 0;
                        try {
                            if (jSONObject.getInt("endian") == 0) {
                                jLongForRaw = DQData.longForRaw(lastBytes);
                                try {
                                    jLongForRaw2 = DQData.longForRaw(lastBytes);
                                } catch (JSONException e) {
                                    e = e;
                                    e.printStackTrace();
                                }
                            } else {
                                jLongForRaw = DQData.longForRaw(ByteUtils.reverseBytes(lastBytes));
                                jLongForRaw2 = jLongForRaw;
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            jLongForRaw = 0;
                        }
                        try {
                            if (jSONObject.getInt("type") == 0 && jSONObject.getBoolean("isSigned")) {
                                str = str2;
                                double d = jLongForRaw2;
                                long j = jLongForRaw2;
                                double d2 = jSONObject.getInt("len");
                                jPow = jLongForRaw;
                                try {
                                    if (d > (Math.pow(2.0d, d2) / 2.0d) - 1.0d) {
                                        jPow = j - ((long) Math.pow(2.0d, d2));
                                    }
                                } catch (JSONException e3) {
                                    e = e3;
                                    e.printStackTrace();
                                }
                            } else {
                                str = str2;
                                jPow = jLongForRaw;
                            }
                        } catch (JSONException e4) {
                            e = e4;
                            str = str2;
                            jPow = jLongForRaw;
                        }
                        dQData = new DQData(((Double) FormulaParser.compute(readPropConf.conversionFormula, jPow)).doubleValue());
                    } else {
                        dQData = new DQData(lastBytes);
                        str = str2;
                    }
                    if (map.get(dQuidPropertyForReadIdentifier) == null) {
                        map.put(dQuidPropertyForReadIdentifier, new ArrayList());
                    }
                    map.get(dQuidPropertyForReadIdentifier).add(dQData);
                }
                i2++;
                str2 = str;
                i = 0;
            }
            str = str2;
            i2++;
            str2 = str;
            i = 0;
        }
        return map;
    }

    HashMap<DQuidProperty, List<DQData>> translateFastStructuredMessageData(byte[] bArr) {
        if (bArr == null || this.mStructuredConfiguration == null) {
            return null;
        }
        SparseArray<byte[]> sparseArray = new SparseArray<>();
        int iIntValue = 1;
        for (FastStructuredReqMessage.FastReplyStructure fastReplyStructure : this.mStructuredConfiguration) {
            sparseArray.put(fastReplyStructure.identifier.intValue(), Arrays.copyOfRange(bArr, iIntValue, fastReplyStructure.length.intValue() + iIntValue));
            iIntValue += fastReplyStructure.length.intValue();
        }
        return getFastDQData(sparseArray);
    }
}
