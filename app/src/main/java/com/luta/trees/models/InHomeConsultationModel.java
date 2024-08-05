package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class InHomeConsultationModel implements Parcelable {
    public int id;
    public int fk_user_id;
    public String name;
    public String email;
    public String address_line_1;
    public String address_line_2;
    public String city;
    public String province;
    public String postal_code;
    public String phone_number;
    public String message;
    public String best_time_to_contact;
    public String like_to_be_contacted;
    public String consultation_type;

    public InHomeConsultationModel(int id, String name, String email, String address_line_1, String address_line_2, String province, String postal_code, String phone_number, String best_time_to_contact, String like_to_be_contacted) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address_line_1 = address_line_1;
        this.address_line_2 = address_line_2;
        this.province = province;
        this.postal_code = postal_code;
        this.phone_number = phone_number;
        this.best_time_to_contact = best_time_to_contact;
        this.like_to_be_contacted = like_to_be_contacted;
    }

    public InHomeConsultationModel(int fk_user_id, String name, String email, String address_line_1, String city, String province, String postal_code, String phone_number, String message) {
        this.fk_user_id = fk_user_id;
        this.name = name;
        this.email = email;
        this.address_line_1 = address_line_1;
        this.city = city;
        this.province = province;
        this.postal_code = postal_code;
        this.phone_number = phone_number;
        this.message = message;
    }

    public InHomeConsultationModel() {

    }

    public static ArrayList<InHomeConsultationModel> inHomeConsultationModels(JsonElement jsonElement) {
        ArrayList<InHomeConsultationModel> inHomeConsultationModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                InHomeConsultationModel inHomeConsultationModel = new InHomeConsultationModel();
                inHomeConsultationModel.decodeJson(j);
                inHomeConsultationModels.add(inHomeConsultationModel);
            }
        }
        return inHomeConsultationModels;

    }


    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        name = Commons.getJsonString(jsonObject, "name");
        email = Commons.getJsonString(jsonObject, "email");
        address_line_1 = Commons.getJsonString(jsonObject, "address_line_1");
        address_line_2 = Commons.getJsonString(jsonObject, "address_line_2");
        city = Commons.getJsonString(jsonObject, "city");
        province = Commons.getJsonString(jsonObject, "province");
        postal_code = Commons.getJsonString(jsonObject, "postal_code");
        phone_number = Commons.getJsonString(jsonObject, "phone_number");
        best_time_to_contact = Commons.getJsonString(jsonObject, "best_time_to_contact");
        like_to_be_contacted = Commons.getJsonString(jsonObject, "like_to_be_contacted");
        message = Commons.getJsonString(jsonObject, "message");
        consultation_type = Commons.getJsonString(jsonObject, "consultation_type");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fk_user_id);
        dest.writeString(this.name);
        dest.writeString(this.email);
        dest.writeString(this.address_line_1);
        dest.writeString(this.address_line_2);
        dest.writeString(this.city);
        dest.writeString(this.province);
        dest.writeString(this.postal_code);
        dest.writeString(this.phone_number);
        dest.writeString(this.best_time_to_contact);
        dest.writeString(this.like_to_be_contacted);
        dest.writeString(this.message);
        dest.writeString(this.consultation_type);
    }

    protected InHomeConsultationModel(Parcel in) {
        this.id = in.readInt();
        this.fk_user_id = in.readInt();
        this.name = in.readString();
        this.email = in.readString();
        this.address_line_1 = in.readString();
        this.address_line_2 = in.readString();
        this.city = in.readString();
        this.province = in.readString();
        this.postal_code = in.readString();
        this.phone_number = in.readString();
        this.best_time_to_contact = in.readString();
        this.like_to_be_contacted = in.readString();
        this.message = in.readString();
        this.consultation_type = in.readString();
    }

    public static final Parcelable.Creator<InHomeConsultationModel> CREATOR = new Parcelable.Creator<InHomeConsultationModel>() {
        @Override
        public InHomeConsultationModel createFromParcel(Parcel source) {
            return new InHomeConsultationModel(source);
        }

        @Override
        public InHomeConsultationModel[] newArray(int size) {
            return new InHomeConsultationModel[size];
        }
    };
}