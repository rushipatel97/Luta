package com.luta.models;

public class VincentricGasEvCostModel {
    private int TrimID1;
    private int TrimId2;
    private String AnnualMileage;
    private String LifeCyclePeriod;
    private String State;

    public VincentricGasEvCostModel(int trimID1, int trimId2, String annualMileage, String lifeCyclePeriod, String state) {
        TrimID1 = trimID1;
        TrimId2 = trimId2;
        AnnualMileage = annualMileage;
        LifeCyclePeriod = lifeCyclePeriod;
        State = state;
    }
}
