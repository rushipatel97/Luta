package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

public class AcAuditReportModel implements Parcelable {

    public int cooling_capacity_tons;
    public int cooling_capacity_btu_hr;
    public int full_load_cooling_hours;
    public int existing_energy_usage;
    public int new_energy_usage;
    public int energy_reduction;
    public int electricity_cost;
    public int ghg_emissions_cost;
    public int savings;
    public int ghg_emission_reduction;
    public double equivalent_to_number_of_trees;
    public double equivalent_to_number_of_trees_old;
    public double existing_emmission;
    public int new_emmission;
    public int savings_emmission;
    public int current_emmissions_cost;
    public int new_ac_cost;
    public int savings_cost;
    public double co2_emissions;

    public AcAuditReportModel() {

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
        equivalent_to_number_of_trees = Commons.getJsonDouble(jsonObject, "equivalent_to_number_of_trees");
        equivalent_to_number_of_trees_old = Commons.getJsonDouble(jsonObject, "equivalent_to_number_of_trees_old");
        existing_emmission = Commons.getJsonDouble(jsonObject, "existing_emmission");
        new_emmission = Commons.getJsonInt(jsonObject, "new_emmission");
        savings_emmission = Commons.getJsonInt(jsonObject, "savings_emmission");
        current_emmissions_cost = Commons.getJsonInt(jsonObject, "current_emmissions_cost");
        new_ac_cost = Commons.getJsonInt(jsonObject, "new_ac_cost");
        savings_cost = Commons.getJsonInt(jsonObject, "savings_cost");

        co2_emissions = 0;
        /*JsonObject ac_calculator = Commons.getJsonObject(jsonObject, "ac_calculator");
        if (ac_calculator != null){
            co2_emissions = Commons.getJsonDouble(ac_calculator, "co2_emissions");
        }*/
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.cooling_capacity_tons);
        dest.writeInt(this.cooling_capacity_btu_hr);
        dest.writeInt(this.full_load_cooling_hours);
        dest.writeInt(this.existing_energy_usage);
        dest.writeInt(this.new_energy_usage);
        dest.writeInt(this.energy_reduction);
        dest.writeInt(this.electricity_cost);
        dest.writeInt(this.ghg_emissions_cost);
        dest.writeInt(this.savings);
        dest.writeInt(this.ghg_emission_reduction);
        dest.writeDouble(this.equivalent_to_number_of_trees);
        dest.writeDouble(this.equivalent_to_number_of_trees_old);
        dest.writeDouble(this.existing_emmission);
        dest.writeInt(this.new_emmission);
        dest.writeInt(this.savings_emmission);
        dest.writeInt(this.current_emmissions_cost);
        dest.writeInt(this.new_ac_cost);
        dest.writeInt(this.savings_cost);
        dest.writeDouble(this.co2_emissions);
    }

    public void readFromParcel(Parcel source) {
        this.cooling_capacity_tons = source.readInt();
        this.cooling_capacity_btu_hr = source.readInt();
        this.full_load_cooling_hours = source.readInt();
        this.existing_energy_usage = source.readInt();
        this.new_energy_usage = source.readInt();
        this.energy_reduction = source.readInt();
        this.electricity_cost = source.readInt();
        this.ghg_emissions_cost = source.readInt();
        this.savings = source.readInt();
        this.ghg_emission_reduction = source.readInt();
        this.equivalent_to_number_of_trees = source.readDouble();
        this.equivalent_to_number_of_trees_old = source.readDouble();
        this.existing_emmission = source.readDouble();
        this.new_emmission = source.readInt();
        this.savings_emmission = source.readInt();
        this.current_emmissions_cost = source.readInt();
        this.new_ac_cost = source.readInt();
        this.savings_cost = source.readInt();
        this.co2_emissions = source.readDouble();
    }

    protected AcAuditReportModel(Parcel in) {
        this.cooling_capacity_tons = in.readInt();
        this.cooling_capacity_btu_hr = in.readInt();
        this.full_load_cooling_hours = in.readInt();
        this.existing_energy_usage = in.readInt();
        this.new_energy_usage = in.readInt();
        this.energy_reduction = in.readInt();
        this.electricity_cost = in.readInt();
        this.ghg_emissions_cost = in.readInt();
        this.savings = in.readInt();
        this.ghg_emission_reduction = in.readInt();
        this.equivalent_to_number_of_trees = in.readDouble();
        this.equivalent_to_number_of_trees_old = in.readDouble();
        this.existing_emmission = in.readDouble();
        this.new_emmission = in.readInt();
        this.savings_emmission = in.readInt();
        this.current_emmissions_cost = in.readInt();
        this.new_ac_cost = in.readInt();
        this.savings_cost = in.readInt();
        this.co2_emissions = in.readDouble();
    }

    public static final Creator<AcAuditReportModel> CREATOR = new Creator<AcAuditReportModel>() {
        @Override
        public AcAuditReportModel createFromParcel(Parcel source) {
            return new AcAuditReportModel(source);
        }

        @Override
        public AcAuditReportModel[] newArray(int size) {
            return new AcAuditReportModel[size];
        }
    };
}