package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class GroupModel {
    public int id;
    public int fk_user_id;
    public String group_name;
    public int count;

    /**/
    public String fk_user_ids;

    public GroupModel() {
    }

    public GroupModel(String group_name, String fk_user_ids) {
        this.group_name = group_name;
        this.fk_user_ids = fk_user_ids;
    }

    public static ArrayList<GroupModel> getGroupList(JsonElement jsonElement) {
        ArrayList<GroupModel> citiesListModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                GroupModel citiesListModel = new GroupModel();
                citiesListModel.decodeJson(j);
                citiesListModels.add(citiesListModel);
            }
        }
        return citiesListModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        group_name = Commons.getJsonString(jsonObject, "group_name");

        count = 0;
        JsonArray GroupMembersInfo = Commons.getJsonArray(jsonObject, "GroupMembersInfo");
        if (GroupMembersInfo != null){
            count = GroupMembersInfo.size();
        }
    }
}