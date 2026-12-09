package com.here.sdk.routing;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class IsolineOptions {
    public Calculation calculationOptions;
    public CarOptions carOptions;
    public EVCarOptions evCarOptions;
    public EVTruckOptions evTruckOptions;
    public RoutingOptions routingOptions;
    public TruckOptions truckOptions;

    private static native IsolineOptions make(Calculation calculation, CarOptions carOptions);

    private static native IsolineOptions make(Calculation calculation, EVCarOptions eVCarOptions);

    private static native IsolineOptions make(Calculation calculation, EVTruckOptions eVTruckOptions);

    private static native IsolineOptions make(Calculation calculation, RoutingOptions routingOptions);

    private static native IsolineOptions make(Calculation calculation, TruckOptions truckOptions);

    public static final class Calculation {
        public IsolineCalculationMode isolineCalculationMode;
        public RoutePlaceDirection isolineDirection;
        public Integer maxPoints;
        public IsolineRangeType rangeType;
        public List<Integer> rangeValues;

        private static native Calculation make(IsolineRangeType isolineRangeType, List<Integer> list);

        private static native Calculation make(IsolineRangeType isolineRangeType, List<Integer> list, IsolineCalculationMode isolineCalculationMode);

        private static native Calculation make(IsolineRangeType isolineRangeType, List<Integer> list, IsolineCalculationMode isolineCalculationMode, Integer num, RoutePlaceDirection routePlaceDirection);

        private static native Calculation make(IsolineRangeType isolineRangeType, List<Integer> list, RoutePlaceDirection routePlaceDirection);

        public Calculation(IsolineRangeType isolineRangeType, List<Integer> list) {
            Calculation calculationMake = make(isolineRangeType, list);
            this.rangeType = calculationMake.rangeType;
            this.rangeValues = calculationMake.rangeValues;
            this.isolineCalculationMode = calculationMake.isolineCalculationMode;
            this.maxPoints = calculationMake.maxPoints;
            this.isolineDirection = calculationMake.isolineDirection;
        }

        public Calculation(IsolineRangeType isolineRangeType, List<Integer> list, RoutePlaceDirection routePlaceDirection) {
            Calculation calculationMake = make(isolineRangeType, list, routePlaceDirection);
            this.rangeType = calculationMake.rangeType;
            this.rangeValues = calculationMake.rangeValues;
            this.isolineCalculationMode = calculationMake.isolineCalculationMode;
            this.maxPoints = calculationMake.maxPoints;
            this.isolineDirection = calculationMake.isolineDirection;
        }

        public Calculation(IsolineRangeType isolineRangeType, List<Integer> list, IsolineCalculationMode isolineCalculationMode) {
            Calculation calculationMake = make(isolineRangeType, list, isolineCalculationMode);
            this.rangeType = calculationMake.rangeType;
            this.rangeValues = calculationMake.rangeValues;
            this.isolineCalculationMode = calculationMake.isolineCalculationMode;
            this.maxPoints = calculationMake.maxPoints;
            this.isolineDirection = calculationMake.isolineDirection;
        }

        public Calculation(IsolineRangeType isolineRangeType, List<Integer> list, IsolineCalculationMode isolineCalculationMode, Integer num, RoutePlaceDirection routePlaceDirection) {
            Calculation calculationMake = make(isolineRangeType, list, isolineCalculationMode, num, routePlaceDirection);
            this.rangeType = calculationMake.rangeType;
            this.rangeValues = calculationMake.rangeValues;
            this.isolineCalculationMode = calculationMake.isolineCalculationMode;
            this.maxPoints = calculationMake.maxPoints;
            this.isolineDirection = calculationMake.isolineDirection;
        }
    }

    public IsolineOptions(Calculation calculation, CarOptions carOptions) {
        IsolineOptions isolineOptionsMake = make(calculation, carOptions);
        this.calculationOptions = isolineOptionsMake.calculationOptions;
        this.carOptions = isolineOptionsMake.carOptions;
        this.truckOptions = isolineOptionsMake.truckOptions;
        this.evCarOptions = isolineOptionsMake.evCarOptions;
        this.evTruckOptions = isolineOptionsMake.evTruckOptions;
        this.routingOptions = isolineOptionsMake.routingOptions;
    }

    public IsolineOptions(Calculation calculation, TruckOptions truckOptions) {
        IsolineOptions isolineOptionsMake = make(calculation, truckOptions);
        this.calculationOptions = isolineOptionsMake.calculationOptions;
        this.carOptions = isolineOptionsMake.carOptions;
        this.truckOptions = isolineOptionsMake.truckOptions;
        this.evCarOptions = isolineOptionsMake.evCarOptions;
        this.evTruckOptions = isolineOptionsMake.evTruckOptions;
        this.routingOptions = isolineOptionsMake.routingOptions;
    }

    public IsolineOptions(Calculation calculation, EVCarOptions eVCarOptions) {
        IsolineOptions isolineOptionsMake = make(calculation, eVCarOptions);
        this.calculationOptions = isolineOptionsMake.calculationOptions;
        this.carOptions = isolineOptionsMake.carOptions;
        this.truckOptions = isolineOptionsMake.truckOptions;
        this.evCarOptions = isolineOptionsMake.evCarOptions;
        this.evTruckOptions = isolineOptionsMake.evTruckOptions;
        this.routingOptions = isolineOptionsMake.routingOptions;
    }

    public IsolineOptions(Calculation calculation, EVTruckOptions eVTruckOptions) {
        IsolineOptions isolineOptionsMake = make(calculation, eVTruckOptions);
        this.calculationOptions = isolineOptionsMake.calculationOptions;
        this.carOptions = isolineOptionsMake.carOptions;
        this.truckOptions = isolineOptionsMake.truckOptions;
        this.evCarOptions = isolineOptionsMake.evCarOptions;
        this.evTruckOptions = isolineOptionsMake.evTruckOptions;
        this.routingOptions = isolineOptionsMake.routingOptions;
    }

    public IsolineOptions(Calculation calculation, RoutingOptions routingOptions) {
        IsolineOptions isolineOptionsMake = make(calculation, routingOptions);
        this.calculationOptions = isolineOptionsMake.calculationOptions;
        this.carOptions = isolineOptionsMake.carOptions;
        this.truckOptions = isolineOptionsMake.truckOptions;
        this.evCarOptions = isolineOptionsMake.evCarOptions;
        this.evTruckOptions = isolineOptionsMake.evTruckOptions;
        this.routingOptions = isolineOptionsMake.routingOptions;
    }
}
