package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

public class MuteNotificationModel implements Parcelable {
    private int id;
    private int fkUserId;
    private String fkReferenceId;
    private String ReferenceType;
    private String mute;

    public MuteNotificationModel(int id, int fkUserId, String fkReferenceId, String referenceType, String mute) {
        this.id = id;
        this.fkUserId = fkUserId;
        this.fkReferenceId = fkReferenceId;
        this.ReferenceType = referenceType;
        this.mute = mute;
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

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fkUserId);
        dest.writeString(this.fkReferenceId);
        dest.writeString(this.ReferenceType);
    }

    protected MuteNotificationModel(Parcel in) {
        this.id = in.readInt();
        this.fkUserId = in.readInt();
        this.fkReferenceId = in.readString();
        this.ReferenceType = in.readString();
    }

    public static final Creator<MuteNotificationModel> CREATOR = new Creator<MuteNotificationModel>() {
        @Override
        public MuteNotificationModel createFromParcel(Parcel source) {
            return new MuteNotificationModel(source);
        }

        @Override
        public MuteNotificationModel[] newArray(int size) {
            return new MuteNotificationModel[size];
        }
    };
}