package com.luta.models;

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
}
