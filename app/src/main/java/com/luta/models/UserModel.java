package com.luta.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

import static com.luta.models.UserCategoryInfoModel.userCategoryInfoModels;

public class UserModel implements Parcelable {

    public int id;
    public String full_name;
    public String username;
    public String email_address;
    public String password;
    public String profile_image;
    public String city;
    public String province;
    public String postalcode;
    public int rewards_points;
    public String air_mile_collector_number;
    public int daily_avarage_ghg;
    public int number_of_engagement_count;
    public int avg_ghg_emission_per_kilometer;
    public int total_kilometers;
    public int refer_user_id;
    public int isUserMuteByYou;
    public int isFollowingByYou;
    public UserCarModel carModel;
    public ArrayList<UserCategoryInfoModel> userCategoryInfo = new ArrayList<>();

    public UserModel(int id, String full_name, String username, String email_address, String password, String profile_image, String city, String province, String postalcode, int rewards_points, String air_mile_collector_number, int daily_avarage_ghg, int number_of_engagement_count, int avg_ghg_emission_per_kilometer, int total_kilometers, int refer_user_id) {
        this.id = id;
        this.full_name = full_name;
        this.username = username;
        this.email_address = email_address;
        this.password = password;
        this.profile_image = profile_image;
        this.city = city;
        this.province = province;
        this.postalcode = postalcode;
        this.rewards_points = rewards_points;
        this.air_mile_collector_number = air_mile_collector_number;
        this.daily_avarage_ghg = daily_avarage_ghg;
        this.number_of_engagement_count = number_of_engagement_count;
        this.avg_ghg_emission_per_kilometer = avg_ghg_emission_per_kilometer;
        this.total_kilometers = total_kilometers;
        this.refer_user_id = refer_user_id;
    }

    public UserModel() {

    }

    public static UserModel getUserModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            UserModel userModel = new UserModel();
            userModel.decodeJson(jsonElement.getAsJsonObject());
            return userModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        full_name = Commons.getJsonString(jsonObject, "full_name");
        username = Commons.getJsonString(jsonObject, "username");
        email_address = Commons.getJsonString(jsonObject, "email_address");
        password = Commons.getJsonString(jsonObject, "password");
        profile_image = Commons.getJsonString(jsonObject, "profile_image");
        city = Commons.getJsonString(jsonObject, "city");
        province = Commons.getJsonString(jsonObject, "province");
        postalcode = Commons.getJsonString(jsonObject, "postalcode");
        rewards_points = Commons.getJsonInt(jsonObject, "rewards_points");
        air_mile_collector_number = Commons.getJsonString(jsonObject, "air_mile_collector_number");
        daily_avarage_ghg = Commons.getJsonInt(jsonObject, "daily_avarage_ghg");
        number_of_engagement_count = Commons.getJsonInt(jsonObject, "number_of_engagement_count");
        avg_ghg_emission_per_kilometer = Commons.getJsonInt(jsonObject, "avg_ghg_emission_per_kilometer");
        total_kilometers = Commons.getJsonInt(jsonObject, "total_kilometers");
        refer_user_id = Commons.getJsonInt(jsonObject, "refer_user_id");
        isUserMuteByYou = Commons.getJsonInt(jsonObject, "isUserMuteByYou");
        isFollowingByYou = Commons.getJsonInt(jsonObject, "isFollowingByYou");

        JsonObject carInfo = Commons.getJsonObject(jsonObject, "userCarInfo");

        if (carInfo != null){
            carModel = UserCarModel.userCarModel(carInfo);
        }

        userCategoryInfo = new ArrayList<>();
        userCategoryInfo = userCategoryInfoModels(jsonObject.get("userCategoryInfo").getAsJsonArray());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeString(this.full_name);
        dest.writeString(this.username);
        dest.writeString(this.email_address);
        dest.writeString(this.password);
        dest.writeString(this.profile_image);
        dest.writeString(this.city);
        dest.writeString(this.province);
        dest.writeString(this.postalcode);
        dest.writeInt(this.rewards_points);
        dest.writeString(this.air_mile_collector_number);
        dest.writeInt(this.daily_avarage_ghg);
        dest.writeInt(this.number_of_engagement_count);
        dest.writeInt(this.avg_ghg_emission_per_kilometer);
        dest.writeInt(this.total_kilometers);
        dest.writeInt(this.refer_user_id);
        dest.writeInt(this.isUserMuteByYou);
        dest.writeInt(this.isFollowingByYou);
        dest.writeParcelable(this.carModel, flags);
        dest.writeTypedList(this.userCategoryInfo);
    }

    protected UserModel(Parcel in) {
        this.id = in.readInt();
        this.full_name = in.readString();
        this.username = in.readString();
        this.email_address = in.readString();
        this.password = in.readString();
        this.profile_image = in.readString();
        this.city = in.readString();
        this.province = in.readString();
        this.postalcode = in.readString();
        this.rewards_points = in.readInt();
        this.air_mile_collector_number = in.readString();
        this.daily_avarage_ghg = in.readInt();
        this.number_of_engagement_count = in.readInt();
        this.avg_ghg_emission_per_kilometer = in.readInt();
        this.total_kilometers = in.readInt();
        this.refer_user_id = in.readInt();
        this.isUserMuteByYou = in.readInt();
        this.isFollowingByYou = in.readInt();
        this.carModel = in.readParcelable(UserCarModel.class.getClassLoader());
        this.userCategoryInfo = in.createTypedArrayList(UserCategoryInfoModel.CREATOR);
    }

    public static final Creator<UserModel> CREATOR = new Creator<UserModel>() {
        @Override
        public UserModel createFromParcel(Parcel source) {
            return new UserModel(source);
        }

        @Override
        public UserModel[] newArray(int size) {
            return new UserModel[size];
        }
    };
}