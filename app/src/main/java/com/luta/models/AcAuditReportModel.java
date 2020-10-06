package com.luta.models;

import com.google.gson.JsonObject;
import com.luta.utils.Commons;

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


    public AcAuditReportModel() {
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

    public void decodeJson(JsonObject jsonObject) {
        cooling_capacity_tons = Commons.getJsonInt(jsonObject, "cooling_capacity_tons");
        cooling_capacity_btu_hr = Commons.getJsonInt(jsonObject, "cooling_capacity_btu_hr");
        full_load_cooling_hours = Commons.getJsonInt(jsonObject, "full_load_cooling_hours");
        existing_energy_usage = Commons.getJsonInt(jsonObject, "existing_energy_usage");
        new_energy_usage = Commons.getJsonInt(jsonObject, "new_energy_usage");
        energy_reduction = Commons.getJsonInt(jsonObject, "energy_reduction");
        electricity_cost = Commons.getJsonInt(jsonObject, "electricity_cost");
        ghg_emissions_cost = Commons.getJsonInt(jsonObject, "ghg_emissions_cost");
        savings = Commons.getJsonInt(jsonObject, "savings");
        ghg_emission_reduction = Commons.getJsonInt(jsonObject, "ghg_emission_reduction");
        equivalent_to_number_of_trees = Commons.getJsonInt(jsonObject, "equivalent_to_number_of_trees");

    }
}