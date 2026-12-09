package com.here.sdk.navigation;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.core.Location;
import com.here.sdk.core.TransportProfile;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.routing.Maneuver;
import com.here.sdk.routing.Route;
import com.here.sdk.routing.TrafficOnRoute;
import com.here.sdk.transport.TransportMode;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Navigator extends NativeBase implements NavigatorInterface {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native List<LanguageCode> getAvailableLanguagesForManeuverNotifications();

    private static native long make() throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine, WallClock wallClock, LocationProcessMode locationProcessMode) throws InstantiationErrorException;

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native Integer calculateRemainingDistanceInMeters(GeoCoordinates geoCoordinates);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native BorderCrossingWarningListener getBorderCrossingWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native BorderCrossingWarningOptions getBorderCrossingWarningOptions();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native CurrentSituationLaneAssistanceViewListener getCurrentSituationLaneAssistanceViewListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native DangerZoneWarningListener getDangerZoneWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native DestinationReachedListener getDestinationReachedListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native EnvironmentalZoneWarningListener getEnvironmentalZoneWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native EventTextListener getEventTextListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native EventTextOptions getEventTextOptions();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native JunctionViewLaneAssistanceListener getJunctionViewLaneAssistanceListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native LowSpeedZoneWarningListener getLowSpeedZoneWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native Maneuver getManeuver(int i);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native ManeuverNotificationOptions getManeuverNotificationOptions();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native ManeuverNotificationTimingOptions getManeuverNotificationTimingOptions(TransportMode transportMode, TimingProfile timingProfile);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native ManeuverViewLaneAssistanceListener getManeuverViewLaneAssistanceListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native MilestoneStatusListener getMilestoneStatusListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native NavigableLocationListener getNavigableLocationListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native OffRoadDestinationReachedListener getOffRoadDestinationReachedListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native OffRoadProgressListener getOffRoadProgressListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native PostActionListener getPostActionListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native RailwayCrossingWarningListener getRailwayCrossingWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native RealisticViewWarningListener getRealisticViewWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native RealisticViewWarningOptions getRealisticViewWarningOptions();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native RoadAttributesListener getRoadAttributesListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native RoadSignWarningListener getRoadSignWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native RoadSignWarningOptions getRoadSignWarningOptions();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native RoadTextsListener getRoadTextsListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native Route getRoute();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native RouteDeviationListener getRouteDeviationListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native RouteProgressListener getRouteProgressListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native SafetyCameraWarningListener getSafetyCameraWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native SafetyCameraWarningOptions getSafetyCameraWarningOptions();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native SchoolZoneWarningListener getSchoolZoneWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native SchoolZoneWarningOptions getSchoolZoneWarningOptions();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native SpeedLimitListener getSpeedLimitListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native SpeedWarningListener getSpeedWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native SpeedWarningOptions getSpeedWarningOptions();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native TollStopWarningListener getTollStopWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native TransportProfile getTrackingTransportProfile();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native TrafficMergeWarningListener getTrafficMergeWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native TrafficMergeWarningOptions getTrafficMergeWarningOptions();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native TrafficOnRoute getTrafficOnRoute();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native TruckRestrictionsWarningListener getTruckRestrictionsWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native TruckRestrictionsWarningOptions getTruckRestrictionsWarningOptions();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native WarningNotificationDistances getWarningNotificationDistances(WarningType warningType);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native boolean isEnableTunnelExtrapolation();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native boolean isPassthroughWaypointsHandlingEnabled();

    @Override // com.here.sdk.core.LocationListener
    public native void onLocationUpdated(Location location);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void repeatLastManeuverNotification();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setBorderCrossingWarningListener(BorderCrossingWarningListener borderCrossingWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setBorderCrossingWarningOptions(BorderCrossingWarningOptions borderCrossingWarningOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setCurrentSituationLaneAssistanceViewListener(CurrentSituationLaneAssistanceViewListener currentSituationLaneAssistanceViewListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setCustomOption(String str, String str2);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setDangerZoneWarningListener(DangerZoneWarningListener dangerZoneWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setDestinationReachedListener(DestinationReachedListener destinationReachedListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setEnableTunnelExtrapolation(boolean z);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setEnvironmentalZoneWarningListener(EnvironmentalZoneWarningListener environmentalZoneWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setEventTextListener(EventTextListener eventTextListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setEventTextOptions(EventTextOptions eventTextOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setJunctionViewLaneAssistanceListener(JunctionViewLaneAssistanceListener junctionViewLaneAssistanceListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setLowSpeedZoneWarningListener(LowSpeedZoneWarningListener lowSpeedZoneWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setManeuverNotificationOptions(ManeuverNotificationOptions maneuverNotificationOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native boolean setManeuverNotificationTimingOptions(TransportMode transportMode, TimingProfile timingProfile, ManeuverNotificationTimingOptions maneuverNotificationTimingOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setManeuverViewLaneAssistanceListener(ManeuverViewLaneAssistanceListener maneuverViewLaneAssistanceListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setMilestoneStatusListener(MilestoneStatusListener milestoneStatusListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setNavigableLocationListener(NavigableLocationListener navigableLocationListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setOffRoadDestinationReachedListener(OffRoadDestinationReachedListener offRoadDestinationReachedListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setOffRoadProgressListener(OffRoadProgressListener offRoadProgressListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setPassthroughWaypointsHandlingEnabled(boolean z);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setPostActionListener(PostActionListener postActionListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setRailwayCrossingWarningListener(RailwayCrossingWarningListener railwayCrossingWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setRealisticViewWarningListener(RealisticViewWarningListener realisticViewWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setRealisticViewWarningOptions(RealisticViewWarningOptions realisticViewWarningOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setRoadAttributesListener(RoadAttributesListener roadAttributesListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setRoadSignWarningListener(RoadSignWarningListener roadSignWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setRoadSignWarningOptions(RoadSignWarningOptions roadSignWarningOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setRoadTextsListener(RoadTextsListener roadTextsListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setRoute(Route route);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setRouteDeviationListener(RouteDeviationListener routeDeviationListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setRouteProgressListener(RouteProgressListener routeProgressListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setSafetyCameraWarningListener(SafetyCameraWarningListener safetyCameraWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setSafetyCameraWarningOptions(SafetyCameraWarningOptions safetyCameraWarningOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setSchoolZoneWarningListener(SchoolZoneWarningListener schoolZoneWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setSchoolZoneWarningOptions(SchoolZoneWarningOptions schoolZoneWarningOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setSpeedLimitListener(SpeedLimitListener speedLimitListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setSpeedWarningListener(SpeedWarningListener speedWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setSpeedWarningOptions(SpeedWarningOptions speedWarningOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setTollStopWarningListener(TollStopWarningListener tollStopWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setTrackingTransportProfile(TransportProfile transportProfile);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setTrafficMergeWarningListener(TrafficMergeWarningListener trafficMergeWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setTrafficMergeWarningOptions(TrafficMergeWarningOptions trafficMergeWarningOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setTrafficOnRoute(TrafficOnRoute trafficOnRoute);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setTruckRestrictionsWarningListener(TruckRestrictionsWarningListener truckRestrictionsWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setTruckRestrictionsWarningOptions(TruckRestrictionsWarningOptions truckRestrictionsWarningOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native boolean setWarningNotificationDistances(WarningType warningType, WarningNotificationDistances warningNotificationDistances);

    public Navigator() throws InstantiationErrorException {
        this(make(), null);
        cacheThisInstance();
    }

    public Navigator(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), null);
        cacheThisInstance();
    }

    Navigator(SDKNativeEngine sDKNativeEngine, WallClock wallClock, LocationProcessMode locationProcessMode) throws InstantiationErrorException {
        this(make(sDKNativeEngine, wallClock, locationProcessMode), null);
        cacheThisInstance();
    }

    protected Navigator(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.Navigator.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Navigator.disposeNativeHandle(j2);
            }
        });
    }
}
