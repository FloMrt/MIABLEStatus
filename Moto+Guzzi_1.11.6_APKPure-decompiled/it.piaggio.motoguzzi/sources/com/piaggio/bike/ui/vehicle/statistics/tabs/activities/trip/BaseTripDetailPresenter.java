package com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip;

import android.util.Log;
import com.facebook.appevents.AppEventsConstants;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.PercentageUnit;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseTripDetailPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0017H\u0004J\u0006\u0010\u0018\u001a\u00020\u0015J,\u0010\u0019\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0012J\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001a\u001a\u00020\u0010J\u0006\u0010\u001e\u001a\u00020\u0015J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u0010H\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007RB\u0010\u000e\u001a6\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00110\u000fj\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011`\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/BaseTripDetailPresenter;", "", "<init>", "()V", "digits3Format", "Ljava/text/DecimalFormat;", "getDigits3Format", "()Ljava/text/DecimalFormat;", "digits2Format", "getDigits2Format", "digits1Format", "getDigits1Format", "digits0Format", "getDigits0Format", "zoomLevels", "Ljava/util/HashMap;", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailFragment$ChartType;", "Lkotlin/Pair;", "", "Lkotlin/collections/HashMap;", "initZoomLevels", "", "chartTypeList", "", "printZoomLevels", "saveZoomLevels", "chartType", "scaleX", "scaleY", "getZoomLevels", "resetZoomLevels", "getYUnitLegend", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseTripDetailPresenter {
    private HashMap<TripDetailFragment.ChartType, Pair<Float, Float>> zoomLevels;
    private final DecimalFormat digits3Format = new DecimalFormat("0.000");
    private final DecimalFormat digits2Format = new DecimalFormat("0.00");
    private final DecimalFormat digits1Format = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
    private final DecimalFormat digits0Format = new DecimalFormat(AppEventsConstants.EVENT_PARAM_VALUE_NO);

    /* JADX INFO: compiled from: BaseTripDetailPresenter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripDetailFragment.ChartType.values().length];
            try {
                iArr[TripDetailFragment.ChartType.DISTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripDetailFragment.ChartType.SPEED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripDetailFragment.ChartType.ENERGY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TripDetailFragment.ChartType.RPM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TripDetailFragment.ChartType.RECOVERED_ENERGY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TripDetailFragment.ChartType.INSTANT_FUEL_CONS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TripDetailFragment.ChartType.INSTANT_ENERGY_CONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TripDetailFragment.ChartType.AVG_FUEL_CONS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[TripDetailFragment.ChartType.AVG_ENERGY_CONS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[TripDetailFragment.ChartType.ALTITUDE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[TripDetailFragment.ChartType.GAS_OPENING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[TripDetailFragment.ChartType.ACCELERATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[TripDetailFragment.ChartType.CURRENT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[TripDetailFragment.ChartType.TRACTION_STATUS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[TripDetailFragment.ChartType.SOC.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[TripDetailFragment.ChartType.GEAR.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[TripDetailFragment.ChartType.ENGINE_TEMP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[TripDetailFragment.ChartType.WHEEL_SLIP.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[TripDetailFragment.ChartType.BRAKE_LEVEL.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[TripDetailFragment.ChartType.MODE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[TripDetailFragment.ChartType.POWER.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[TripDetailFragment.ChartType.GG.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[TripDetailFragment.ChartType.BRAKE_PRESSURE_FRONT.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[TripDetailFragment.ChartType.AIR_TEMP.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[TripDetailFragment.ChartType.ROLL.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[TripDetailFragment.ChartType.TRACTION_LEVEL.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    protected final DecimalFormat getDigits3Format() {
        return this.digits3Format;
    }

    protected final DecimalFormat getDigits2Format() {
        return this.digits2Format;
    }

    protected final DecimalFormat getDigits1Format() {
        return this.digits1Format;
    }

    protected final DecimalFormat getDigits0Format() {
        return this.digits0Format;
    }

    protected final void initZoomLevels(List<? extends TripDetailFragment.ChartType> chartTypeList) {
        Intrinsics.checkNotNullParameter(chartTypeList, "chartTypeList");
        this.zoomLevels = new HashMap<>();
        for (TripDetailFragment.ChartType chartType : chartTypeList) {
            HashMap<TripDetailFragment.ChartType, Pair<Float, Float>> map = this.zoomLevels;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("zoomLevels");
                map = null;
            }
            map.put(chartType, new Pair<>(Float.valueOf(1.0f), Float.valueOf(1.0f)));
        }
    }

    public final void printZoomLevels() {
        HashMap<TripDetailFragment.ChartType, Pair<Float, Float>> map = this.zoomLevels;
        HashMap<TripDetailFragment.ChartType, Pair<Float, Float>> map2 = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomLevels");
            map = null;
        }
        Log.d("ZOOMLEVEL", "size: " + map.size());
        HashMap<TripDetailFragment.ChartType, Pair<Float, Float>> map3 = this.zoomLevels;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomLevels");
        } else {
            map2 = map3;
        }
        for (Map.Entry<TripDetailFragment.ChartType, Pair<Float, Float>> entry : map2.entrySet()) {
            Log.d("ZOOMLEVEL", entry.getKey() + " = " + entry.getValue());
        }
        Log.d("ZOOMLEVEL", "********");
    }

    public final void saveZoomLevels(List<? extends TripDetailFragment.ChartType> chartTypeList, TripDetailFragment.ChartType chartType, float scaleX, float scaleY) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(chartTypeList, "chartTypeList");
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        for (TripDetailFragment.ChartType chartType2 : chartTypeList) {
            HashMap<TripDetailFragment.ChartType, Pair<Float, Float>> map = this.zoomLevels;
            HashMap<TripDetailFragment.ChartType, Pair<Float, Float>> map2 = null;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("zoomLevels");
                map = null;
            }
            HashMap<TripDetailFragment.ChartType, Pair<Float, Float>> map3 = map;
            Float fValueOf = Float.valueOf(scaleX);
            if (chartType2 == chartType) {
                fFloatValue = scaleY;
            } else {
                HashMap<TripDetailFragment.ChartType, Pair<Float, Float>> map4 = this.zoomLevels;
                if (map4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("zoomLevels");
                } else {
                    map2 = map4;
                }
                Pair<Float, Float> pair = map2.get(chartType2);
                fFloatValue = pair != null ? pair.getSecond().floatValue() : 1.0f;
            }
            map3.put(chartType2, new Pair<>(fValueOf, Float.valueOf(fFloatValue)));
        }
    }

    public final Pair<Float, Float> getZoomLevels(TripDetailFragment.ChartType chartType) {
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        HashMap<TripDetailFragment.ChartType, Pair<Float, Float>> map = this.zoomLevels;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomLevels");
            map = null;
        }
        Pair<Float, Float> pair = map.get(chartType);
        return pair == null ? new Pair<>(Float.valueOf(1.0f), Float.valueOf(1.0f)) : pair;
    }

    public final void resetZoomLevels() {
        HashMap<TripDetailFragment.ChartType, Pair<Float, Float>> map = this.zoomLevels;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomLevels");
            map = null;
        }
        map.clear();
    }

    protected final String getYUnitLegend(TripDetailFragment.ChartType chartType) {
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        switch (WhenMappings.$EnumSwitchMapping$0[chartType.ordinal()]) {
            case 1:
                return DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol();
            case 2:
                return DataManager.INSTANCE.getVehicleDataManager().getSpeedUnit().getSymbol();
            case 3:
                return "Wh";
            case 4:
                return "RPM";
            case 5:
                return "kW";
            case 6:
                return DataManager.INSTANCE.getVehicleDataManager().getFuelConsumptionUnit().getSymbol();
            case 7:
                return DataManager.INSTANCE.getVehicleDataManager().getEnergyConsumptionUnit().getSymbol();
            case 8:
                return DataManager.INSTANCE.getVehicleDataManager().getFuelConsumptionUnit().getSymbol();
            case 9:
                return DataManager.INSTANCE.getVehicleDataManager().getEnergyConsumptionUnit().getSymbol();
            case 10:
                return DataManager.INSTANCE.getVehicleDataManager().getAltitudeUnit().getSymbol();
            case 11:
                return PercentageUnit.METRIC.getSymbol();
            case 12:
                return "g";
            case 13:
                return "A";
            case 14:
                return "";
            case 15:
                return PercentageUnit.METRIC.getSymbol();
            case 16:
                return "";
            case 17:
                return DataManager.INSTANCE.getVehicleDataManager().getTemperatureUnit().getSymbol();
            case 18:
            case 19:
            case 20:
                return "";
            case 21:
                return "kW";
            case 22:
                return "g";
            case 23:
                return "";
            case 24:
                return DataManager.INSTANCE.getVehicleDataManager().getTemperatureUnit().getSymbol();
            case 25:
            case 26:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
