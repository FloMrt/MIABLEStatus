package it.dtales.aprilia.navigator;

import com.here.sdk.routing.Maneuver;
import com.here.sdk.routing.ManeuverAction;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavigationData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010;\u001a\u00020\u0000J\u0006\u0010<\u001a\u000205R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001a\u0010\u001c\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\u001f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001a\u0010\"\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u001a\u0010%\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u0012R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\u001c\u00101\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R\u001a\u00104\u001a\u000205X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0011\u0010:\u001a\u0002058F¢\u0006\u0006\u001a\u0004\b:\u00107¨\u0006>"}, d2 = {"Lit/dtales/aprilia/navigator/NavigationData;", "", "<init>", "()V", "nextManeuver", "Lcom/here/sdk/routing/Maneuver;", "getNextManeuver", "()Lcom/here/sdk/routing/Maneuver;", "setNextManeuver", "(Lcom/here/sdk/routing/Maneuver;)V", "afterNextManeuver", "getAfterNextManeuver", "setAfterNextManeuver", "nextManeuverIcon", "", "getNextManeuverIcon", "()I", "setNextManeuverIcon", "(I)V", "afterNextManeuverIcon", "getAfterNextManeuverIcon", "setAfterNextManeuverIcon", "roundAboutExitNumber", "getRoundAboutExitNumber", "setRoundAboutExitNumber", "distanceToAfterNextManeuver", "getDistanceToAfterNextManeuver", "setDistanceToAfterNextManeuver", "speedLimit", "getSpeedLimit", "setSpeedLimit", "timeToArrival", "getTimeToArrival", "setTimeToArrival", "distanceToArrival", "getDistanceToArrival", "setDistanceToArrival", "distanceToNextManeuver", "getDistanceToNextManeuver", "setDistanceToNextManeuver", "address", "", "getAddress", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "addressInLatin", "getAddressInLatin", "setAddressInLatin", "destinationAddress", "getDestinationAddress", "setDestinationAddress", "rerouting", "", "getRerouting", "()Z", "setRerouting", "(Z)V", "isArriveAction", "copyWithSwappedDistances", "showRerouting", "Companion", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationData {
    public static final int AUTOVELOX_ICON = 204;
    public static final int END_ICON = 201;
    public static final int INVALID_DISTANCE = -1;
    public static final int INVALID_SPEED = 0;
    public static final int INVALID_TIME = 0;
    public static final int NO_ICON = 0;
    public static final int REROUTING_ICON = 203;
    public static final int START_ICON = 200;
    private String address;
    private String addressInLatin;
    private Maneuver afterNextManeuver;
    private int afterNextManeuverIcon;
    private String destinationAddress;
    private Maneuver nextManeuver;
    private int nextManeuverIcon;
    private boolean rerouting;
    private int speedLimit;
    private int timeToArrival;
    private int roundAboutExitNumber = Integer.MIN_VALUE;
    private int distanceToAfterNextManeuver = -1;
    private int distanceToArrival = -1;
    private int distanceToNextManeuver = -1;

    public final Maneuver getNextManeuver() {
        return this.nextManeuver;
    }

    public final void setNextManeuver(Maneuver maneuver) {
        this.nextManeuver = maneuver;
    }

    public final Maneuver getAfterNextManeuver() {
        return this.afterNextManeuver;
    }

    public final void setAfterNextManeuver(Maneuver maneuver) {
        this.afterNextManeuver = maneuver;
    }

    public final int getNextManeuverIcon() {
        return this.nextManeuverIcon;
    }

    public final void setNextManeuverIcon(int i) {
        this.nextManeuverIcon = i;
    }

    public final int getAfterNextManeuverIcon() {
        return this.afterNextManeuverIcon;
    }

    public final void setAfterNextManeuverIcon(int i) {
        this.afterNextManeuverIcon = i;
    }

    public final int getRoundAboutExitNumber() {
        return this.roundAboutExitNumber;
    }

    public final void setRoundAboutExitNumber(int i) {
        this.roundAboutExitNumber = i;
    }

    public final int getDistanceToAfterNextManeuver() {
        return this.distanceToAfterNextManeuver;
    }

    public final void setDistanceToAfterNextManeuver(int i) {
        this.distanceToAfterNextManeuver = i;
    }

    public final int getSpeedLimit() {
        return this.speedLimit;
    }

    public final void setSpeedLimit(int i) {
        this.speedLimit = i;
    }

    public final int getTimeToArrival() {
        return this.timeToArrival;
    }

    public final void setTimeToArrival(int i) {
        this.timeToArrival = i;
    }

    public final int getDistanceToArrival() {
        return this.distanceToArrival;
    }

    public final void setDistanceToArrival(int i) {
        this.distanceToArrival = i;
    }

    public final int getDistanceToNextManeuver() {
        return this.distanceToNextManeuver;
    }

    public final void setDistanceToNextManeuver(int i) {
        this.distanceToNextManeuver = i;
    }

    public final String getAddress() {
        return this.address;
    }

    public final void setAddress(String str) {
        this.address = str;
    }

    public final String getAddressInLatin() {
        return this.addressInLatin;
    }

    public final void setAddressInLatin(String str) {
        this.addressInLatin = str;
    }

    public final String getDestinationAddress() {
        return this.destinationAddress;
    }

    public final void setDestinationAddress(String str) {
        this.destinationAddress = str;
    }

    public final boolean getRerouting() {
        return this.rerouting;
    }

    public final void setRerouting(boolean z) {
        this.rerouting = z;
    }

    public final boolean isArriveAction() {
        Maneuver maneuver = this.nextManeuver;
        return (maneuver != null ? maneuver.getAction() : null) == ManeuverAction.ARRIVE;
    }

    public final NavigationData copyWithSwappedDistances() {
        NavigationData navigationData = new NavigationData();
        navigationData.nextManeuver = this.nextManeuver;
        navigationData.afterNextManeuver = this.afterNextManeuver;
        navigationData.nextManeuverIcon = this.nextManeuverIcon;
        navigationData.afterNextManeuverIcon = this.afterNextManeuverIcon;
        navigationData.roundAboutExitNumber = this.roundAboutExitNumber;
        navigationData.distanceToAfterNextManeuver = this.distanceToNextManeuver;
        navigationData.distanceToNextManeuver = this.distanceToAfterNextManeuver;
        navigationData.speedLimit = this.speedLimit;
        navigationData.timeToArrival = this.timeToArrival;
        navigationData.distanceToArrival = this.distanceToArrival;
        navigationData.address = this.address;
        navigationData.addressInLatin = this.addressInLatin;
        navigationData.rerouting = this.rerouting;
        return navigationData;
    }

    public final boolean showRerouting() {
        return this.distanceToNextManeuver == -1 && this.distanceToAfterNextManeuver == -1 && this.timeToArrival == 0 && this.distanceToArrival == -1;
    }
}
