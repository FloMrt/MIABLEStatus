package com.dquid.sdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import com.dquid.sdk.utils.DQLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DQObject {
    private static final String TAG = "DQObject";
    boolean connected;
    private String createdBy;
    HashSet<DQUnit> dquidUnits;
    private double lat;
    DQObjectListener listener;
    private double lon;
    private Handler mCallbackHandler;
    private HandlerThread mHandlerThread;
    private String name;
    private String objectId;
    private DQObjectPicture picture;
    private HashMap<String, DQProperty> propertiesByName;
    private DQObjectTimersHandler timers;
    private String visibility;

    public String getCreatedBy() {
        return this.createdBy;
    }

    void setCreatedBy(String str) {
        this.createdBy = str;
    }

    public DQObjectPicture getPicture() {
        return this.picture;
    }

    void setPicture(DQObjectPicture dQObjectPicture) {
        this.picture = dQObjectPicture;
    }

    public String getVisibility() {
        return this.visibility;
    }

    void setVisibility(String str) {
        this.visibility = str;
    }

    public String getName() {
        return this.name;
    }

    void setName(String str) {
        this.name = str;
    }

    public double getLat() {
        return this.lat;
    }

    void setLat(double d) {
        this.lat = d;
    }

    public double getLon() {
        return this.lon;
    }

    void setLon(double d) {
        this.lon = d;
    }

    private DQObject() {
        this.dquidUnits = new HashSet<>();
        this.propertiesByName = new HashMap<>();
        this.connected = false;
        this.lat = 0.0d;
        this.lon = 0.0d;
        HandlerThread handlerThread = new HandlerThread("com.dquid.sdk.core.DQObject.mHandlerThread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mCallbackHandler = new Handler(this.mHandlerThread.getLooper());
        this.timers = new DQObjectTimersHandler(this);
    }

    DQObject(String str) {
        this();
        this.objectId = str;
    }

    public String getObjectId() {
        return this.objectId;
    }

    boolean isReady() {
        return this.name != null;
    }

    synchronized void registerNewProperties(DQUnit dQUnit, List<DQProperty> list) {
        this.dquidUnits.add(dQUnit);
        for (DQProperty dQProperty : list) {
            this.propertiesByName.put(dQProperty.getName(), dQProperty);
        }
    }

    synchronized void removeAllProperties(DQUnit dQUnit) {
        this.dquidUnits.remove(dQUnit);
        this.propertiesByName.clear();
    }

    synchronized void onDQUnitStatusChanged(DQUnit dQUnit) {
        DQLog.i(TAG, "onDQUnitStatusChanged - unit serial: {}", dQUnit.serial);
        Iterator<DQUnit> it2 = this.dquidUnits.iterator();
        while (it2.hasNext()) {
            DQLog.i(TAG, "Object has unit with serial {}", it2.next().serial);
        }
        if (this.dquidUnits.contains(dQUnit)) {
            boolean zIsEveryUnitDisonnected = isEveryUnitDisonnected();
            boolean z = this.connected;
            if (!z && !zIsEveryUnitDisonnected) {
                this.connected = true;
                this.timers.stopConnectTimer();
                connectToAllDQuidUnits();
            } else if (z && zIsEveryUnitDisonnected) {
                this.connected = false;
                this.timers.stopDisconnectTimer();
                disconnectFromAllDQuidUnits();
            } else {
                DQLog.d(TAG, "DQObject already disconnected, onObjectDisconnection() will not be fired", new Object[0]);
            }
        } else {
            DQLog.w(TAG, "DQObject {} ({}) received a notification for a dqUnit ({}) it doesn't own", this.objectId, this.name, dQUnit.serial);
        }
    }

    void onPropertiesReceivedData(final Map<DQProperty, List<DQData>> map) {
        for (DQProperty dQProperty : map.keySet()) {
            DQLog.d(TAG, "Received new values for DQProperty {}:", dQProperty.getName());
            Iterator<DQData> it2 = map.get(dQProperty).iterator();
            while (it2.hasNext()) {
                DQLog.d(TAG, it2.next().getStringValue(), new Object[0]);
            }
        }
        DQManager.MAIN_INSTANCE.onDataReceived(this, map);
        if (this.listener != null) {
            this.mCallbackHandler.post(new Runnable() { // from class: com.dquid.sdk.core.DQObject.1
                @Override // java.lang.Runnable
                public void run() {
                    DQObject.this.listener.onDataReceived(map);
                }
            });
        }
    }

    void onRequestACKed(final DQRequest dQRequest) {
        DQManager.MAIN_INSTANCE.onRequestACKed(this, dQRequest);
        if (this.listener != null) {
            this.mCallbackHandler.post(new Runnable() { // from class: com.dquid.sdk.core.DQObject.2
                @Override // java.lang.Runnable
                public void run() {
                    if (dQRequest.getRequestType() == DQRequestType.WRITE) {
                        DQObject.this.listener.onWriteRequestACKed(((DQWriteRequest) dQRequest).getPropertiesAndDatas());
                    } else {
                        DQObject.this.listener.onCommandRequestACKed(dQRequest.getRequestType(), ((DQCommandRequest) dQRequest).getProperties());
                    }
                }
            });
        }
    }

    void onRequestACKError(final DQRequest dQRequest, final DQError dQError) {
        if (this.listener != null) {
            this.mCallbackHandler.post(new Runnable() { // from class: com.dquid.sdk.core.DQObject.3
                @Override // java.lang.Runnable
                public void run() {
                    if (dQRequest.getRequestType() == DQRequestType.WRITE) {
                        DQObject.this.listener.onWriteRequestACKError(((DQWriteRequest) dQRequest).getPropertiesAndDatas(), dQError);
                    } else {
                        DQObject.this.listener.onCommandRequestACKError(dQRequest.getRequestType(), ((DQCommandRequest) dQRequest).getProperties(), dQError);
                    }
                }
            });
        }
    }

    void onDQUnitError(DQUnit dQUnit, final DQError dQError) {
        if (this.dquidUnits.contains(dQUnit)) {
            if (this.listener != null) {
                this.mCallbackHandler.post(new Runnable() { // from class: com.dquid.sdk.core.DQObject.4
                    @Override // java.lang.Runnable
                    public void run() {
                        DQObject.this.listener.onErrorOccurred(dQError);
                    }
                });
                return;
            }
            return;
        }
        DQLog.w(TAG, "DQObject received an error notification (Error: {}) for a dqUnit () it doesn't own", dQError.description, dQUnit.serial);
    }

    public HashMap<String, DQProperty> getPropertiesByName() {
        return this.propertiesByName;
    }

    public void setListener(DQObjectListener dQObjectListener) {
        this.listener = dQObjectListener;
    }

    public synchronized boolean connect() {
        boolean zConnectToAllDQuidUnits;
        DQLog.d(TAG, "DQObject ({}) calling connect() on all its DQUnits", this.objectId);
        if (isReady()) {
            if (!this.connected) {
                zConnectToAllDQuidUnits = connectToAllDQuidUnits();
            } else {
                DQLog.i(TAG, "DQObject ({}) already connected", this.objectId);
            }
            if (zConnectToAllDQuidUnits && !this.connected) {
                this.timers.startConnectTimer();
            }
        } else {
            DQLog.i(TAG, "DQObject ({}) not ready, cannot call connect()", this.objectId);
        }
        zConnectToAllDQuidUnits = false;
        if (zConnectToAllDQuidUnits) {
            this.timers.startConnectTimer();
        }
        return zConnectToAllDQuidUnits;
    }

    public synchronized boolean disconnect() {
        boolean zDisconnectFromAllDQuidUnits;
        DQLog.d(TAG, "DQObject ({}) calling disconnect() on all its DQUnits", this.objectId);
        if (isReady()) {
            if (this.connected) {
                zDisconnectFromAllDQuidUnits = disconnectFromAllDQuidUnits();
            } else {
                DQLog.i(TAG, "DQObject ({}) already disconnected", this.objectId);
            }
            if (zDisconnectFromAllDQuidUnits && this.connected) {
                this.timers.startDisconnectTimer();
            }
        } else {
            DQLog.i(TAG, "DQObject ({}) not ready, cannot call disconnect()", this.objectId);
        }
        zDisconnectFromAllDQuidUnits = false;
        if (zDisconnectFromAllDQuidUnits) {
            this.timers.startDisconnectTimer();
        }
        return zDisconnectFromAllDQuidUnits;
    }

    public boolean isConnected() {
        return this.connected;
    }

    private DQProperty getReadableDQProperty(String str) {
        if (str == null) {
            DQLog.w(TAG, "Trying to make a read request with null propertyName", new Object[0]);
            return null;
        }
        if (str.length() == 0) {
            DQLog.w(TAG, "Trying to make a read request with empty propertyName", new Object[0]);
            return null;
        }
        DQProperty dQProperty = this.propertiesByName.get(str);
        if (dQProperty == null) {
            DQLog.w(TAG, "DQProperty {} not found", str);
            return null;
        }
        if (dQProperty.isReadable()) {
            return dQProperty;
        }
        DQLog.w(TAG, "Cannot read DQProperty {}: it is not readable", str);
        return null;
    }

    private Map<DQUnit, Collection<DQProperty>> getUnitsToPropertiesMap(Collection<String> collection) {
        if (collection == null) {
            DQLog.w(TAG, "Trying to make a multiple read request with null propertiesNames", new Object[0]);
            return null;
        }
        if (collection.size() == 0) {
            DQLog.w(TAG, "Trying to make a multiple read request with empty propertiesNames", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> it2 = collection.iterator();
        while (it2.hasNext()) {
            DQProperty dQProperty = getPropertiesByName().get(it2.next());
            if (dQProperty == null) {
                return null;
            }
            if (!map.containsKey(dQProperty.getDquidUnit())) {
                map.put(dQProperty.getDquidUnit(), new ArrayList());
            }
            ((Collection) map.get(dQProperty.getDquidUnit())).add(dQProperty);
        }
        return map;
    }

    public boolean read(String str, boolean z) {
        DQProperty readableDQProperty = getReadableDQProperty(str);
        if (readableDQProperty == null) {
            return false;
        }
        return readableDQProperty.getDquidUnit().driverModule.readProperty(readableDQProperty.getDquidUnit(), readableDQProperty, z);
    }

    public boolean readProperties(Collection<String> collection, boolean z) {
        Map<DQUnit, Collection<DQProperty>> unitsToPropertiesMap = getUnitsToPropertiesMap(collection);
        boolean properties = false;
        if (unitsToPropertiesMap == null) {
            return false;
        }
        for (DQUnit dQUnit : unitsToPropertiesMap.keySet()) {
            properties |= dQUnit.driverModule.readProperties(dQUnit, unitsToPropertiesMap.get(dQUnit), z);
        }
        return properties;
    }

    public boolean subscribe(String str, boolean z) {
        DQProperty readableDQProperty = getReadableDQProperty(str);
        if (readableDQProperty == null) {
            return false;
        }
        return readableDQProperty.getDquidUnit().driverModule.subscribeToProperty(readableDQProperty.getDquidUnit(), readableDQProperty, z);
    }

    public boolean subscribeToProperties(Collection<String> collection, boolean z) {
        Map<DQUnit, Collection<DQProperty>> unitsToPropertiesMap = getUnitsToPropertiesMap(collection);
        boolean zSubscribeToProperties = false;
        if (unitsToPropertiesMap == null) {
            return false;
        }
        for (DQUnit dQUnit : unitsToPropertiesMap.keySet()) {
            zSubscribeToProperties |= dQUnit.driverModule.subscribeToProperties(dQUnit, unitsToPropertiesMap.get(dQUnit), z);
        }
        return zSubscribeToProperties;
    }

    public boolean unsubscribe(String str, boolean z) {
        DQProperty readableDQProperty = getReadableDQProperty(str);
        if (readableDQProperty == null) {
            return false;
        }
        return readableDQProperty.getDquidUnit().driverModule.unsubscribeFromProperty(readableDQProperty.getDquidUnit(), readableDQProperty, z);
    }

    public boolean unsubscribeFromProperties(Collection<String> collection, boolean z) {
        Map<DQUnit, Collection<DQProperty>> unitsToPropertiesMap = getUnitsToPropertiesMap(collection);
        boolean zUnsubscribeFromProperties = false;
        if (unitsToPropertiesMap == null) {
            return false;
        }
        for (DQUnit dQUnit : unitsToPropertiesMap.keySet()) {
            zUnsubscribeFromProperties |= dQUnit.driverModule.unsubscribeFromProperties(dQUnit, unitsToPropertiesMap.get(dQUnit), z);
        }
        return zUnsubscribeFromProperties;
    }

    public boolean fastSubscribeToProperties(Collection<String> collection, int i, boolean z) {
        Map<DQUnit, Collection<DQProperty>> unitsToPropertiesMap = getUnitsToPropertiesMap(collection);
        boolean zFastSubscribeToProperties = false;
        if (unitsToPropertiesMap == null) {
            return false;
        }
        for (DQUnit dQUnit : unitsToPropertiesMap.keySet()) {
            zFastSubscribeToProperties |= dQUnit.driverModule.fastSubscribeToProperties(dQUnit, unitsToPropertiesMap.get(dQUnit), i, z);
        }
        return zFastSubscribeToProperties;
    }

    public boolean fastUnsubscribeFromProperties(Collection<String> collection, boolean z) {
        Map<DQUnit, Collection<DQProperty>> unitsToPropertiesMap = getUnitsToPropertiesMap(collection);
        boolean zFastUnsubscribeFromProperties = false;
        if (unitsToPropertiesMap == null) {
            return false;
        }
        for (DQUnit dQUnit : unitsToPropertiesMap.keySet()) {
            zFastUnsubscribeFromProperties |= dQUnit.driverModule.fastUnsubscribeFromProperties(dQUnit, unitsToPropertiesMap.get(dQUnit), z);
        }
        return zFastUnsubscribeFromProperties;
    }

    public boolean write(DQData dQData, String str, boolean z) {
        if (dQData == null) {
            DQLog.w(TAG, "Cannot write a null DQData", new Object[0]);
            return false;
        }
        if (str == null || str.length() == 0) {
            DQLog.e(TAG, "Trying to writo to null or empty property: {}", str);
            return false;
        }
        DQProperty dQProperty = this.propertiesByName.get(str);
        if (dQProperty == null) {
            DQLog.w(TAG, "DQProperty {} not found", str);
            return false;
        }
        if (!dQProperty.isWritable()) {
            DQLog.w(TAG, "Cannot write on DQProperty {}: it is not writable", str);
            return false;
        }
        return dQProperty.getDquidUnit().driverModule.writeToProperty(dQProperty, dQData, z);
    }

    public boolean writeToProperties(Map<String, DQData> map, boolean z) {
        boolean zWriteToProperty = false;
        if (map == null) {
            DQLog.w(TAG, "Cannot write a null set of properties", new Object[0]);
            return false;
        }
        Map<DQUnit, Collection<DQProperty>> unitsToPropertiesMap = getUnitsToPropertiesMap(map.keySet());
        for (DQUnit dQUnit : unitsToPropertiesMap.keySet()) {
            for (DQProperty dQProperty : unitsToPropertiesMap.get(dQUnit)) {
                zWriteToProperty |= dQUnit.driverModule.writeToProperty(dQProperty, map.get(dQProperty.getName()), z);
            }
        }
        return zWriteToProperty;
    }

    public boolean equals(Object obj) {
        return (obj instanceof DQObject) && ((DQObject) obj).name.equals(this.name);
    }

    private boolean isEveryUnitConnected() {
        Iterator<DQUnit> it2 = this.dquidUnits.iterator();
        while (it2.hasNext()) {
            if (!it2.next().connected) {
                return false;
            }
        }
        return true;
    }

    private boolean isEveryUnitDisonnected() {
        Iterator<DQUnit> it2 = this.dquidUnits.iterator();
        while (it2.hasNext()) {
            if (it2.next().connected) {
                return false;
            }
        }
        return true;
    }

    private Boolean connectToUnit(DQUnit dQUnit) {
        if (dQUnit != null && !dQUnit.connected) {
            dQUnit.connect();
            return true;
        }
        return false;
    }

    private Boolean disconnectFromUnit(DQUnit dQUnit) {
        if (dQUnit != null && dQUnit.connected) {
            dQUnit.disconnect();
            return true;
        }
        return false;
    }

    private boolean connectToAllDQuidUnits() {
        for (DQUnit dQUnit : this.dquidUnits) {
            if (dQUnit == null) {
                DQLog.wtf(TAG, "DQObject (Name: {}, id:{}) has a reference to a null DQUnit!", this.name, this.objectId);
            } else if (!dQUnit.connect()) {
                DQLog.w(TAG, "Connect request to unit {} failed", dQUnit.serial);
            }
        }
        return true;
    }

    private boolean disconnectFromAllDQuidUnits() {
        for (DQUnit dQUnit : this.dquidUnits) {
            if (dQUnit == null) {
                DQLog.wtf(TAG, "DQObject (Name: {}, id:{}) has a reference to a null DQUnit!", this.name, this.objectId);
            } else if (!dQUnit.disconnect()) {
                DQLog.w(TAG, "Disconnect request to unit {} failed", dQUnit.serial);
            }
        }
        return true;
    }
}
