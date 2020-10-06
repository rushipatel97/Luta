package com.luta.models;

import com.google.gson.JsonObject;
import com.luta.utils.Commons;

public class FurnaceAuditReportModel {
    private int gas_cost;
    private int typical_average_house_gas_consumption;
    private int typical_portion_of_gas_uses_for_space_heating_percentage;
    private int natural_gas_carbon_content;
    private int co2_sequestration_per_tree_per_year;
    private int report_efficiency_percentage;
    private int new_furance_efficiency;
    private int gas_consumtion_reduction;
    private int savings;
    private int ghg_reduction;
    private int equivalent_to_number_of_trees;
    private int existing_furance;
    private int new_furance;

    public FurnaceAuditReportModel(int gas_cost, int typical_average_house_gas_consumption, int typical_portion_of_gas_uses_for_space_heating_percentage, int natural_gas_carbon_content, int co2_sequestration_per_tree_per_year, int report_efficiency_percentage, int new_furance_efficiency, int gas_consumtion_reduction, int savings, int ghg_reduction, int equivalent_to_number_of_trees, int existing_furance, int new_furance) {
        this.gas_cost = gas_cost;
        this.typical_average_house_gas_consumption = typical_average_house_gas_consumption;
        this.typical_portion_of_gas_uses_for_space_heating_percentage = typical_portion_of_gas_uses_for_space_heating_percentage;
        this.natural_gas_carbon_content = natural_gas_carbon_content;
        this.co2_sequestration_per_tree_per_year = co2_sequestration_per_tree_per_year;
        this.report_efficiency_percentage = report_efficiency_percentage;
        this.new_furance_efficiency = new_furance_efficiency;
        this.gas_consumtion_reduction = gas_consumtion_reduction;
        this.savings = savings;
        this.ghg_reduction = ghg_reduction;
        this.equivalent_to_number_of_trees = equivalent_to_number_of_trees;
        this.existing_furance = existing_furance;
        this.new_furance = new_furance;
    }

    public FurnaceAuditReportModel() {

    }

    public void decodeJson(JsonObject jsonObject) {
        gas_cost = Commons.getJsonInt(jsonObject, "gas_cost");
        typical_average_house_gas_consumption = Commons.getJsonInt(jsonObject, "typical_average_house_gas_consumption");
        typical_portion_of_gas_uses_for_space_heating_percentage = Commons.getJsonInt(jsonObject, "typical_portion_of_gas_uses_for_space_heating_percentage");
        natural_gas_carbon_content = Commons.getJsonInt(jsonObject, "natural_gas_carbon_content");
        co2_sequestration_per_tree_per_year = Commons.getJsonInt(jsonObject, "co2_sequestration_per_tree_per_year");
        report_efficiency_percentage = Commons.getJsonInt(jsonObject, "report_efficiency_percentage");
        new_furance_efficiency = Commons.getJsonInt(jsonObject, "new_furance_efficiency");
        gas_consumtion_reduction = Commons.getJsonInt(jsonObject, "gas_consumtion_reduction");
        savings = Commons.getJsonInt(jsonObject, "savings");
        ghg_reduction = Commons.getJsonInt(jsonObject, "ghg_reduction");
        equivalent_to_number_of_trees = Commons.getJsonInt(jsonObject, "equivalent_to_number_of_trees");
        existing_furance = Commons.getJsonInt(jsonObject, "existing_furance");
        new_furance = Commons.getJsonInt(jsonObject, "new_furance");
    }
}
