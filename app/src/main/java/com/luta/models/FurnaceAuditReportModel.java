package com.luta.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonObject;
import com.luta.utils.Commons;

public class FurnaceAuditReportModel implements Parcelable {

    public double gas_cost;
    public int typical_average_house_gas_consumption;
    public int typical_portion_of_gas_uses_for_space_heating_percentage;
    public int natural_gas_carbon_content;
    public int co2_sequestration_per_tree_per_year;
    public int report_efficiency_percentage;
    public int new_furance_efficiency;
    public int gas_consumtion_reduction;
    public int savings;
    public int ghg_reduction;
    public int equivalent_to_number_of_trees;
    public int existing_furance;
    public int new_furance;
    public int current_emmissions_cost;
    public int new_furnace_cost;
    public int savings_cost;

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
        gas_cost = Commons.getJsonDouble(jsonObject, "gas_cost");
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
        current_emmissions_cost = Commons.getJsonInt(jsonObject, "current_emmissions_cost");
        new_furnace_cost = Commons.getJsonInt(jsonObject, "new_furnace_cost");
        savings_cost = Commons.getJsonInt(jsonObject, "savings_cost");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeDouble(this.gas_cost);
        dest.writeInt(this.typical_average_house_gas_consumption);
        dest.writeInt(this.typical_portion_of_gas_uses_for_space_heating_percentage);
        dest.writeInt(this.natural_gas_carbon_content);
        dest.writeInt(this.co2_sequestration_per_tree_per_year);
        dest.writeInt(this.report_efficiency_percentage);
        dest.writeInt(this.new_furance_efficiency);
        dest.writeInt(this.gas_consumtion_reduction);
        dest.writeInt(this.savings);
        dest.writeInt(this.ghg_reduction);
        dest.writeInt(this.equivalent_to_number_of_trees);
        dest.writeInt(this.existing_furance);
        dest.writeInt(this.new_furance);
        dest.writeInt(this.current_emmissions_cost);
        dest.writeInt(this.new_furnace_cost);
        dest.writeInt(this.savings_cost);
    }

    protected FurnaceAuditReportModel(Parcel in) {
        this.gas_cost = in.readDouble();
        this.typical_average_house_gas_consumption = in.readInt();
        this.typical_portion_of_gas_uses_for_space_heating_percentage = in.readInt();
        this.natural_gas_carbon_content = in.readInt();
        this.co2_sequestration_per_tree_per_year = in.readInt();
        this.report_efficiency_percentage = in.readInt();
        this.new_furance_efficiency = in.readInt();
        this.gas_consumtion_reduction = in.readInt();
        this.savings = in.readInt();
        this.ghg_reduction = in.readInt();
        this.equivalent_to_number_of_trees = in.readInt();
        this.existing_furance = in.readInt();
        this.new_furance = in.readInt();
        this.current_emmissions_cost = in.readInt();
        this.new_furnace_cost = in.readInt();
        this.savings_cost = in.readInt();
    }

    public static final Creator<FurnaceAuditReportModel> CREATOR = new Creator<FurnaceAuditReportModel>() {
        @Override
        public FurnaceAuditReportModel createFromParcel(Parcel source) {
            return new FurnaceAuditReportModel(source);
        }

        @Override
        public FurnaceAuditReportModel[] newArray(int size) {
            return new FurnaceAuditReportModel[size];
        }
    };
}
