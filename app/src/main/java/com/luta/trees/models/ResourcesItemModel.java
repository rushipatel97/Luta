package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ResourcesItemModel implements Parcelable {
    public int id;
    public String title;
    public String short_description;
    public String web_page_url;

    public String cover_image;
    public String category;
    public String type;
    public String created;
    public String date;
    public ArrayList<String> types = new ArrayList<>();

    public ResourcesItemModel(String title, String short_description, String web_page_url, String cover_image, String category, String type, String created) {
        this.title = title;
        this.short_description = short_description;
        this.web_page_url = web_page_url;
        this.cover_image = cover_image;
        this.category = category;
        this.type = type;
        this.created = created;
    }

    public ResourcesItemModel() {

    }

    public static ArrayList<ResourcesItemModel> getResourcesFeed(JsonElement jsonElement) {
        ArrayList<ResourcesItemModel> dealsModels = new ArrayList<>();
        ArrayList<Integer> ids = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                ResourcesItemModel dealsModel = new ResourcesItemModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());

                if (!ids.contains(dealsModel.id)) {
                    ids.add(dealsModel.id);
                    dealsModel.types.add(dealsModel.type);
                    dealsModels.add(dealsModel);
                } else {
                    int index = ids.indexOf(dealsModel.id);
                    dealsModels.get(index).types.add(dealsModel.type);
                }
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        title = Commons.getJsonString(jsonObject, "title");
        short_description = Commons.getJsonString(jsonObject, "short_description");
        web_page_url = Commons.getJsonString(jsonObject, "web_page_url");
        cover_image = Commons.getJsonString(jsonObject, "cover_image");
        category = Commons.getJsonString(jsonObject, "category");
        type = Commons.getJsonString(jsonObject, "type");
        created = Commons.getJsonString(jsonObject, "created");

        try {
            // Parse the date string into a ZonedDateTime
            ZonedDateTime zonedDateTime = ZonedDateTime.parse(created);

            // Define the desired date format
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy");

            // Format the ZonedDateTime into the desired format
            date = zonedDateTime.format(formatter);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected ResourcesItemModel(Parcel in) {
        title = in.readString();
        short_description = in.readString();
        web_page_url = in.readString();
        cover_image = in.readString();
        category = in.readString();
        type = in.readString();
        created = in.readString();
    }

    public static final Creator<ResourcesItemModel> CREATOR = new Creator<ResourcesItemModel>() {
        @Override
        public ResourcesItemModel createFromParcel(Parcel in) {
            return new ResourcesItemModel(in);
        }

        @Override
        public ResourcesItemModel[] newArray(int size) {
            return new ResourcesItemModel[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    public void readFromParcel(Parcel source) {
        title = source.readString();
        short_description = source.readString();
        web_page_url = source.readString();
        cover_image = source.readString();
        category = source.readString();
        type = source.readString();
        created = source.readString();
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(title);
        dest.writeString(short_description);
        dest.writeString(web_page_url);
        dest.writeString(cover_image);
        dest.writeString(category);
        dest.writeString(type);
        dest.writeString(created);
    }
}
