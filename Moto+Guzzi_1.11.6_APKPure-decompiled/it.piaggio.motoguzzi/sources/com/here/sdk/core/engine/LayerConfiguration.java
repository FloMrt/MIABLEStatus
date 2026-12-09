package com.here.sdk.core.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class LayerConfiguration {
    public List<Feature> enabledFeatures;
    public List<Feature> implicitlyPrefetchedFeatures;
    List<Feature> onDemandImplicitlyPrefetchedFeatures;

    private static native LayerConfiguration fromFeatures(List<Feature> list);

    public enum Feature {
        DETAIL_RENDERING(0),
        NAVIGATION(1),
        OFFLINE_SEARCH(2),
        OFFLINE_ROUTING(3),
        RENDERING(4),
        TRUCK(5),
        LANDMARKS_3D(6),
        EV(7),
        TRUCK_SERVICE_ATTRIBUTES(8),
        FUEL_STATION_ATTRIBUTES(9),
        OFFLINE_BUS_ROUTING(10),
        JUNCTION_VIEW_3X4(11),
        JUNCTION_VIEW_16X9(12),
        JUNCTION_SIGN_3X4(13),
        JUNCTION_SIGN_3X5(14),
        JUNCTION_SIGN_4X3(15),
        JUNCTION_SIGN_5X3(16),
        JUNCTION_SIGN_16X9(17),
        TERRAIN(18),
        ADAS(19),
        EHORIZON(20),
        RDS_TRAFFIC(21);

        public final int value;

        Feature(int i) {
            this.value = i;
        }
    }

    public LayerConfiguration(List<Feature> list) {
        LayerConfiguration layerConfigurationFromFeatures = fromFeatures(list);
        this.enabledFeatures = layerConfigurationFromFeatures.enabledFeatures;
        this.implicitlyPrefetchedFeatures = layerConfigurationFromFeatures.implicitlyPrefetchedFeatures;
        this.onDemandImplicitlyPrefetchedFeatures = layerConfigurationFromFeatures.onDemandImplicitlyPrefetchedFeatures;
    }

    public LayerConfiguration() {
        this.enabledFeatures = new ArrayList(Arrays.asList(Feature.DETAIL_RENDERING, Feature.NAVIGATION, Feature.OFFLINE_SEARCH, Feature.OFFLINE_ROUTING, Feature.RENDERING, Feature.TRUCK));
        this.implicitlyPrefetchedFeatures = new ArrayList(Arrays.asList(Feature.DETAIL_RENDERING, Feature.NAVIGATION, Feature.OFFLINE_SEARCH, Feature.OFFLINE_ROUTING, Feature.RENDERING, Feature.TRUCK));
        this.onDemandImplicitlyPrefetchedFeatures = new ArrayList(Arrays.asList(Feature.DETAIL_RENDERING, Feature.NAVIGATION, Feature.OFFLINE_SEARCH, Feature.OFFLINE_ROUTING, Feature.RENDERING, Feature.TRUCK, Feature.LANDMARKS_3D, Feature.RDS_TRAFFIC, Feature.EV, Feature.TRUCK_SERVICE_ATTRIBUTES, Feature.FUEL_STATION_ATTRIBUTES, Feature.OFFLINE_BUS_ROUTING, Feature.JUNCTION_VIEW_3X4, Feature.JUNCTION_VIEW_16X9, Feature.JUNCTION_SIGN_3X4, Feature.JUNCTION_SIGN_3X5, Feature.JUNCTION_SIGN_4X3, Feature.JUNCTION_SIGN_5X3, Feature.JUNCTION_SIGN_16X9, Feature.TERRAIN, Feature.ADAS, Feature.EHORIZON));
    }

    public LayerConfiguration(List<Feature> list, List<Feature> list2) {
        this.enabledFeatures = list;
        this.implicitlyPrefetchedFeatures = list2;
        this.onDemandImplicitlyPrefetchedFeatures = new ArrayList(Arrays.asList(Feature.DETAIL_RENDERING, Feature.NAVIGATION, Feature.OFFLINE_SEARCH, Feature.OFFLINE_ROUTING, Feature.RENDERING, Feature.TRUCK, Feature.LANDMARKS_3D, Feature.RDS_TRAFFIC, Feature.EV, Feature.TRUCK_SERVICE_ATTRIBUTES, Feature.FUEL_STATION_ATTRIBUTES, Feature.OFFLINE_BUS_ROUTING, Feature.JUNCTION_VIEW_3X4, Feature.JUNCTION_VIEW_16X9, Feature.JUNCTION_SIGN_3X4, Feature.JUNCTION_SIGN_3X5, Feature.JUNCTION_SIGN_4X3, Feature.JUNCTION_SIGN_5X3, Feature.JUNCTION_SIGN_16X9, Feature.TERRAIN, Feature.ADAS, Feature.EHORIZON));
    }

    LayerConfiguration(List<Feature> list, List<Feature> list2, List<Feature> list3) {
        this.enabledFeatures = list;
        this.implicitlyPrefetchedFeatures = list2;
        this.onDemandImplicitlyPrefetchedFeatures = list3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LayerConfiguration)) {
            return false;
        }
        LayerConfiguration layerConfiguration = (LayerConfiguration) obj;
        return Objects.equals(this.enabledFeatures, layerConfiguration.enabledFeatures) && Objects.equals(this.implicitlyPrefetchedFeatures, layerConfiguration.implicitlyPrefetchedFeatures) && Objects.equals(this.onDemandImplicitlyPrefetchedFeatures, layerConfiguration.onDemandImplicitlyPrefetchedFeatures);
    }

    public int hashCode() {
        List<Feature> list = this.enabledFeatures;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<Feature> list2 = this.implicitlyPrefetchedFeatures;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<Feature> list3 = this.onDemandImplicitlyPrefetchedFeatures;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }
}
