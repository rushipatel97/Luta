package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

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
    public double existing_furance;
    public int new_furance;
    public int current_emmissions_cost;
    public int new_furnace_cost;
    public int savings_cost;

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
        existing_furance = Commons.getJsonDouble(jsonObject, "existing_furance");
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
        dest.writeDouble(this.existing_furance);
        dest.writeInt(this.new_furance);
        dest.writeInt(this.current_emmissions_cost);
        dest.writeInt(this.new_furnace_cost);
        dest.writeInt(this.savings_cost);
    }

    public void readFromParcel(Parcel source) {
        this.gas_cost = source.readDouble();
        this.typical_average_house_gas_consumption = source.readInt();
        this.typical_portion_of_gas_uses_for_space_heating_percentage = source.readInt();
        this.natural_gas_carbon_content = source.readInt();
        this.co2_sequestration_per_tree_per_year = source.readInt();
        this.report_efficiency_percentage = source.readInt();
        this.new_furance_efficiency = source.readInt();
        this.gas_consumtion_reduction = source.readInt();
        this.savings = source.readInt();
        this.ghg_reduction = source.readInt();
        this.equivalent_to_number_of_trees = source.readInt();
        this.existing_furance = source.readDouble();
        this.new_furance = source.readInt();
        this.current_emmissions_cost = source.readInt();
        this.new_furnace_cost = source.readInt();
        this.savings_cost = source.readInt();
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
        this.existing_furance = in.readDouble();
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
