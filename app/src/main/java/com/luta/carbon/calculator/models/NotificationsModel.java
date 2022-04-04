package com.luta.carbon.calculator.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class NotificationsModel {

    // 0=>Approve audit, 1=>Decline audit, 2=>Publish news
    public int id;
    public int fk_reference_id;
    public int fk_sender_user_id;
    public int fk_receive_user_id;
    public String push_message;
    public String notification_type;
    public String message_status;
    public String created;
    public String updated;

    public static ArrayList<NotificationsModel> getNotifications(JsonElement jsonElement) {
        ArrayList<NotificationsModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                NotificationsModel dealsModel = new NotificationsModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_reference_id = Commons.getJsonInt(jsonObject, "fk_reference_id");
        fk_sender_user_id = Commons.getJsonInt(jsonObject, "fk_sender_user_id");
        fk_receive_user_id = Commons.getJsonInt(jsonObject, "fk_receive_user_id");
        push_message = Commons.getJsonString(jsonObject, "push_message");
        notification_type = Commons.getJsonString(jsonObject, "notification_type");
        message_status = Commons.getJsonString(jsonObject, "message_status");
        created = Commons.getJsonString(jsonObject, "created");
        updated = Commons.getJsonString(jsonObject, "updated");
    }
}
