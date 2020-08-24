package com.luta.models;

public class AcAuditReportModel {
    private int cooling_capacity_tons;
    private int cooling_capacity_btu_hr;
    private int full_load_cooling_hours;
    private int existing_energy_usage;
    private int new_energy_usage;
    private int energy_reduction;
    private int electricity_cost;
    private int ghg_emissions_cost;
    private int savings;
    private int ghg_emission_reduction;
    private int equivalent_to_number_of_trees;


    public AcAuditReportModel(int cooling_capacity_tons, int cooling_capacity_btu_hr, int full_load_cooling_hours, int existing_energy_usage, int new_energy_usage, int energy_reduction, int electricity_cost, int ghg_emissions_cost, int savings, int ghg_emission_reduction, int equivalent_to_number_of_trees) {
        this.cooling_capacity_tons = cooling_capacity_tons;
        this.cooling_capacity_btu_hr = cooling_capacity_btu_hr;
        this.full_load_cooling_hours = full_load_cooling_hours;
        this.existing_energy_usage = existing_energy_usage;
        this.new_energy_usage = new_energy_usage;
        this.energy_reduction = energy_reduction;
        this.electricity_cost = electricity_cost;
        this.ghg_emissions_cost = ghg_emissions_cost;
        this.savings = savings;
        this.ghg_emission_reduction = ghg_emission_reduction;
        this.equivalent_to_number_of_trees = equivalent_to_number_of_trees;
    }
}
