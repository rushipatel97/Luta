package com.luta.trees.models;

import static com.luta.trees.models.UserCategoryInfoModel.userCategoryInfoModels;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class UserModel implements Parcelable {

    public int id;
    public String full_name;
    public String username;
    public String email_address;
    public String client_id;
    public String rbc_email_address;
    public String is_verified;
    public String is_private;
    public String hasHydroPermission = "";
    public String hydro_customer_id;
    public String hasEnbridgePermission;
    public int boarding_step;
    public int survey_score;
    public int isUserCompletedOnBoardingQuestions;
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
    public int UserFollowersInfo;
    public int UserFollowingsInfo;
    public int emulative_score;
    public int contest_score;
    public int knowledge_test_score;
    public int challenge_score;
    public int tree_plantation_score;
    public int total_score;
    public int redem_score;
    public int contestrank;
    public int number_of_tree_planted;
    public int userEarnedPoints;
    public int TreePlantedInfo;
    public String branch_code;
    public String eat_meat;
    public String eat_beef_or_lamb;
    public String air_travel_every_year;
    public String location_permission_give;
    public String vacationmode_status;
    public String energy_spike_alerts_status;
    public int rank;
    public UserCarModel carModel;
    public ArrayList<UserCategoryInfoModel> userCategoryInfo = new ArrayList<>();
    public String province_territory_livein;
    public String your_age;
    public String identify_as;
    public int ounces;
    public int isUserBlockByYou;
    public String beef_or_lamb_status = "0";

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

    public static ArrayList<UserModel> getUserModelList(JsonElement jsonElement) {
        ArrayList<UserModel> userModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            for (int i = 0; i < jsonElement.getAsJsonArray().size(); i++) {
                UserModel userModel = new UserModel();
                userModel.decodeJson(jsonElement.getAsJsonArray().get(i).getAsJsonObject());
                userModels.add(userModel);

                if (userModels.size() == 20) {
                    break;
                }
            }
        }
        return userModels;
    }

    public static ArrayList<UserModel> getUserModelList2(JsonElement jsonElement) {
        ArrayList<UserModel> userModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            for (int i = 0; i < jsonElement.getAsJsonArray().size(); i++) {
                UserModel userModel = new UserModel();
                userModel.decodeJson(jsonElement.getAsJsonArray().get(i).getAsJsonObject());
                userModels.add(userModel);

                if (userModels.size() == 20) {
                    break;
                }
            }
        }
        return userModels;
    }

    public static ArrayList<UserModel> getUserModelList3(JsonElement jsonElement) {
        ArrayList<UserModel> userModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            for (int i = 0; i < jsonElement.getAsJsonArray().size(); i++) {
                UserModel userModel = new UserModel();
                userModel.decodeJson(jsonElement.getAsJsonArray().get(i).getAsJsonObject());
                userModels.add(userModel);
            }
        }
        return userModels;
    }

    public static ArrayList<UserModel> getUsersFollowList(JsonElement jsonElement, int which) {
        ArrayList<UserModel> userModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            for (int i = 0; i < jsonElement.getAsJsonArray().size(); i++) {
                UserModel userModel = new UserModel();

                JsonObject jsonObject = jsonElement.getAsJsonArray().get(i).getAsJsonObject();
                JsonObject userfollow;
                if (which == 3) {
                    userfollow = jsonObject;
                } else if (which == 1) {
                    userfollow = Commons.getJsonObject(jsonObject, "userfollowing");
                } else {
                    userfollow = Commons.getJsonObject(jsonObject, "userfollow");
                }
                if (userfollow != null) {
                    userModel.decodeJson2(userfollow, jsonObject);
                }
                userModels.add(userModel);
            }
        }
        return userModels;
    }

    public void decodeJson(JsonObject jsonObject) {
        isUserBlockByYou = Commons.getJsonInt(jsonObject, "isUserBlockByYou");
        ounces = Commons.getJsonInt(jsonObject, "ounces");
        id = Commons.getJsonInt(jsonObject, "id");
        full_name = Commons.getJsonString(jsonObject, "full_name");
        username = Commons.getJsonString(jsonObject, "username");
        email_address = Commons.getJsonString(jsonObject, "email_address");
        rbc_email_address = Commons.getJsonString(jsonObject, "rbc_email_address");
        is_verified = Commons.getJsonString(jsonObject, "is_verified");
        is_private = Commons.getJsonString(jsonObject, "is_private");
        hasHydroPermission = Commons.getJsonString(jsonObject, "hasHydroPermission");
        hydro_customer_id = Commons.getJsonString(jsonObject, "hydro_customer_id");
        hasEnbridgePermission = Commons.getJsonString(jsonObject, "hasEnbridgePermission");
        boarding_step = Commons.getJsonInt(jsonObject, "boarding_step");
        survey_score = Commons.getJsonInt(jsonObject, "survey_score");
        isUserCompletedOnBoardingQuestions = Commons.getJsonInt(jsonObject, "isUserCompletedOnBoardingQuestions");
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
        UserFollowersInfo = Commons.getJsonInt(jsonObject, "UserFollowersInfo");
        UserFollowingsInfo = Commons.getJsonInt(jsonObject, "UserFollowingsInfo");
        emulative_score = Commons.getJsonInt(jsonObject, "emulative_score");
        contest_score = Commons.getJsonInt(jsonObject, "contest_score");
        knowledge_test_score = Commons.getJsonInt(jsonObject, "knowledge_test_score");
        challenge_score = Commons.getJsonInt(jsonObject, "challenge_score");
        tree_plantation_score = Commons.getJsonInt(jsonObject, "tree_plantation_score");
        total_score = Commons.getJsonInt(jsonObject, "total_score");
        redem_score = Commons.getJsonInt(jsonObject, "redem_score");
        contestrank = Commons.getJsonInt(jsonObject, "contestrank");
        userEarnedPoints = Commons.getJsonInt(jsonObject, "userEarnedPoints");
        TreePlantedInfo = Commons.getJsonInt(jsonObject, "TreePlantedInfo");
        number_of_tree_planted = Commons.getJsonInt(jsonObject, "number_of_tree_planted");
        branch_code = Commons.getJsonString(jsonObject, "branch_code");
        eat_meat = Commons.getJsonString(jsonObject, "eat_meat");
        air_travel_every_year = Commons.getJsonString(jsonObject, "air_travel_every_year");
        location_permission_give = Commons.getJsonString(jsonObject, "location_permission_give");
        rank = Commons.getJsonInt(jsonObject, "rank");
        eat_beef_or_lamb = Commons.getJsonString(jsonObject, "eat_beef_or_lamb");
        province_territory_livein = Commons.getJsonString(jsonObject, "province_territory_livein");
        your_age = Commons.getJsonString(jsonObject, "your_age");
        identify_as = Commons.getJsonString(jsonObject, "identify_as");
        client_id = Commons.getJsonString(jsonObject, "client_id");
        vacationmode_status = Commons.getJsonString(jsonObject, "vacationmode_status");
        energy_spike_alerts_status = Commons.getJsonString(jsonObject, "energy_spike_alerts_status");
        JsonObject carInfo = Commons.getJsonObject(jsonObject, "userCarInfo");

        if (carInfo != null) {
            carModel = UserCarModel.userCarModel(carInfo);
        }

        JsonArray jsonArrayUserCategory = Commons.getJsonArray(jsonObject, "userCategoryInfo");
        userCategoryInfo = new ArrayList<>();
        if (jsonArrayUserCategory != null) {
            userCategoryInfo = userCategoryInfoModels(jsonArrayUserCategory);
        }
    }

    public void decodeJson2(JsonObject jsonObject, JsonObject mainId) {
        isUserBlockByYou = Commons.getJsonInt(jsonObject, "isUserBlockByYou");
        ounces = Commons.getJsonInt(jsonObject, "ounces");
        id = Commons.getJsonInt(jsonObject, "id");
        full_name = Commons.getJsonString(jsonObject, "full_name");
        username = Commons.getJsonString(jsonObject, "username");
        email_address = Commons.getJsonString(jsonObject, "email_address");
        rbc_email_address = Commons.getJsonString(jsonObject, "rbc_email_address");
        is_verified = Commons.getJsonString(jsonObject, "is_verified");
        is_private = Commons.getJsonString(jsonObject, "is_private");
        hasHydroPermission = Commons.getJsonString(jsonObject, "hasHydroPermission");
        hydro_customer_id = Commons.getJsonString(jsonObject, "hydro_customer_id");
        hasEnbridgePermission = Commons.getJsonString(jsonObject, "hasEnbridgePermission");
        boarding_step = Commons.getJsonInt(jsonObject, "boarding_step");
        survey_score = Commons.getJsonInt(jsonObject, "survey_score");
        isUserCompletedOnBoardingQuestions = Commons.getJsonInt(jsonObject, "isUserCompletedOnBoardingQuestions");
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
        UserFollowersInfo = Commons.getJsonInt(jsonObject, "UserFollowersInfo");
        UserFollowingsInfo = Commons.getJsonInt(jsonObject, "UserFollowingsInfo");
        emulative_score = Commons.getJsonInt(jsonObject, "emulative_score");
        contest_score = Commons.getJsonInt(jsonObject, "contest_score");
        knowledge_test_score = Commons.getJsonInt(jsonObject, "knowledge_test_score");
        challenge_score = Commons.getJsonInt(jsonObject, "challenge_score");
        tree_plantation_score = Commons.getJsonInt(jsonObject, "tree_plantation_score");
        total_score = Commons.getJsonInt(jsonObject, "total_score");
        redem_score = Commons.getJsonInt(jsonObject, "redem_score");
        contestrank = Commons.getJsonInt(jsonObject, "contestrank");
        userEarnedPoints = Commons.getJsonInt(jsonObject, "userEarnedPoints");
        TreePlantedInfo = Commons.getJsonInt(jsonObject, "TreePlantedInfo");
        number_of_tree_planted = Commons.getJsonInt(jsonObject, "number_of_tree_planted");
        branch_code = Commons.getJsonString(jsonObject, "branch_code");
        eat_meat = Commons.getJsonString(jsonObject, "eat_meat");
        air_travel_every_year = Commons.getJsonString(jsonObject, "air_travel_every_year");
        location_permission_give = Commons.getJsonString(jsonObject, "location_permission_give");
        rank = Commons.getJsonInt(jsonObject, "rank");
        eat_beef_or_lamb = Commons.getJsonString(jsonObject, "eat_beef_or_lamb");
        province_territory_livein = Commons.getJsonString(jsonObject, "province_territory_livein");
        your_age = Commons.getJsonString(jsonObject, "your_age");
        identify_as = Commons.getJsonString(jsonObject, "identify_as");
        client_id = Commons.getJsonString(jsonObject, "client_id");
        vacationmode_status = Commons.getJsonString(jsonObject, "vacationmode_status");
        energy_spike_alerts_status = Commons.getJsonString(jsonObject, "energy_spike_alerts_status");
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
        dest.writeString(this.rbc_email_address);
        dest.writeString(this.is_verified);
        dest.writeString(this.is_private);
        dest.writeString(this.hasHydroPermission);
        dest.writeString(this.hasEnbridgePermission);
        dest.writeString(this.hydro_customer_id);
        dest.writeInt(this.boarding_step);
        dest.writeInt(this.survey_score);
        dest.writeInt(this.isUserCompletedOnBoardingQuestions);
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
        dest.writeInt(this.UserFollowersInfo);
        dest.writeInt(this.UserFollowingsInfo);
        dest.writeInt(this.emulative_score);
        dest.writeInt(this.contest_score);
        dest.writeInt(this.knowledge_test_score);
        dest.writeInt(this.challenge_score);
        dest.writeInt(this.tree_plantation_score);
        dest.writeInt(this.total_score);
        dest.writeInt(this.contestrank);
        dest.writeInt(this.userEarnedPoints);
        dest.writeInt(this.TreePlantedInfo);
        dest.writeInt(this.redem_score);
        dest.writeString(this.branch_code);
        dest.writeString(this.eat_meat);
        dest.writeString(this.eat_beef_or_lamb);
        dest.writeString(this.air_travel_every_year);
        dest.writeString(this.location_permission_give);
        dest.writeInt(this.rank);
        dest.writeParcelable(this.carModel, flags);
        dest.writeTypedList(this.userCategoryInfo);
        dest.writeString(this.province_territory_livein);
        dest.writeString(this.your_age);
        dest.writeString(this.identify_as);
        dest.writeInt(this.ounces);
        dest.writeInt(this.isUserBlockByYou);
        dest.writeInt(this.number_of_tree_planted);
        dest.writeString(this.beef_or_lamb_status);
        dest.writeString(this.client_id);
        dest.writeString(this.vacationmode_status);
        dest.writeString(this.energy_spike_alerts_status);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.full_name = source.readString();
        this.username = source.readString();
        this.email_address = source.readString();
        this.rbc_email_address = source.readString();
        this.is_verified = source.readString();
        this.is_private = source.readString();
        this.hasHydroPermission = source.readString();
        this.hasEnbridgePermission = source.readString();
        this.hydro_customer_id = source.readString();
        this.boarding_step = source.readInt();
        this.survey_score = source.readInt();
        this.isUserCompletedOnBoardingQuestions = source.readInt();
        this.password = source.readString();
        this.profile_image = source.readString();
        this.city = source.readString();
        this.province = source.readString();
        this.postalcode = source.readString();
        this.rewards_points = source.readInt();
        this.air_mile_collector_number = source.readString();
        this.daily_avarage_ghg = source.readInt();
        this.number_of_engagement_count = source.readInt();
        this.avg_ghg_emission_per_kilometer = source.readInt();
        this.total_kilometers = source.readInt();
        this.refer_user_id = source.readInt();
        this.isUserMuteByYou = source.readInt();
        this.isFollowingByYou = source.readInt();
        this.UserFollowersInfo = source.readInt();
        this.UserFollowingsInfo = source.readInt();
        this.emulative_score = source.readInt();
        this.contest_score = source.readInt();
        this.knowledge_test_score = source.readInt();
        this.challenge_score = source.readInt();
        this.tree_plantation_score = source.readInt();
        this.total_score = source.readInt();
        this.contestrank = source.readInt();
        this.userEarnedPoints = source.readInt();
        this.TreePlantedInfo = source.readInt();
        this.branch_code = source.readString();
        this.eat_meat = source.readString();
        this.eat_beef_or_lamb = source.readString();
        this.air_travel_every_year = source.readString();
        this.location_permission_give = source.readString();
        this.rank = source.readInt();
        this.carModel = source.readParcelable(UserCarModel.class.getClassLoader());
        this.userCategoryInfo = source.createTypedArrayList(UserCategoryInfoModel.CREATOR);
        this.province_territory_livein = source.readString();
        this.your_age = source.readString();
        this.identify_as = source.readString();
        this.ounces = source.readInt();
        this.isUserBlockByYou = source.readInt();
        this.redem_score = source.readInt();
        this.number_of_tree_planted = source.readInt();
        this.beef_or_lamb_status = source.readString();
        this.client_id = source.readString();
        this.vacationmode_status = source.readString();
        this.energy_spike_alerts_status = source.readString();
    }

    protected UserModel(Parcel in) {
        this.id = in.readInt();
        this.full_name = in.readString();
        this.username = in.readString();
        this.email_address = in.readString();
        this.rbc_email_address = in.readString();
        this.is_verified = in.readString();
        this.is_private = in.readString();
        this.hasHydroPermission = in.readString();
        this.hasEnbridgePermission = in.readString();
        this.hydro_customer_id = in.readString();
        this.boarding_step = in.readInt();
        this.survey_score = in.readInt();
        this.isUserCompletedOnBoardingQuestions = in.readInt();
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
        this.UserFollowersInfo = in.readInt();
        this.UserFollowingsInfo = in.readInt();
        this.emulative_score = in.readInt();
        this.contest_score = in.readInt();
        this.knowledge_test_score = in.readInt();
        this.challenge_score = in.readInt();
        this.tree_plantation_score = in.readInt();
        this.total_score = in.readInt();
        this.redem_score = in.readInt();
        this.contestrank = in.readInt();
        this.userEarnedPoints = in.readInt();
        this.TreePlantedInfo = in.readInt();
        this.branch_code = in.readString();
        this.eat_meat = in.readString();
        this.eat_beef_or_lamb = in.readString();
        this.air_travel_every_year = in.readString();
        this.location_permission_give = in.readString();
        this.rank = in.readInt();
        this.carModel = in.readParcelable(UserCarModel.class.getClassLoader());
        this.userCategoryInfo = in.createTypedArrayList(UserCategoryInfoModel.CREATOR);
        this.province_territory_livein = in.readString();
        this.your_age = in.readString();
        this.identify_as = in.readString();
        this.ounces = in.readInt();
        this.isUserBlockByYou = in.readInt();
        this.number_of_tree_planted = in.readInt();
        this.beef_or_lamb_status = in.readString();
        this.client_id = in.readString();
        this.vacationmode_status = in.readString();
        this.energy_spike_alerts_status = in.readString();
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