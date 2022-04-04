package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

public class VincentricGasEvCostModel implements Parcelable {

    public int TrimID1;
    public int TrimId2;
    public String AnnualMileage;
    public String LifeCyclePeriod;
    public String State;

    public VincentricGasEvCostModel(int trimID1, int trimId2, String annualMileage/*,
                                    String lifeCyclePeriod*/, String state) {
        TrimID1 = trimID1;
        TrimId2 = trimId2;
        AnnualMileage = annualMileage;
        /*LifeCyclePeriod = lifeCyclePeriod;*/
        State = state;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.TrimID1);
        dest.writeInt(this.TrimId2);
        dest.writeString(this.AnnualMileage);
        dest.writeString(this.LifeCyclePeriod);
        dest.writeString(this.State);
    }

    protected VincentricGasEvCostModel(Parcel in) {
        this.TrimID1 = in.readInt();
        this.TrimId2 = in.readInt();
        this.AnnualMileage = in.readString();
        this.LifeCyclePeriod = in.readString();
        this.State = in.readString();
    }

    public static final Creator<VincentricGasEvCostModel> CREATOR = new Creator<VincentricGasEvCostModel>() {
        @Override
        public VincentricGasEvCostModel createFromParcel(Parcel source) {
            return new VincentricGasEvCostModel(source);
        }

        @Override
        public VincentricGasEvCostModel[] newArray(int size) {
            return new VincentricGasEvCostModel[size];
        }
    };
}
