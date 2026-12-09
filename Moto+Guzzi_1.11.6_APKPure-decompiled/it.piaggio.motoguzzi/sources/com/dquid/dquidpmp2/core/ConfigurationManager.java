package com.dquid.dquidpmp2.core;

import android.content.Context;
import android.content.SharedPreferences;
import com.dquid.dquidpmp2.datastructures.Dbc;
import com.dquid.dquidpmp2.datastructures.JSONStructure;
import com.dquid.dquidpmp2.exception.ConfigurationFileException;
import com.dquid.dquidpmp2.utils.DQPMP2Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ConfigurationManager {
    private static final String JSON_NAME = "configuration.json";
    private static final String TAG = "ConfigurationManager";
    private Dbc mDbc;
    private JSONStructure mJSONStructure;
    private String mJson = readJson();

    ConfigurationManager() {
    }

    public static ConfigurationManager getInstance() {
        return ConfigurationManagerHelper.INSTANCE;
    }

    private String readJson() {
        InputStream resourceAsStream = getClass().getClassLoader().getResourceAsStream("res/raw/configuration.json");
        try {
            byte[] bArr = new byte[resourceAsStream.available()];
            resourceAsStream.read(bArr);
            return new String(bArr);
        } catch (IOException e) {
            DQPMP2Log.error(TAG, e.getMessage(), new Object[0]);
            return null;
        }
    }

    public synchronized boolean saveConfiguration(String str, String str2) {
        JSONObject jSONObjectCreateConfigurationForDbc;
        Boolean boolValueOf;
        try {
            JSONObject jSONObject = new JSONObject(this.mJson);
            jSONObject.remove("objectName");
            jSONObject.remove("serialNumber");
            jSONObject.remove("unitType");
            jSONObject.remove("visibility");
            jSONObject.put("serialNumber", str2);
            jSONObject.put("unitType", 1);
            try {
                JSONStructure jSONStructure = this.mJSONStructure;
                if (jSONStructure != null) {
                    jSONObjectCreateConfigurationForDbc = createConfigurationForJSONStructure(jSONObject, jSONStructure);
                } else {
                    Dbc dbc = this.mDbc;
                    if (dbc != null) {
                        jSONObjectCreateConfigurationForDbc = createConfigurationForDbc(jSONObject, dbc);
                    } else {
                        throw new ConfigurationFileException("ConfigurationManager mDbc and mJSONStructure object is null");
                    }
                }
                try {
                    jSONObjectCreateConfigurationForDbc.put("visibility", "private");
                    jSONObjectCreateConfigurationForDbc.put("objectName", str);
                    String string = jSONObjectCreateConfigurationForDbc.toString();
                    if (string == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(saveToCache("DQObject-" + str2, string));
                    }
                } catch (JSONException e) {
                    DQPMP2Log.error(TAG, e.getMessage(), new Object[0]);
                    return false;
                }
            } catch (ConfigurationFileException e2) {
                DQPMP2Log.error(TAG, e2.getMessage(), new Object[0]);
                return false;
            }
        } catch (JSONException e3) {
            DQPMP2Log.error(TAG, e3.getMessage(), new Object[0]);
            return false;
        }
        return boolValueOf.booleanValue();
    }

    public boolean loadDbc(Dbc dbc) {
        if (dbc == null) {
            return false;
        }
        this.mDbc = dbc;
        return true;
    }

    public void unloadDbc() {
        if (this.mDbc != null) {
            this.mDbc = null;
        }
    }

    public boolean loadJson(JSONStructure jSONStructure) {
        if (jSONStructure == null) {
            return false;
        }
        this.mJSONStructure = jSONStructure;
        return true;
    }

    public void unloadJson() {
        if (this.mJSONStructure != null) {
            this.mJSONStructure = null;
        }
    }

    private JSONObject createConfigurationForDbc(JSONObject jSONObject, Dbc dbc) {
        JSONObject jSONObject2;
        JSONObject jSONObject3 = null;
        if (jSONObject == null || dbc == null) {
            return null;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("objectProperties");
            if (jSONArray == null) {
                return null;
            }
            Iterator<Dbc.CANFrame> it2 = dbc.getFrameList().iterator();
            int i = 13;
            while (it2.hasNext()) {
                Dbc.CANFrame next = it2.next();
                for (Dbc.CANSignal cANSignal : next.getSignals()) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject2 = jSONObject3;
                    try {
                        jSONObject4.put("propertyName", cANSignal.getName());
                        jSONObject4.put("propertyUm", cANSignal.getUnit());
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("type", 0);
                        jSONObject5.put("id", 0);
                        jSONObject5.put("endian", cANSignal.isLittleEndian() ? 1 : 0);
                        jSONObject5.put("messageId", next.getId());
                        jSONObject5.put("startBit", cANSignal.getStartBit());
                        jSONObject5.put("len", cANSignal.getSignalSize());
                        jSONObject5.put("isSigned", cANSignal.isSigned());
                        jSONObject4.put("channel", jSONObject5);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("propertyVisibility", "public");
                        int i2 = i + 1;
                        jSONObject6.put("identifier", i);
                        jSONObject6.put("payloadLen", 2);
                        jSONObject6.put("dataType", 0);
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject7.put("firstOperand", createOperand(0, "initialValue"));
                        jSONObject7.put("operator", 2);
                        jSONObject7.put("secondOperand", createOperand(1, Double.valueOf(cANSignal.getFactor())));
                        jSONObject7.put("resultKey", "a");
                        JSONObject jSONObject8 = new JSONObject();
                        Iterator<Dbc.CANFrame> it3 = it2;
                        jSONObject8.put("firstOperand", createOperand(0, "a"));
                        jSONObject8.put("operator", 0);
                        jSONObject8.put("secondOperand", createOperand(1, Double.valueOf(cANSignal.getOffset())));
                        jSONObject8.put("resultKey", "result");
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(0, jSONObject7);
                        jSONArray2.put(1, jSONObject8);
                        jSONObject6.put("conversionFormulas", jSONArray2);
                        jSONObject4.put("propertyReadConf", jSONObject6);
                        jSONArray.put(jSONObject4);
                        jSONObject3 = jSONObject2;
                        i = i2;
                        it2 = it3;
                    } catch (JSONException e) {
                        e = e;
                    }
                }
            }
            return jSONObject;
        } catch (JSONException e2) {
            e = e2;
            jSONObject2 = jSONObject3;
        }
        DQPMP2Log.error(TAG, e.getMessage(), new Object[0]);
        return jSONObject2;
    }

    private JSONObject createConfigurationForJSONStructure(JSONObject jSONObject, JSONStructure jSONStructure) {
        JSONObject jSONObject2;
        JSONObject jSONObject3 = null;
        if (jSONObject == null || jSONStructure == null) {
            return null;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("objectProperties");
            if (jSONArray == null) {
                return null;
            }
            for (JSONStructure.ObjectProperty objectProperty : jSONStructure.getObjectProperties()) {
                JSONObject jSONObject4 = new JSONObject();
                JSONObject jSONObject5 = new JSONObject();
                jSONObject4.put("propertyUm", objectProperty.getPropertyUm());
                jSONObject4.put("propertyName", objectProperty.getPropertyName());
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("propertyVisibility", objectProperty.getPropertyReadConf().getPropertyVisibility());
                JSONArray jSONArray2 = new JSONArray();
                for (JSONStructure.ObjectProperty.PropertyReadConf.ConversionFormula conversionFormula : objectProperty.getPropertyReadConf().getConversionFormulas()) {
                    JSONObject jSONObject7 = new JSONObject();
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject2 = jSONObject3;
                    try {
                        jSONObject8.put("type", (int) conversionFormula.getFirstOperand().getType());
                        jSONObject8.put("value", conversionFormula.getFirstOperand().getValue());
                        jSONObject7.put("firstOperand", jSONObject8);
                        jSONObject7.put("operator", (int) conversionFormula.getOperator());
                        JSONObject jSONObject9 = new JSONObject();
                        jSONObject9.put("type", (int) conversionFormula.getSecondOperand().getType());
                        jSONObject9.put("value", conversionFormula.getSecondOperand().getValue());
                        jSONObject7.put("secondOperand", jSONObject9);
                        jSONObject7.put("resultKey", conversionFormula.getResultKey());
                        jSONArray2.put(jSONObject7);
                        jSONObject3 = jSONObject2;
                    } catch (JSONException e) {
                        e = e;
                    }
                }
                JSONObject jSONObject10 = jSONObject3;
                jSONObject6.put("conversionFormulas", jSONArray2);
                jSONObject6.put("payloadLen", objectProperty.getPropertyReadConf().getPayloadLen());
                jSONObject6.put("identifier", objectProperty.getPropertyReadConf().getIdentifier());
                jSONObject6.put("dataType", objectProperty.getPropertyReadConf().getDataType());
                jSONObject4.put("propertyReadConf", jSONObject6);
                boolean z = true;
                if (objectProperty.getChannel().getIsSigned() != 1) {
                    z = false;
                }
                jSONObject5.put("endian", (int) objectProperty.getChannel().getEndian());
                jSONObject5.put("type", (int) objectProperty.getChannel().getType());
                jSONObject5.put("id", (int) objectProperty.getChannel().getId());
                jSONObject5.put("len", objectProperty.getChannel().getLen());
                jSONObject5.put("isSigned", z);
                jSONObject5.put("messageId", objectProperty.getChannel().getMessageId());
                jSONObject5.put("startBit", objectProperty.getChannel().getStartBit());
                jSONObject4.put("channel", jSONObject5);
                jSONArray.put(jSONObject4);
                jSONObject3 = jSONObject10;
            }
            return jSONObject;
        } catch (JSONException e2) {
            e = e2;
            jSONObject2 = jSONObject3;
        }
        DQPMP2Log.error(TAG, e.getMessage(), new Object[0]);
        return jSONObject2;
    }

    private JSONObject createOperand(int i, Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i);
        jSONObject.put("value", obj);
        return jSONObject;
    }

    private boolean saveToCache(String str, String str2) {
        Context context = SharedUtils.getInstance().getContext();
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("" + context.getPackageName() + "-DQuidSdk", 0).edit();
        editorEdit.putString(str, str2);
        return editorEdit.commit();
    }

    private static class ConfigurationManagerHelper {
        private static final ConfigurationManager INSTANCE = new ConfigurationManager();

        private ConfigurationManagerHelper() {
        }
    }
}
