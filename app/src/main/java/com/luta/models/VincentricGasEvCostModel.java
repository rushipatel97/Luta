package com.luta.models;

public class VincentricGasEvCostModel {
    public int TrimID1;
    public int TrimId2;
    public String AnnualMileage;
    public String LifeCyclePeriod;
    public String State;

    public VincentricGasEvCostModel(int trimID1, int trimId2, String annualMileage, String lifeCyclePeriod, String state) {
        TrimID1 = trimID1;
        TrimId2 = trimId2;
        AnnualMileage = annualMileage;
        LifeCyclePeriod = lifeCyclePeriod;
        State = state;
    }
}
