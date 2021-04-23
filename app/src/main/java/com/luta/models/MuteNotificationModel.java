package com.luta.models;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

public class MuteNotificationModel {
    private int id;
    private int fkUserId;
    private String fkReferenceId;
    private String ReferenceType;

    public MuteNotificationModel(int id, int fkUserId, String fkReferenceId, String referenceType) {
        this.id = id;
        this.fkUserId = fkUserId;
        this.fkReferenceId = fkReferenceId;
        this.ReferenceType = referenceType;
    }

    public MuteNotificationModel() {

    }

    public static MuteNotificationModel muteNotificationModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            MuteNotificationModel muteNotificationModel = new MuteNotificationModel();
            muteNotificationModel.decodeJson(jsonElement.getAsJsonObject());
            return muteNotificationModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fkUserId = Commons.getJsonInt(jsonObject, "fkUserId");
        fkReferenceId = Commons.getJsonString(jsonObject, "fkReferenceId");
        ReferenceType = Commons.getJsonString(jsonObject, "ReferenceType");
    }
}