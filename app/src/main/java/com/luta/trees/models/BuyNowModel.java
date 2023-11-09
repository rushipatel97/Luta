package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class BuyNowModel implements Parcelable {

    public String name;
    public String emailaddress;
    public String phonenumber;
    public String first;
    public String former_name;
    public String gender;
    public String last;
    public String marital_status;
    public String middle;
    public String title;
    public String type;
    public String billing_name;
    public String billing_street;
    public String billing_apt;
    public String billing_country;
    public String billing_state;
    public String billing_city;
    public String billing_postal_code;
    public String card_name;
    public String card_number;
    public String card_exp_month;
    public String card_exp_year;
    public String card_cvv;
    public int quantity;
    public Double amount;
    public int number_of_trees;
    public int fk_donation_id;

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.emailaddress);
        dest.writeString(this.phonenumber);
        dest.writeString(this.first);
        dest.writeString(this.former_name);
        dest.writeString(this.gender);
        dest.writeString(this.last);
        dest.writeString(this.marital_status);
        dest.writeString(this.middle);
        dest.writeString(this.title);
        dest.writeString(this.type);
        dest.writeString(this.billing_name);
        dest.writeString(this.billing_street);
        dest.writeString(this.billing_apt);
        dest.writeString(this.billing_country);
        dest.writeString(this.billing_state);
        dest.writeString(this.billing_city);
        dest.writeString(this.billing_postal_code);
        dest.writeString(this.card_name);
        dest.writeString(this.card_number);
        dest.writeString(this.card_exp_month);
        dest.writeString(this.card_exp_year);
        dest.writeString(this.card_cvv);
        dest.writeInt(this.quantity);
        dest.writeInt(this.fk_donation_id);
        dest.writeInt(this.number_of_trees);
        dest.writeDouble(this.amount);
    }

    public void readFromParcel(Parcel source) {
        this.name = source.readString();
        this.emailaddress = source.readString();
        this.phonenumber = source.readString();
        this.first = source.readString();
        this.former_name = source.readString();
        this.gender = source.readString();
        this.last = source.readString();
        this.marital_status = source.readString();
        this.middle = source.readString();
        this.title = source.readString();
        this.type = source.readString();
        this.billing_name = source.readString();
        this.billing_street = source.readString();
        this.billing_apt = source.readString();
        this.billing_country = source.readString();
        this.billing_state = source.readString();
        this.billing_city = source.readString();
        this.billing_postal_code = source.readString();
        this.card_name = source.readString();
        this.card_number = source.readString();
        this.card_exp_month = source.readString();
        this.card_exp_year = source.readString();
        this.card_cvv = source.readString();
        this.quantity = source.readInt();
        this.fk_donation_id = source.readInt();
        this.number_of_trees = source.readInt();
        this.amount = source.readDouble();
    }

    public BuyNowModel() {
    }

    protected BuyNowModel(Parcel in) {
        this.name = in.readString();
        this.emailaddress = in.readString();
        this.phonenumber = in.readString();
        this.first = in.readString();
        this.former_name = in.readString();
        this.gender = in.readString();
        this.last = in.readString();
        this.marital_status = in.readString();
        this.middle = in.readString();
        this.title = in.readString();
        this.type = in.readString();
        this.billing_name = in.readString();
        this.billing_street = in.readString();
        this.billing_apt = in.readString();
        this.billing_country = in.readString();
        this.billing_state = in.readString();
        this.billing_city = in.readString();
        this.billing_postal_code = in.readString();
        this.card_name = in.readString();
        this.card_number = in.readString();
        this.card_exp_month = in.readString();
        this.card_exp_year = in.readString();
        this.card_cvv = in.readString();
        this.quantity = in.readInt();
        this.fk_donation_id = in.readInt();
        this.number_of_trees = in.readInt();
        this.amount = in.readDouble();
    }

    public static final Creator<BuyNowModel> CREATOR = new Creator<BuyNowModel>() {
        @Override
        public BuyNowModel createFromParcel(Parcel source) {
            return new BuyNowModel(source);
        }

        @Override
        public BuyNowModel[] newArray(int size) {
            return new BuyNowModel[size];
        }
    };
}