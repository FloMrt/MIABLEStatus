package com.here.sdk.navigation;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.core.Location;
import com.here.sdk.core.TransportProfile;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.mapview.DrawOrderType;
import com.here.sdk.mapview.LocationIndicator;
import com.here.sdk.mapview.MapMeasure;
import com.here.sdk.mapview.MapViewBase;
import com.here.sdk.routing.Maneuver;
import com.here.sdk.routing.Route;
import com.here.sdk.routing.TrafficOnRoute;
import com.here.sdk.transport.TransportMode;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class VisualNavigator extends NativeBase implements NavigatorInterface {
    private native void cacheThisInstance();

    public static native Map<MapMeasure, Double> defaultRouteManeuverArrowMeasureDependentWidths();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native List<LanguageCode> getAvailableLanguagesForManeuverNotifications();

    private static native long make() throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native Integer calculateRemainingDistanceInMeters(GeoCoordinates geoCoordinates);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native BorderCrossingWarningListener getBorderCrossingWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native BorderCrossingWarningOptions getBorderCrossingWarningOptions();

    public native CameraBehavior getCameraBehavior();

    public native VisualNavigatorColors getColors();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native CurrentSituationLaneAssistanceViewListener getCurrentSituationLaneAssistanceViewListener();

    public native LocationIndicator getCustomLocationIndicator();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native DangerZoneWarningListener getDangerZoneWarningListener();

    public native String getDebugGpxFilePath();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native DestinationReachedListener getDestinationReachedListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native EnvironmentalZoneWarningListener getEnvironmentalZoneWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native EventTextListener getEventTextListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native EventTextOptions getEventTextOptions();

    public native int getGuidanceFrameRate();

    public native InterpolatedLocationListener getInterpolatedLocationListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native JunctionViewLaneAssistanceListener getJunctionViewLaneAssistanceListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native LowSpeedZoneWarningListener getLowSpeedZoneWarningListener();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native Maneuver getManeuver(int i);

    public native double getManeuverArrowWidthFactor();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native ManeuverNotificationOptions getManeuverNotificationOptions();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native ManeuverNotificationTimingOptions getManeuverNotificationTimingOptions(TransportMode transportMode, TimingProfile timingProfile);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native ManeuverViewLaneAssistanceListener getManeuverViewLaneAssistanceListener();

    public native Map<MapMeasure, Double> getMeasureDependentWidth();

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

    public native int getRouteDrawOrder();

    public native DrawOrderType getRouteDrawOrderType();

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

    public native boolean isDebugModeEnabled();

    public native boolean isDynamicFrameRateEnabled();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native boolean isEnableTunnelExtrapolation();

    public native boolean isExtrapolationEnabled();

    public native boolean isLocationAccuracyVisualized();

    public native boolean isManeuverArrowsVisible();

    public native boolean isOffRoadDestinationVisible();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native boolean isPassthroughWaypointsHandlingEnabled();

    public native boolean isRendering();

    public native boolean isRouteProgressVisible();

    public native boolean isRouteVisible();

    public native boolean isTrafficOnRouteVisible();

    @Override // com.here.sdk.core.LocationListener
    public native void onLocationUpdated(Location location);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void repeatLastManeuverNotification();

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setBorderCrossingWarningListener(BorderCrossingWarningListener borderCrossingWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setBorderCrossingWarningOptions(BorderCrossingWarningOptions borderCrossingWarningOptions);

    public native void setCameraBehavior(CameraBehavior cameraBehavior);

    public native void setColors(VisualNavigatorColors visualNavigatorColors);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setCurrentSituationLaneAssistanceViewListener(CurrentSituationLaneAssistanceViewListener currentSituationLaneAssistanceViewListener);

    public native void setCustomLocationIndicator(LocationIndicator locationIndicator);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setCustomOption(String str, String str2);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setDangerZoneWarningListener(DangerZoneWarningListener dangerZoneWarningListener);

    public native void setDebugGpxFilePath(String str);

    public native void setDebugModeEnabled(boolean z);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setDestinationReachedListener(DestinationReachedListener destinationReachedListener);

    public native void setDynamicFrameRateEnabled(boolean z);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setEnableTunnelExtrapolation(boolean z);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setEnvironmentalZoneWarningListener(EnvironmentalZoneWarningListener environmentalZoneWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setEventTextListener(EventTextListener eventTextListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setEventTextOptions(EventTextOptions eventTextOptions);

    public native void setExtrapolationEnabled(boolean z);

    public native void setGuidanceFrameRate(int i);

    public native void setInterpolatedLocationListener(InterpolatedLocationListener interpolatedLocationListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setJunctionViewLaneAssistanceListener(JunctionViewLaneAssistanceListener junctionViewLaneAssistanceListener);

    public native void setLocationAccuracyVisualized(boolean z);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setLowSpeedZoneWarningListener(LowSpeedZoneWarningListener lowSpeedZoneWarningListener);

    public native void setManeuverArrowWidthFactor(double d);

    public native void setManeuverArrowsVisible(boolean z);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setManeuverNotificationOptions(ManeuverNotificationOptions maneuverNotificationOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native boolean setManeuverNotificationTimingOptions(TransportMode transportMode, TimingProfile timingProfile, ManeuverNotificationTimingOptions maneuverNotificationTimingOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setManeuverViewLaneAssistanceListener(ManeuverViewLaneAssistanceListener maneuverViewLaneAssistanceListener);

    public native void setMeasureDependentWidth(Map<MapMeasure, Double> map);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setMilestoneStatusListener(MilestoneStatusListener milestoneStatusListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setNavigableLocationListener(NavigableLocationListener navigableLocationListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setOffRoadDestinationReachedListener(OffRoadDestinationReachedListener offRoadDestinationReachedListener);

    public native void setOffRoadDestinationVisible(boolean z);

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

    public native void setRouteDrawOrder(int i);

    public native void setRouteDrawOrderType(DrawOrderType drawOrderType);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setRouteProgressListener(RouteProgressListener routeProgressListener);

    public native void setRouteProgressVisible(boolean z);

    public native void setRouteVisible(boolean z);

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

    public native void setTrafficOnRouteVisible(boolean z);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setTruckRestrictionsWarningListener(TruckRestrictionsWarningListener truckRestrictionsWarningListener);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native void setTruckRestrictionsWarningOptions(TruckRestrictionsWarningOptions truckRestrictionsWarningOptions);

    @Override // com.here.sdk.navigation.NavigatorInterface
    public native boolean setWarningNotificationDistances(WarningType warningType, WarningNotificationDistances warningNotificationDistances);

    public native void startRendering(MapViewBase mapViewBase);

    public native void stopRendering();

    public VisualNavigator() throws InstantiationErrorException {
        this(make(), null);
        cacheThisInstance();
    }

    public VisualNavigator(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), null);
        cacheThisInstance();
    }

    protected VisualNavigator(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.VisualNavigator.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VisualNavigator.disposeNativeHandle(j2);
            }
        });
    }
}
