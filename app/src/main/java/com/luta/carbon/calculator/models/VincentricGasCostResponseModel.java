package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class VincentricGasCostResponseModel implements Parcelable {

    public double Dep;
    public double EmissionsCO2TTW;
    public double EmissionsCO2WTT;
    public double EmissionsNOxWTT;
    public double EmissionsVOCWTT;
    public double Fees;
    public double Fin;
    public double Fuel;
    public double Ins;
    public double Maint;
    public double Rep;
    public int vc_Trimid;

    public static ArrayList<VincentricGasCostResponseModel> getGasCosting(JsonElement jsonElement) {
        ArrayList<VincentricGasCostResponseModel> nrCanAutoMobileAuditModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                VincentricGasCostResponseModel nrCanAutoMobileAuditModel = new VincentricGasCostResponseModel();
                nrCanAutoMobileAuditModel.decodeJson(j);
                nrCanAutoMobileAuditModels.add(nrCanAutoMobileAuditModel);
            }
        }
        return nrCanAutoMobileAuditModels;

    }

    private void decodeJson(JsonObject jsonObject) {
        Dep = Commons.getJsonDouble(jsonObject, "Dep");
        EmissionsCO2TTW = Commons.getJsonDouble(jsonObject, "EmissionsCO2TTW");
        EmissionsCO2WTT = Commons.getJsonDouble(jsonObject, "EmissionsCO2WTT");
        EmissionsNOxWTT = Commons.getJsonDouble(jsonObject, "EmissionsNOxWTT");
        EmissionsVOCWTT = Commons.getJsonDouble(jsonObject, "EmissionsVOCWTT");
        Fees = Commons.getJsonDouble(jsonObject, "Fees");
        Fin = Commons.getJsonDouble(jsonObject, "Fin");
        Fuel = Commons.getJsonDouble(jsonObject, "Fuel");
        Ins = Commons.getJsonDouble(jsonObject, "Ins");
        Maint = Commons.getJsonDouble(jsonObject, "Maint");
        Rep = Commons.getJsonDouble(jsonObject, "Rep");
        vc_Trimid = Commons.getJsonInt(jsonObject, "vc_Trimid");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeDouble(this.Dep);
        dest.writeDouble(this.EmissionsCO2TTW);
        dest.writeDouble(this.EmissionsCO2WTT);
        dest.writeDouble(this.EmissionsNOxWTT);
        dest.writeDouble(this.EmissionsVOCWTT);
        dest.writeDouble(this.Fees);
        dest.writeDouble(this.Fin);
        dest.writeDouble(this.Fuel);
        dest.writeDouble(this.Ins);
        dest.writeDouble(this.Maint);
        dest.writeDouble(this.Rep);
        dest.writeInt(this.vc_Trimid);
    }

    public VincentricGasCostResponseModel() {
    }

    protected VincentricGasCostResponseModel(Parcel in) {
        this.Dep = in.readDouble();
        this.EmissionsCO2TTW = in.readDouble();
        this.EmissionsCO2WTT = in.readDouble();
        this.EmissionsNOxWTT = in.readDouble();
        this.EmissionsVOCWTT = in.readDouble();
        this.Fees = in.readDouble();
        this.Fin = in.readDouble();
        this.Fuel = in.readDouble();
        this.Ins = in.readDouble();
        this.Maint = in.readDouble();
        this.Rep = in.readDouble();
        this.vc_Trimid = in.readInt();
    }

    public static final Creator<VincentricGasCostResponseModel> CREATOR = new Creator<VincentricGasCostResponseModel>() {
        @Override
        public VincentricGasCostResponseModel createFromParcel(Parcel source) {
            return new VincentricGasCostResponseModel(source);
        }

        @Override
        public VincentricGasCostResponseModel[] newArray(int size) {
            return new VincentricGasCostResponseModel[size];
        }
    };
}
