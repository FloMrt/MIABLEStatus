package it.dtales.aprilia.navigator.routing;

import android.os.CountDownTimer;
import android.util.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.routing.DynamicSpeedInfo;
import com.here.sdk.routing.Route;
import com.here.sdk.routing.Section;
import com.here.sdk.routing.Span;
import com.onesignal.common.modeling.ModelChangeTags;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import it.dtales.aprilia.navigator.NavigatorMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTimeConstants;
import timber.log.Timber;

/* JADX INFO: compiled from: SmartRangeManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\u0018\u0000 t2\u00020\u0001:\u0005rstuvB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020LJ\u000e\u0010R\u001a\u00020P2\u0006\u0010Q\u001a\u00020LJ\u0006\u0010S\u001a\u00020PJ\u000e\u0010T\u001a\u00020P2\u0006\u0010U\u001a\u00020VJ\u000e\u0010W\u001a\u00020P2\u0006\u0010X\u001a\u00020\fJ\u000e\u0010Y\u001a\u00020P2\u0006\u0010Z\u001a\u00020\fJ\u000e\u0010[\u001a\u00020P2\u0006\u0010U\u001a\u00020VJ\u0006\u0010\\\u001a\u00020\fJ\u0010\u0010]\u001a\u00020P2\u0006\u0010U\u001a\u00020VH\u0002J\u0018\u0010^\u001a\u00020P2\u0006\u0010U\u001a\u00020V2\u0006\u0010_\u001a\u000204H\u0002J\b\u0010`\u001a\u00020PH\u0002J\b\u0010a\u001a\u00020PH\u0002J\b\u0010b\u001a\u00020\fH\u0002J \u0010c\u001a\u00020\f2\u0006\u0010d\u001a\u00020\f2\u0006\u0010e\u001a\u00020\u00182\u0006\u0010f\u001a\u00020\u0015H\u0002JX\u0010g\u001a\u00020\u00182\u0006\u0010d\u001a\u00020\f2\u0016\u0010e\u001a\u0012\u0012\u0004\u0012\u00020\f0\"j\b\u0012\u0004\u0012\u00020\f`#2\u0016\u0010h\u001a\u0012\u0012\u0004\u0012\u00020\f0\"j\b\u0012\u0004\u0012\u00020\f`#2\u0016\u0010f\u001a\u0012\u0012\u0004\u0012\u00020\f0\"j\b\u0012\u0004\u0012\u00020\f`#H\u0002J\u0006\u0010i\u001a\u00020PJ\u0006\u0010j\u001a\u00020PJ\u0006\u0010k\u001a\u00020PJ\b\u0010l\u001a\u00020PH\u0002J\b\u0010m\u001a\u00020PH\u0002J\b\u0010n\u001a\u00020PH\u0002J\u000e\u0010o\u001a\u00020P2\u0006\u0010p\u001a\u00020\u0007J\u0006\u0010q\u001a\u00020PR\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\n \u0012*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\f0\"j\b\u0012\u0004\u0012\u00020\f`#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\f0\"j\b\u0012\u0004\u0012\u00020\f`#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R*\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\f0\"j\b\u0012\u0004\u0012\u00020\f`#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\u001a\u0010.\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010\u0010R\u000e\u00101\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00103\u001a\u0012\u0012\u0004\u0012\u0002040\"j\b\u0012\u0004\u0012\u000204`#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00105\u001a\u0012\u0012\u0004\u0012\u0002060\"j\b\u0012\u0004\u0012\u000206`#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00107\u001a\u0012\u0012\u0004\u0012\u00020\f0\"j\b\u0012\u0004\u0012\u00020\f`#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00108\u001a\u0012\u0012\u0004\u0012\u00020\f0\"j\b\u0012\u0004\u0012\u00020\f`#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00109\u001a\u0012\u0012\u0004\u0012\u00020\f0\"j\b\u0012\u0004\u0012\u00020\f`#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010I\u001a\u00020H2\u0006\u0010\u0006\u001a\u00020H@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR*\u0010K\u001a\u0012\u0012\u0004\u0012\u00020L0\"j\b\u0012\u0004\u0012\u00020L`#X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010%\"\u0004\bN\u0010'¨\u0006w"}, d2 = {"Lit/dtales/aprilia/navigator/routing/SmartRangeManager;", "", "forVehicle", "", "<init>", "(Ljava/lang/String;)V", "value", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "drivingMode", "getDrivingMode", "()Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "remainingRangeKm", "", "getRemainingRangeKm", "()D", "setRemainingRangeKm", "(D)V", "TAG", "kotlin.jvm.PlatformType", "vehicleId", "speedArray", "", "speedArrayElectric", "efficiencyArray", "", "efficiencyArrayElectric", "rangeParamArray", "rangeParamArrayElectric", "aeroCoeff", "frictionCoeff", "mass", "baseCons", "thresholdSpeed", "altitudes", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getAltitudes", "()Ljava/util/ArrayList;", "setAltitudes", "(Ljava/util/ArrayList;)V", "latitude", "getLatitude", "setLatitude", "longitude", "getLongitude", "setLongitude", "gainLevel", "getGainLevel", "setGainLevel", "fuelConsLH", "battery_power", "navDatas", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$NavData;", "navDeltaDatas", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$NavDeltaData;", "breaks", "cumulatedCons", "idealCons", "actualDist", "actualFuelConsLiters", "actualElectricConsumption", "suggestedConsFilter", "consumptionCorrL100kmFilter", "consumptionCorrWhKMFilter", "estimatedConsumption", "consumptionCorrection", "idealConsumption", "kSuggestedConsFilter", "kCorrectedConsFilter", "filterTimer", "Landroid/os/CountDownTimer;", "dataFiltering", "", "isElectric", "()Z", "mListeners", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$Listener;", "getMListeners$navigator_release", "setMListeners$navigator_release", "addListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "removeListener", "removeAllListener", "saveRoute", "route", "Lcom/here/sdk/routing/Route;", "setVehicleLiveFuelCons", "consLH", "setVehicleLiveElectricCons", "consWH", "recalculateSmartRange", "getTotalTripFuelCons", "updateNavData", "updateNavDataFromRoute", "navData", "updateNavDeltaData", "updateNavDeltaDataElectric", "getMaxSpeedForVehicle", "vectorComputation", "currentValue", "currentVector", "breakpoints", "vectorComputation2", "currentVector2", "resetNavData", "startDataFiltering", "stopDataFiltering", "filterData", "filterDataElectric", "calculateActualDistance", "updateDrivingMode", "mode", "reCalculateActualFuelConsLiters", "NavData", "NavDeltaData", "Companion", "Listener", "DrivingMode", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SmartRangeManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static SmartRangeManager instance;
    private final String TAG;
    private double actualDist;
    private double actualElectricConsumption;
    private double actualFuelConsLiters;
    private double aeroCoeff;
    private ArrayList<Double> altitudes;
    private double baseCons;
    private double battery_power;
    private ArrayList<Double> breaks;
    private double consumptionCorrL100kmFilter;
    private double consumptionCorrWhKMFilter;
    private double consumptionCorrection;
    private ArrayList<Double> cumulatedCons;
    private boolean dataFiltering;
    private DrivingMode drivingMode;
    private final double[] efficiencyArray;
    private final double[] efficiencyArrayElectric;
    private double estimatedConsumption;
    private CountDownTimer filterTimer;
    private double frictionCoeff;
    private double fuelConsLH;
    private double gainLevel;
    private ArrayList<Double> idealCons;
    private double idealConsumption;
    private boolean isElectric;
    private double kCorrectedConsFilter;
    private double kSuggestedConsFilter;
    private ArrayList<Double> latitude;
    private ArrayList<Double> longitude;
    private ArrayList<Listener> mListeners;
    private double mass;
    private ArrayList<NavData> navDatas;
    private ArrayList<NavDeltaData> navDeltaDatas;
    private final double[] rangeParamArray;
    private final double[] rangeParamArrayElectric;
    private double remainingRangeKm;
    private final int[] speedArray;
    private final int[] speedArrayElectric;
    private double suggestedConsFilter;
    private double thresholdSpeed;
    private final String vehicleId;

    /* JADX INFO: compiled from: SmartRangeManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "", "<init>", "(Ljava/lang/String;I)V", ModelChangeTags.NORMAL, "SPORT", "ECO", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum DrivingMode {
        NORMAL,
        SPORT,
        ECO;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<DrivingMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SmartRangeManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lit/dtales/aprilia/navigator/routing/SmartRangeManager$Listener;", "", "onSmartRangeDataFiltering", "", "running", "", "value", "", "onDrivingModeUpdated", "mode", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onDrivingModeUpdated(DrivingMode mode);

        void onSmartRangeDataFiltering(boolean running, double value);
    }

    /* JADX INFO: compiled from: SmartRangeManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DrivingMode.values().length];
            try {
                iArr[DrivingMode.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DrivingMode.SPORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DrivingMode.ECO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SmartRangeManager(String forVehicle) {
        Intrinsics.checkNotNullParameter(forVehicle, "forVehicle");
        this.drivingMode = DrivingMode.NORMAL;
        this.TAG = "SmartRangeManager";
        this.vehicleId = forVehicle;
        this.speedArray = new int[]{30, 40, 50, 60, 70, 80, 90, 100, 110, 120, 130};
        this.speedArrayElectric = new int[]{7, 14, 21, 28, 35, 42, 49, 56, 63, 70, 77};
        this.efficiencyArray = new double[]{3.3d, 3.5d, 4.0d, 4.3d, 4.2d, 4.3d, 4.2d, 4.2d, 4.2d, 4.2d, 4.2d};
        this.efficiencyArrayElectric = new double[]{0.3d, 0.4d, 0.5d, 0.6d, 0.6d, 0.6d, 0.6d, 0.6d, 0.6d, 0.6d, 0.6d};
        double[] dArr = {0.55d, 0.03d, 230.0d, 0.55d, 48.0d};
        this.rangeParamArray = dArr;
        double[] dArr2 = {0.55d, 0.03d, 230.0d, 0.02d, 30.0d};
        this.rangeParamArrayElectric = dArr2;
        this.aeroCoeff = dArr[0];
        this.frictionCoeff = dArr[1];
        this.mass = dArr[2];
        this.baseCons = dArr[3];
        this.thresholdSpeed = dArr[4];
        this.altitudes = new ArrayList<>();
        this.latitude = new ArrayList<>();
        this.longitude = new ArrayList<>();
        this.gainLevel = 1.0d;
        this.navDatas = new ArrayList<>();
        this.navDeltaDatas = new ArrayList<>();
        this.breaks = new ArrayList<>();
        this.cumulatedCons = new ArrayList<>();
        this.idealCons = new ArrayList<>();
        this.suggestedConsFilter = 30.0d;
        this.idealConsumption = 30.0d;
        this.kSuggestedConsFilter = 0.01d;
        this.kCorrectedConsFilter = 0.005d;
        this.mListeners = new ArrayList<>();
        Timber.INSTANCE.d("vehicle id is " + forVehicle, new Object[0]);
        if (Intrinsics.areEqual(forVehicle, "primavera_elettrica_tft")) {
            this.isElectric = true;
        }
        if (this.isElectric) {
            this.aeroCoeff = dArr2[0];
            this.frictionCoeff = dArr2[1];
            this.mass = dArr2[2];
            this.baseCons = dArr2[3];
            this.thresholdSpeed = dArr2[4];
            return;
        }
        this.aeroCoeff = dArr[0];
        this.frictionCoeff = dArr[1];
        this.mass = dArr[2];
        this.baseCons = dArr[3];
        this.thresholdSpeed = dArr[4];
    }

    /* JADX INFO: compiled from: SmartRangeManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lit/dtales/aprilia/navigator/routing/SmartRangeManager$NavData;", "", "altitudes", "", "latitude", "speedLimits", "longitude", "speedtraffic", "<init>", "(DDDDD)V", "getAltitudes", "()D", "setAltitudes", "(D)V", "getLatitude", "setLatitude", "getSpeedLimits", "setSpeedLimits", "getLongitude", "setLongitude", "getSpeedtraffic", "setSpeedtraffic", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavData {
        private double altitudes;
        private double latitude;
        private double longitude;
        private double speedLimits;
        private double speedtraffic;

        public NavData() {
            this(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null);
        }

        public static /* synthetic */ NavData copy$default(NavData navData, double d, double d2, double d3, double d4, double d5, int i, Object obj) {
            if ((i & 1) != 0) {
                d = navData.altitudes;
            }
            double d6 = d;
            if ((i & 2) != 0) {
                d2 = navData.latitude;
            }
            return navData.copy(d6, d2, (i & 4) != 0 ? navData.speedLimits : d3, (i & 8) != 0 ? navData.longitude : d4, (i & 16) != 0 ? navData.speedtraffic : d5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getAltitudes() {
            return this.altitudes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getSpeedLimits() {
            return this.speedLimits;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final double getSpeedtraffic() {
            return this.speedtraffic;
        }

        public final NavData copy(double altitudes, double latitude, double speedLimits, double longitude, double speedtraffic) {
            return new NavData(altitudes, latitude, speedLimits, longitude, speedtraffic);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavData)) {
                return false;
            }
            NavData navData = (NavData) other;
            return Double.compare(this.altitudes, navData.altitudes) == 0 && Double.compare(this.latitude, navData.latitude) == 0 && Double.compare(this.speedLimits, navData.speedLimits) == 0 && Double.compare(this.longitude, navData.longitude) == 0 && Double.compare(this.speedtraffic, navData.speedtraffic) == 0;
        }

        public int hashCode() {
            return (((((((Double.hashCode(this.altitudes) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.speedLimits)) * 31) + Double.hashCode(this.longitude)) * 31) + Double.hashCode(this.speedtraffic);
        }

        public String toString() {
            return "NavData(altitudes=" + this.altitudes + ", latitude=" + this.latitude + ", speedLimits=" + this.speedLimits + ", longitude=" + this.longitude + ", speedtraffic=" + this.speedtraffic + Constants.CLOSER;
        }

        public NavData(double d, double d2, double d3, double d4, double d5) {
            this.altitudes = d;
            this.latitude = d2;
            this.speedLimits = d3;
            this.longitude = d4;
            this.speedtraffic = d5;
        }

        public /* synthetic */ NavData(double d, double d2, double d3, double d4, double d5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0d : d, (i & 2) != 0 ? 0.0d : d2, (i & 4) != 0 ? 0.0d : d3, (i & 8) != 0 ? 0.0d : d4, (i & 16) != 0 ? 0.0d : d5);
        }

        public final double getAltitudes() {
            return this.altitudes;
        }

        public final void setAltitudes(double d) {
            this.altitudes = d;
        }

        public final double getLatitude() {
            return this.latitude;
        }

        public final void setLatitude(double d) {
            this.latitude = d;
        }

        public final double getSpeedLimits() {
            return this.speedLimits;
        }

        public final void setSpeedLimits(double d) {
            this.speedLimits = d;
        }

        public final double getLongitude() {
            return this.longitude;
        }

        public final void setLongitude(double d) {
            this.longitude = d;
        }

        public final double getSpeedtraffic() {
            return this.speedtraffic;
        }

        public final void setSpeedtraffic(double d) {
            this.speedtraffic = d;
        }
    }

    /* JADX INFO: compiled from: SmartRangeManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006+"}, d2 = {"Lit/dtales/aprilia/navigator/routing/SmartRangeManager$NavDeltaData;", "", "reducedDist", "", "reducedAlti", "reducedSpeed", "reducedTraffic", "slope", "cumulatedCons", "idealCons", "<init>", "(DDDDDDD)V", "getReducedDist", "()D", "setReducedDist", "(D)V", "getReducedAlti", "setReducedAlti", "getReducedSpeed", "setReducedSpeed", "getReducedTraffic", "setReducedTraffic", "getSlope", "setSlope", "getCumulatedCons", "setCumulatedCons", "getIdealCons", "setIdealCons", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavDeltaData {
        private double cumulatedCons;
        private double idealCons;
        private double reducedAlti;
        private double reducedDist;
        private double reducedSpeed;
        private double reducedTraffic;
        private double slope;

        public NavDeltaData() {
            this(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 127, null);
        }

        public static /* synthetic */ NavDeltaData copy$default(NavDeltaData navDeltaData, double d, double d2, double d3, double d4, double d5, double d6, double d7, int i, Object obj) {
            return navDeltaData.copy((i & 1) != 0 ? navDeltaData.reducedDist : d, (i & 2) != 0 ? navDeltaData.reducedAlti : d2, (i & 4) != 0 ? navDeltaData.reducedSpeed : d3, (i & 8) != 0 ? navDeltaData.reducedTraffic : d4, (i & 16) != 0 ? navDeltaData.slope : d5, (i & 32) != 0 ? navDeltaData.cumulatedCons : d6, (i & 64) != 0 ? navDeltaData.idealCons : d7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getReducedDist() {
            return this.reducedDist;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getReducedAlti() {
            return this.reducedAlti;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getReducedSpeed() {
            return this.reducedSpeed;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getReducedTraffic() {
            return this.reducedTraffic;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final double getSlope() {
            return this.slope;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final double getCumulatedCons() {
            return this.cumulatedCons;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final double getIdealCons() {
            return this.idealCons;
        }

        public final NavDeltaData copy(double reducedDist, double reducedAlti, double reducedSpeed, double reducedTraffic, double slope, double cumulatedCons, double idealCons) {
            return new NavDeltaData(reducedDist, reducedAlti, reducedSpeed, reducedTraffic, slope, cumulatedCons, idealCons);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavDeltaData)) {
                return false;
            }
            NavDeltaData navDeltaData = (NavDeltaData) other;
            return Double.compare(this.reducedDist, navDeltaData.reducedDist) == 0 && Double.compare(this.reducedAlti, navDeltaData.reducedAlti) == 0 && Double.compare(this.reducedSpeed, navDeltaData.reducedSpeed) == 0 && Double.compare(this.reducedTraffic, navDeltaData.reducedTraffic) == 0 && Double.compare(this.slope, navDeltaData.slope) == 0 && Double.compare(this.cumulatedCons, navDeltaData.cumulatedCons) == 0 && Double.compare(this.idealCons, navDeltaData.idealCons) == 0;
        }

        public int hashCode() {
            return (((((((((((Double.hashCode(this.reducedDist) * 31) + Double.hashCode(this.reducedAlti)) * 31) + Double.hashCode(this.reducedSpeed)) * 31) + Double.hashCode(this.reducedTraffic)) * 31) + Double.hashCode(this.slope)) * 31) + Double.hashCode(this.cumulatedCons)) * 31) + Double.hashCode(this.idealCons);
        }

        public String toString() {
            return "NavDeltaData(reducedDist=" + this.reducedDist + ", reducedAlti=" + this.reducedAlti + ", reducedSpeed=" + this.reducedSpeed + ", reducedTraffic=" + this.reducedTraffic + ", slope=" + this.slope + ", cumulatedCons=" + this.cumulatedCons + ", idealCons=" + this.idealCons + Constants.CLOSER;
        }

        public NavDeltaData(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
            this.reducedDist = d;
            this.reducedAlti = d2;
            this.reducedSpeed = d3;
            this.reducedTraffic = d4;
            this.slope = d5;
            this.cumulatedCons = d6;
            this.idealCons = d7;
        }

        public /* synthetic */ NavDeltaData(double d, double d2, double d3, double d4, double d5, double d6, double d7, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0d : d, (i & 2) != 0 ? 0.0d : d2, (i & 4) != 0 ? 0.0d : d3, (i & 8) != 0 ? 0.0d : d4, (i & 16) != 0 ? 0.0d : d5, (i & 32) != 0 ? 0.0d : d6, (i & 64) != 0 ? 0.0d : d7);
        }

        public final double getReducedDist() {
            return this.reducedDist;
        }

        public final void setReducedDist(double d) {
            this.reducedDist = d;
        }

        public final double getReducedAlti() {
            return this.reducedAlti;
        }

        public final void setReducedAlti(double d) {
            this.reducedAlti = d;
        }

        public final double getReducedSpeed() {
            return this.reducedSpeed;
        }

        public final void setReducedSpeed(double d) {
            this.reducedSpeed = d;
        }

        public final double getReducedTraffic() {
            return this.reducedTraffic;
        }

        public final void setReducedTraffic(double d) {
            this.reducedTraffic = d;
        }

        public final double getSlope() {
            return this.slope;
        }

        public final void setSlope(double d) {
            this.slope = d;
        }

        public final double getCumulatedCons() {
            return this.cumulatedCons;
        }

        public final void setCumulatedCons(double d) {
            this.cumulatedCons = d;
        }

        public final double getIdealCons() {
            return this.idealCons;
        }

        public final void setIdealCons(double d) {
            this.idealCons = d;
        }
    }

    /* JADX INFO: compiled from: SmartRangeManager.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lit/dtales/aprilia/navigator/routing/SmartRangeManager$Companion;", "", "<init>", "()V", "value", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager;", "instance", "getInstance", "()Lit/dtales/aprilia/navigator/routing/SmartRangeManager;", "setVehicleModel", "", "id", "", "isSmartRangeEnabled", "", "isDataFiltering", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SmartRangeManager getInstance() {
            return SmartRangeManager.instance;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:47:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:48:0x00a6  */
        public final void setVehicleModel(String id) {
            SmartRangeManager smartRangeManager;
            ArrayList<Listener> mListeners$navigator_release;
            if (id != null) {
                Log.d("[DEBUG]", "vehicle model id is " + id);
                SmartRangeManager companion = SmartRangeManager.INSTANCE.getInstance();
                if (companion != null && (mListeners$navigator_release = companion.getMListeners$navigator_release()) != null) {
                    mListeners$navigator_release.clear();
                }
                Companion companion2 = SmartRangeManager.INSTANCE;
                switch (id) {
                    case "gts_125_super_my26":
                    case "gts_supertech_310":
                    case "gts_supersport_125_my26":
                    case "gts_300_supertech_hella":
                    case "gts_supertech_primavera_125":
                    case "gts_supertech_primavera_125_my26":
                    case "gts_supertech_310_my26":
                    case "gts_310_super_my26":
                    case "gts_supersport_310_my26":
                    case "gts_300_supertech":
                    case "gts_e5_plus_310":
                    case "primavera_elettrica_tft":
                        smartRangeManager = new SmartRangeManager(id);
                        break;
                    default:
                        smartRangeManager = null;
                        break;
                }
                SmartRangeManager.instance = smartRangeManager;
            }
        }

        public final boolean isSmartRangeEnabled() {
            return getInstance() != null;
        }

        public final boolean isDataFiltering() {
            SmartRangeManager companion = getInstance();
            if (companion != null) {
                return companion.dataFiltering;
            }
            return false;
        }
    }

    public final DrivingMode getDrivingMode() {
        return this.drivingMode;
    }

    public final double getRemainingRangeKm() {
        return this.remainingRangeKm;
    }

    public final void setRemainingRangeKm(double d) {
        this.remainingRangeKm = d;
    }

    public final ArrayList<Double> getAltitudes() {
        return this.altitudes;
    }

    public final void setAltitudes(ArrayList<Double> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.altitudes = arrayList;
    }

    public final ArrayList<Double> getLatitude() {
        return this.latitude;
    }

    public final void setLatitude(ArrayList<Double> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.latitude = arrayList;
    }

    public final ArrayList<Double> getLongitude() {
        return this.longitude;
    }

    public final void setLongitude(ArrayList<Double> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.longitude = arrayList;
    }

    public final double getGainLevel() {
        return this.gainLevel;
    }

    public final void setGainLevel(double d) {
        this.gainLevel = d;
    }

    /* JADX INFO: renamed from: isElectric, reason: from getter */
    public final boolean getIsElectric() {
        return this.isElectric;
    }

    public final ArrayList<Listener> getMListeners$navigator_release() {
        return this.mListeners;
    }

    public final void setMListeners$navigator_release(ArrayList<Listener> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mListeners = arrayList;
    }

    public final void addListener(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListeners.add(listener);
    }

    public final void removeListener(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            this.mListeners.remove(listener);
        } catch (Exception e) {
            Timber.INSTANCE.e(e);
        }
    }

    public final void removeAllListener() {
        try {
            this.mListeners.clear();
        } catch (Exception e) {
            Timber.INSTANCE.e(e);
        }
    }

    public final void saveRoute(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        updateNavData(route);
        if (this.isElectric) {
            updateNavDeltaDataElectric();
        } else {
            updateNavDeltaData();
        }
    }

    public final void setVehicleLiveFuelCons(double consLH) {
        this.fuelConsLH = consLH;
    }

    public final void setVehicleLiveElectricCons(double consWH) {
        this.battery_power = consWH;
    }

    public final void recalculateSmartRange(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        saveRoute(route);
        reCalculateActualFuelConsLiters();
    }

    public final double getTotalTripFuelCons() {
        int size = this.navDeltaDatas.size();
        if (size < 1) {
            return 0.0d;
        }
        return this.navDeltaDatas.get(size - 1).getCumulatedCons();
    }

    private final void updateNavData(Route route) {
        this.navDatas = new ArrayList<>();
        updateNavDataFromRoute(route, new NavData(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null));
    }

    private final void updateNavDataFromRoute(Route route, NavData navData) {
        List<Section> sections = route.getSections();
        Intrinsics.checkNotNullExpressionValue(sections, "getSections(...)");
        Iterator it2 = sections.iterator();
        while (it2.hasNext()) {
            List<Span> spans = ((Section) it2.next()).getSpans();
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            for (Span span : spans) {
                Double speedLimitInMetersPerSecond = span.getSpeedLimitInMetersPerSecond();
                if (speedLimitInMetersPerSecond != null) {
                    navData.setSpeedLimits(speedLimitInMetersPerSecond.doubleValue() * 3.6d);
                }
                DynamicSpeedInfo dynamicSpeedInfo = span.getDynamicSpeedInfo();
                if (dynamicSpeedInfo != null) {
                    navData.setSpeedtraffic(dynamicSpeedInfo.trafficSpeedInMetersPerSecond * 3.6d);
                }
                List<GeoCoordinates> vertices = span.getGeometry().vertices;
                Intrinsics.checkNotNullExpressionValue(vertices, "vertices");
                for (GeoCoordinates geoCoordinates : vertices) {
                    Double d = geoCoordinates.altitude;
                    if (d != null) {
                        navData.setAltitudes(d.doubleValue());
                    }
                    navData.setLongitude(geoCoordinates.longitude);
                    navData.setLatitude(geoCoordinates.latitude);
                    this.navDatas.add(NavData.copy$default(navData, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null));
                    it2 = it2;
                    navData = navData;
                }
                navData = navData;
            }
        }
    }

    private final void updateNavDeltaData() {
        double reducedDist;
        double dVectorComputation;
        double d;
        double dDistanceTo;
        int i;
        this.navDeltaDatas = new ArrayList<>();
        double d2 = 0.0d;
        NavDeltaData navDeltaData = new NavDeltaData(d2, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 127, null);
        int size = this.navDatas.size();
        double d3 = 0.0d;
        double d4 = 0.0d;
        int i2 = 0;
        while (i2 < size) {
            if (i2 == 0) {
                dDistanceTo = d2;
            } else {
                int i3 = i2 - 1;
                dDistanceTo = new GeoCoordinates(this.navDatas.get(i3).getLatitude(), this.navDatas.get(i3).getLongitude()).distanceTo(new GeoCoordinates(this.navDatas.get(i2).getLatitude(), this.navDatas.get(i2).getLongitude()));
            }
            d3 += dDistanceTo;
            if (d3 > 250.0d) {
                double d5 = d3 + d4;
                navDeltaData.setReducedDist(d5);
                navDeltaData.setReducedAlti(this.navDatas.get(i2).getAltitudes());
                navDeltaData.setReducedSpeed(this.navDatas.get(i2).getSpeedLimits());
                navDeltaData.setReducedTraffic(this.navDatas.get(i2).getSpeedtraffic());
                i = i2;
                this.navDeltaDatas.add(NavDeltaData.copy$default(navDeltaData, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 127, null));
                d4 = d5;
                d3 = 0.0d;
            } else {
                i = i2;
            }
            i2 = i + 1;
            size = size;
            d2 = 0.0d;
        }
        int size2 = this.navDeltaDatas.size();
        int i4 = 0;
        double d6 = 0.0d;
        while (i4 < size2) {
            if (i4 == 0) {
                double dMax = Math.max(Math.min(this.navDeltaDatas.get(i4).getReducedSpeed(), this.navDeltaDatas.get(i4).getReducedTraffic()) * this.gainLevel, 30.0d);
                double d7 = this.frictionCoeff * 9.81d;
                double d8 = this.mass;
                double d9 = dMax / 3.6d;
                double dMax2 = (Math.max(0.0d, ((d7 * d8) + ((((this.aeroCoeff * 1.22d) * d9) * d9) / ((double) 2))) + ((d8 * 0.0d) * 9.81d)) * dMax) / 3.6d;
                double d10 = 1000;
                dVectorComputation = dMax / ((((dMax2 / d10) * 1.36d) / vectorComputation(dMax, this.efficiencyArray, this.speedArray)) + this.baseCons);
                reducedDist = d6 + ((this.navDeltaDatas.get(i4).getReducedDist() / d10) / dVectorComputation);
                d = 0.0d;
            } else {
                int i5 = i4 - 1;
                double reducedAlti = (this.navDeltaDatas.get(i4).getReducedAlti() - this.navDeltaDatas.get(i5).getReducedAlti()) / (this.navDeltaDatas.get(i4).getReducedDist() - this.navDeltaDatas.get(i5).getReducedDist());
                double dMax3 = Math.max(Math.min(this.navDeltaDatas.get(i4).getReducedSpeed(), this.navDeltaDatas.get(i4).getReducedTraffic()), 30.0d);
                double d11 = this.thresholdSpeed;
                if (dMax3 > d11) {
                    dMax3 *= this.gainLevel;
                    if (dMax3 < d11) {
                        dMax3 = d11;
                    }
                }
                double d12 = this.frictionCoeff * 9.81d;
                double d13 = this.mass;
                double d14 = dMax3 / 3.6d;
                double d15 = this.aeroCoeff * 1.22d * d14 * d14;
                double d16 = d6;
                double dMax4 = (Math.max(0.0d, ((d12 * d13) + (d15 / ((double) 2))) + ((d13 * reducedAlti) * 9.81d)) * dMax3) / 3.6d;
                double d17 = 1000;
                double dVectorComputation2 = dMax3 / ((((dMax4 / d17) * 1.36d) / vectorComputation(dMax3, this.efficiencyArray, this.speedArray)) + this.baseCons);
                if (dMax3 < this.thresholdSpeed) {
                    dVectorComputation2 /= Math.max(0.93d, this.gainLevel);
                }
                reducedDist = d16 + (((this.navDeltaDatas.get(i4).getReducedDist() - this.navDeltaDatas.get(i5).getReducedDist()) / d17) / dVectorComputation2);
                dVectorComputation = dVectorComputation2;
                d = reducedAlti;
            }
            this.navDeltaDatas.get(i4).setSlope(d);
            this.navDeltaDatas.get(i4).setCumulatedCons(reducedDist);
            this.navDeltaDatas.get(i4).setIdealCons(dVectorComputation);
            i4++;
            d6 = reducedDist;
        }
        ArrayList<NavDeltaData> arrayList = this.navDeltaDatas;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<T> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Double.valueOf(((NavDeltaData) it2.next()).getReducedDist()));
        }
        this.breaks = new ArrayList<>(arrayList2);
        ArrayList<NavDeltaData> arrayList3 = this.navDeltaDatas;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator<T> it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(Double.valueOf(((NavDeltaData) it3.next()).getCumulatedCons()));
        }
        this.cumulatedCons = new ArrayList<>(arrayList4);
        ArrayList<NavDeltaData> arrayList5 = this.navDeltaDatas;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator<T> it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            arrayList6.add(Double.valueOf(((NavDeltaData) it4.next()).getIdealCons()));
        }
        this.idealCons = new ArrayList<>(arrayList6);
    }

    private final void updateNavDeltaDataElectric() {
        int i;
        double reducedDist;
        double d;
        double d2;
        double dDistanceTo;
        int i2;
        this.navDeltaDatas = new ArrayList<>();
        NavDeltaData navDeltaData = new NavDeltaData(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 127, null);
        int size = this.navDatas.size();
        boolean z = false;
        int i3 = 0;
        double d3 = 0.0d;
        double d4 = 0.0d;
        while (i3 < size) {
            if (i3 == 0) {
                dDistanceTo = 0.0d;
            } else {
                int i4 = i3 - 1;
                dDistanceTo = new GeoCoordinates(this.navDatas.get(i4).getLatitude(), this.navDatas.get(i4).getLongitude()).distanceTo(new GeoCoordinates(this.navDatas.get(i3).getLatitude(), this.navDatas.get(i3).getLongitude()));
            }
            d3 += dDistanceTo;
            if (d3 > 250.0d) {
                double d5 = d4 + d3;
                navDeltaData.setReducedDist(d5);
                navDeltaData.setReducedAlti(this.navDatas.get(i3).getAltitudes());
                navDeltaData.setReducedSpeed(this.navDatas.get(i3).getSpeedLimits());
                navDeltaData.setReducedTraffic(this.navDatas.get(i3).getSpeedtraffic());
                i2 = i3;
                this.navDeltaDatas.add(NavDeltaData.copy$default(navDeltaData, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 127, null));
                d4 = d5;
                d3 = 0.0d;
            } else {
                i2 = i3;
            }
            i3 = i2 + 1;
            size = size;
            z = false;
        }
        double d6 = 0.0d;
        int i5 = 0;
        for (int size2 = this.navDeltaDatas.size(); i5 < size2; size2 = size2) {
            if (i5 == 0) {
                double dMax = Math.max(Math.min(this.navDeltaDatas.get(i5).getReducedSpeed(), this.navDeltaDatas.get(i5).getReducedTraffic()) * this.gainLevel, getMaxSpeedForVehicle());
                double d7 = this.frictionCoeff * 9.81d;
                double d8 = this.mass;
                double d9 = dMax / 3.6d;
                double d10 = 1000;
                double dMax2 = ((((((Math.max(0.0d, ((d7 * d8) + ((((this.aeroCoeff * 1.22d) * d9) * d9) / ((double) 2))) + ((d8 * 0.0d) * 9.81d)) * dMax) / 3.6d) / d10) / vectorComputation(dMax, this.efficiencyArrayElectric, this.speedArrayElectric)) + this.baseCons) / dMax) * d10;
                reducedDist = d6 + ((this.navDeltaDatas.get(i5).getReducedDist() / d10) * dMax2);
                d = 0.0d;
                d2 = dMax2;
                i = i5;
            } else {
                double d11 = d6;
                int i6 = i5 - 1;
                double reducedAlti = (this.navDeltaDatas.get(i5).getReducedAlti() - this.navDeltaDatas.get(i6).getReducedAlti()) / (this.navDeltaDatas.get(i5).getReducedDist() - this.navDeltaDatas.get(i6).getReducedDist());
                double dMax3 = Math.max(Math.min(this.navDeltaDatas.get(i5).getReducedSpeed(), this.navDeltaDatas.get(i5).getReducedTraffic()), 30.0d);
                double d12 = this.thresholdSpeed;
                if (dMax3 > d12) {
                    i = i5;
                    dMax3 *= this.gainLevel;
                    if (dMax3 < d12) {
                        dMax3 = d12;
                    }
                } else {
                    i = i5;
                }
                double d13 = this.frictionCoeff * 9.81d;
                double d14 = this.mass;
                double d15 = dMax3 / 3.6d;
                double dMax4 = (Math.max(0.0d, ((d13 * d14) + ((((this.aeroCoeff * 1.22d) * d15) * d15) / ((double) 2))) + ((d14 * reducedAlti) * 9.81d)) * dMax3) / 3.6d;
                double d16 = 1000;
                double dVectorComputation = ((((dMax4 / d16) / vectorComputation(dMax3, this.efficiencyArrayElectric, this.speedArrayElectric)) + this.baseCons) / dMax3) * d16;
                if (dMax3 < this.thresholdSpeed) {
                    dVectorComputation /= Math.max(0.93d, this.gainLevel);
                }
                double d17 = dVectorComputation;
                double reducedDist2 = ((this.navDeltaDatas.get(i).getReducedDist() - this.navDeltaDatas.get(i6).getReducedDist()) / d16) * d17;
                double d18 = d11 + reducedDist2;
                Timber.INSTANCE.d("CONSUMP: " + reducedDist2 + "; SPEED  " + dMax3 + " ; SLOPE " + reducedAlti + " ; AVG CONS " + d18 + " Reduced Distance: " + this.navDeltaDatas.get(i).getReducedDist(), new Object[0]);
                reducedDist = d18;
                d = reducedAlti;
                d2 = d17;
            }
            this.navDeltaDatas.get(i).setSlope(d);
            this.navDeltaDatas.get(i).setCumulatedCons(reducedDist);
            this.navDeltaDatas.get(i).setIdealCons(d2);
            i5 = i + 1;
            d6 = reducedDist;
        }
        ArrayList<NavDeltaData> arrayList = this.navDeltaDatas;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<T> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Double.valueOf(((NavDeltaData) it2.next()).getReducedDist()));
        }
        this.breaks = new ArrayList<>(arrayList2);
        ArrayList<NavDeltaData> arrayList3 = this.navDeltaDatas;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator<T> it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(Double.valueOf(((NavDeltaData) it3.next()).getCumulatedCons()));
        }
        this.cumulatedCons = new ArrayList<>(arrayList4);
        ArrayList<NavDeltaData> arrayList5 = this.navDeltaDatas;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator<T> it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            arrayList6.add(Double.valueOf(((NavDeltaData) it4.next()).getIdealCons()));
        }
        this.idealCons = new ArrayList<>(arrayList6);
    }

    private final double getMaxSpeedForVehicle() {
        Intrinsics.areEqual(this.vehicleId, "primavera_elettrica_tft");
        return 70.0d;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000d A[PHI: r3
      0x000d: PHI (r3v4 int) = (r3v0 int), (r3v1 int) binds: [B:3:0x000b, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    private final double vectorComputation(double currentValue, double[] currentVector, int[] breakpoints) {
        double d;
        int i;
        double dDoubleValue;
        int length = breakpoints.length;
        int i2 = length - 1;
        int i3 = breakpoints[i2];
        if (currentValue >= i3) {
            d = i3;
        } else {
            i3 = breakpoints[0];
            if (currentValue <= i3) {
                d = i3;
            } else {
                d = currentValue;
            }
        }
        double dAbs = 9999.0d;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            if (Math.abs(((double) breakpoints[i5]) - currentValue) <= dAbs) {
                dAbs = Math.abs(((double) breakpoints[i5]) - currentValue);
                i4 = i5;
            }
        }
        int i6 = breakpoints[i4];
        if (((double) i6) - d > 0.0d) {
            int i7 = i4;
            i4--;
            i = i7;
        } else {
            i = ((double) i6) - d < 0.0d ? i4 + 1 : i4;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        if (i <= i2) {
            i2 = i;
        }
        Double[] dArr = {Double.valueOf(currentVector[i4]), Double.valueOf(currentVector[i2])};
        double dDoubleValue2 = ((double) Math.abs(breakpoints[i2] - breakpoints[i4])) <= 0.1d ? 0.0d : (dArr[1].doubleValue() - dArr[0].doubleValue()) / ((double) (breakpoints[i2] - breakpoints[i4]));
        double d2 = d - ((double) breakpoints[i4]);
        double d3 = ((double) breakpoints[i2]) - d;
        if (d2 >= d3) {
            dDoubleValue = dArr[1].doubleValue() - (dDoubleValue2 * d3);
        } else {
            dDoubleValue = dArr[0].doubleValue() + (dDoubleValue2 * d2);
        }
        if (dDoubleValue < 0.0d) {
            return 0.0d;
        }
        return dDoubleValue;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0049  */
    private final double[] vectorComputation2(double currentValue, ArrayList<Double> currentVector, ArrayList<Double> currentVector2, ArrayList<Double> breakpoints) {
        double dDoubleValue;
        int i;
        int i2;
        Double dValueOf;
        Double dValueOf2;
        Double dValueOf3;
        Double dValueOf4;
        Double dValueOf5;
        Double dValueOf6;
        double d;
        double d2;
        double d3;
        double d4;
        int size = breakpoints.size();
        if (size > 0) {
            int i3 = size - 1;
            if (currentValue >= breakpoints.get(i3).doubleValue()) {
                Double d5 = breakpoints.get(i3);
                Intrinsics.checkNotNullExpressionValue(d5, "get(...)");
                dDoubleValue = d5.doubleValue();
            } else if (currentValue <= breakpoints.get(0).doubleValue()) {
                Double d6 = breakpoints.get(0);
                Intrinsics.checkNotNullExpressionValue(d6, "get(...)");
                dDoubleValue = d6.doubleValue();
            } else {
                dDoubleValue = currentValue;
            }
        } else {
            dDoubleValue = currentValue;
        }
        if (size > 0) {
            int i4 = size - 1;
            double dAbs = 9999.0d;
            i2 = 0;
            for (int i5 = 0; i5 < i4; i5++) {
                if (Math.abs(breakpoints.get(i5).doubleValue() - dDoubleValue) <= dAbs) {
                    dAbs = Math.abs(breakpoints.get(i5).doubleValue() - dDoubleValue);
                    i2 = i5;
                }
            }
            if (breakpoints.get(i2).doubleValue() - dDoubleValue > 0.0d) {
                int i6 = i2;
                i2--;
                i = i6;
            } else {
                i = breakpoints.get(i2).doubleValue() - dDoubleValue < 0.0d ? i2 + 1 : i2;
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        int i7 = size - 1;
        if (i > i7) {
            i = i7;
        }
        if (i < 0) {
            i = 0;
        }
        int size2 = currentVector.size();
        if (size2 > i2) {
            dValueOf = currentVector.get(i2);
        } else {
            dValueOf = Double.valueOf(0.0d);
        }
        Intrinsics.checkNotNull(dValueOf);
        double dDoubleValue2 = dValueOf.doubleValue();
        if (size2 > i) {
            dValueOf2 = currentVector.get(i);
        } else {
            dValueOf2 = Double.valueOf(0.0d);
        }
        Intrinsics.checkNotNull(dValueOf2);
        double dDoubleValue3 = dValueOf2.doubleValue();
        int size3 = currentVector2.size();
        if (size3 > i2) {
            dValueOf3 = currentVector2.get(i2);
        } else {
            dValueOf3 = Double.valueOf(0.0d);
        }
        Intrinsics.checkNotNull(dValueOf3);
        double dDoubleValue4 = dValueOf3.doubleValue();
        if (size3 > i) {
            dValueOf4 = currentVector2.get(i);
        } else {
            dValueOf4 = Double.valueOf(0.0d);
        }
        Intrinsics.checkNotNull(dValueOf4);
        double[] dArr = {dDoubleValue2, dDoubleValue3};
        double[] dArr2 = {dDoubleValue4, dValueOf4.doubleValue()};
        if (breakpoints.size() > i) {
            dValueOf5 = breakpoints.get(i);
        } else {
            dValueOf5 = Double.valueOf(0.0d);
        }
        Intrinsics.checkNotNull(dValueOf5);
        double dDoubleValue5 = dValueOf5.doubleValue();
        if (breakpoints.size() > i2) {
            dValueOf6 = breakpoints.get(i2);
        } else {
            dValueOf6 = Double.valueOf(0.0d);
        }
        Intrinsics.checkNotNull(dValueOf6);
        double dDoubleValue6 = dValueOf6.doubleValue();
        double d7 = dDoubleValue5 - dDoubleValue6;
        if (Math.abs(d7) <= 0.1d) {
            d = 0.0d;
            d2 = 0.0d;
        } else {
            d = (dArr[1] - dArr[0]) / d7;
            d2 = (dArr2[1] - dArr2[0]) / d7;
        }
        double d8 = dDoubleValue - dDoubleValue6;
        double d9 = dDoubleValue5 - dDoubleValue;
        if (d8 >= d9) {
            d3 = dArr[1] - (d * d9);
            d4 = dArr2[1] - (d2 * d9);
        } else {
            d3 = dArr[0] + (d * d8);
            d4 = dArr2[0] + (d2 * d8);
        }
        if (d3 < 0.0d) {
            d3 = 0.0d;
        }
        return new double[]{d3, d4 >= 0.0d ? d4 : 0.0d};
    }

    public final void resetNavData() {
        Log.d("[DEBUG]", "[SmartRange]: reset");
        this.navDatas.clear();
        this.navDeltaDatas.clear();
        this.breaks.clear();
        this.cumulatedCons.clear();
        this.idealCons.clear();
        this.fuelConsLH = 0.0d;
        this.actualDist = 0.0d;
        this.actualFuelConsLiters = 0.0d;
        this.suggestedConsFilter = 30.0d;
        this.consumptionCorrL100kmFilter = 0.0d;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [it.dtales.aprilia.navigator.routing.SmartRangeManager$startDataFiltering$1] */
    public final void startDataFiltering() {
        if (this.dataFiltering) {
            return;
        }
        Log.d("[DEBUG]", "[SmartRange]: start data filtering");
        this.actualFuelConsLiters = 0.0d;
        CountDownTimer countDownTimer = this.filterTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.filterTimer = null;
        this.dataFiltering = true;
        this.filterTimer = new CountDownTimer() { // from class: it.dtales.aprilia.navigator.routing.SmartRangeManager.startDataFiltering.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            {
                super(Long.MAX_VALUE, 100L);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                if (SmartRangeManager.this.getIsElectric()) {
                    SmartRangeManager.this.filterDataElectric();
                } else {
                    SmartRangeManager.this.filterData();
                }
            }
        }.start();
    }

    public final void stopDataFiltering() {
        Timber.INSTANCE.d("[SmartRange]: stop data filtering", new Object[0]);
        CountDownTimer countDownTimer = this.filterTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.filterTimer = null;
        this.dataFiltering = false;
        ArrayList<Listener> arrayList = this.mListeners;
        if (arrayList != null) {
            Iterator<T> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((Listener) it2.next()).onSmartRangeDataFiltering(false, 0.0d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void filterData() {
        this.actualFuelConsLiters += (this.fuelConsLH * 0.1d) / ((double) DateTimeConstants.SECONDS_PER_HOUR);
        calculateActualDistance();
        double[] dArrVectorComputation2 = vectorComputation2(this.actualDist, this.cumulatedCons, this.idealCons, this.breaks);
        double d = dArrVectorComputation2[0];
        this.estimatedConsumption = d;
        double d2 = dArrVectorComputation2[1];
        this.idealConsumption = d2;
        double d3 = this.actualFuelConsLiters - d;
        double d4 = 100;
        double d5 = this.consumptionCorrL100kmFilter;
        double d6 = 1;
        double d7 = this.kCorrectedConsFilter;
        double d8 = (d5 * (d6 - d7)) + (((d3 * d4) / 10.0d) * d7);
        this.consumptionCorrL100kmFilter = d8;
        double dMax = d4 / Math.max(1.0d, Math.max((d4 / d2) - d8, (d4 / d2) * 0.72d));
        double d9 = this.suggestedConsFilter;
        double d10 = this.kSuggestedConsFilter;
        this.suggestedConsFilter = (d9 * (d6 - d10)) + (dMax * d10);
        Timber.INSTANCE.d("ACTUAL CONS == " + this.actualFuelConsLiters + " ESTIMATED CONS == " + this.estimatedConsumption + ") Ideal CONS == " + this.idealConsumption + ") Suggested CONS == " + this.suggestedConsFilter + " ", new Object[0]);
        Timber.Companion companion = Timber.INSTANCE;
        double d11 = this.actualDist;
        double d12 = this.actualFuelConsLiters - this.estimatedConsumption;
        StringBuilder sb = new StringBuilder("NAVIDIST == ");
        sb.append(d11);
        sb.append(" DETA CONS == ");
        sb.append(d12);
        companion.d(sb.toString(), new Object[0]);
        ArrayList<Listener> arrayList = this.mListeners;
        if (arrayList != null) {
            Iterator<T> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((Listener) it2.next()).onSmartRangeDataFiltering(true, this.suggestedConsFilter);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void filterDataElectric() {
        this.actualElectricConsumption += (this.battery_power * 0.1d) / ((double) DateTimeConstants.SECONDS_PER_HOUR);
        calculateActualDistance();
        double[] dArrVectorComputation2 = vectorComputation2(this.actualDist, this.cumulatedCons, this.idealCons, this.breaks);
        double d = dArrVectorComputation2[0];
        this.estimatedConsumption = d;
        this.idealConsumption = dArrVectorComputation2[1];
        double dMin = Math.min(10.0d, (this.actualElectricConsumption - d) / 10.0d);
        double d2 = this.consumptionCorrWhKMFilter;
        double d3 = 1;
        double d4 = this.kCorrectedConsFilter;
        double d5 = (d2 * (d3 - d4)) + (dMin * d4);
        this.consumptionCorrWhKMFilter = d5;
        double d6 = this.idealConsumption;
        double dMax = Math.max(d6 - d5, d6 * 0.72d);
        double d7 = this.suggestedConsFilter;
        double d8 = this.kSuggestedConsFilter;
        this.suggestedConsFilter = (d7 * (d3 - d8)) + (dMax * d8);
        Timber.INSTANCE.d("ACTUAL CONS == " + this.actualElectricConsumption + " ESTIMATED CONS == " + this.estimatedConsumption + ") Ideal CONS == " + this.idealConsumption + ") Suggested CONS == " + this.suggestedConsFilter + " ", new Object[0]);
        Timber.Companion companion = Timber.INSTANCE;
        double d9 = this.actualDist;
        double d10 = this.actualElectricConsumption - this.estimatedConsumption;
        StringBuilder sb = new StringBuilder("NAVIDIST == ");
        sb.append(d9);
        sb.append(" DETA CONS == ");
        sb.append(d10);
        companion.d(sb.toString(), new Object[0]);
        ArrayList<Listener> arrayList = this.mListeners;
        if (arrayList != null) {
            Iterator<T> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((Listener) it2.next()).onSmartRangeDataFiltering(true, this.suggestedConsFilter);
            }
        }
    }

    private final void calculateActualDistance() {
        Route currentRoute = NavigatorMap.INSTANCE.getSharedInstance().getCurrentRoute();
        if (currentRoute != null) {
            Timber.INSTANCE.d("Route Length: " + currentRoute.getLengthInMeters(), new Object[0]);
            int tripDistanceLeftInMeters = NavigatorMap.INSTANCE.getSharedInstance().getTripDistanceLeftInMeters();
            Timber.INSTANCE.d("Final distance left: " + tripDistanceLeftInMeters, new Object[0]);
            this.actualDist = ((double) currentRoute.getLengthInMeters()) - ((double) tripDistanceLeftInMeters);
            Timber.INSTANCE.d("Actual distance: " + this.actualDist, new Object[0]);
        }
    }

    public final void updateDrivingMode(DrivingMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.drivingMode = mode;
        int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        double d = 1.0d;
        if (i != 1) {
            if (i == 2) {
                d = 1.2d;
            } else if (i == 3) {
                d = 0.8d;
            }
        }
        if (this.gainLevel == d) {
            return;
        }
        this.gainLevel = d;
        if (this.navDeltaDatas.size() > 0) {
            Timber.INSTANCE.d("gain level is updated", new Object[0]);
            if (this.isElectric) {
                updateNavDeltaDataElectric();
            } else {
                updateNavDeltaData();
            }
            ArrayList<Listener> arrayList = this.mListeners;
            if (arrayList != null) {
                Iterator<T> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((Listener) it2.next()).onDrivingModeUpdated(this.drivingMode);
                }
            }
            if (this.filterTimer != null) {
                reCalculateActualFuelConsLiters();
            }
        }
    }

    public final void reCalculateActualFuelConsLiters() {
        this.actualFuelConsLiters = vectorComputation2(this.actualDist, this.cumulatedCons, this.idealCons, this.breaks)[0];
    }
}
