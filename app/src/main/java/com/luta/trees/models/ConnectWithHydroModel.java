package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

public class ConnectWithHydroModel implements Parcelable {

    public int id;
    public int fkUserId;
    public String hydro_customer_id;
    public String enbridge_customer_id;
    public String enbridge_customer_code;
    public String hasHydroPermission;
    public String hasEnbridgePermission;
    public int hydroPermissionDate;
    public int enbridgePermissionDate;

    public ConnectWithHydroModel(int fkUserId, String hydro_customer_id, String enbridge_customer_id, String hasHydroPermission, String hasEnbridgePermission) {
        this.fkUserId = fkUserId;
        this.hydro_customer_id = hydro_customer_id;
        this.enbridge_customer_id = enbridge_customer_id;
        this.hasHydroPermission = hasHydroPermission;
        this.hasEnbridgePermission = hasEnbridgePermission;
    }

    public ConnectWithHydroModel() {
    }

    ;

    public static ConnectWithHydroModel getConnectWithHydroModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            ConnectWithHydroModel dealsModel = new ConnectWithHydroModel();
            dealsModel.decodeJson(jsonElement.getAsJsonObject());
            return dealsModel;
        }
        return null;
    }

    protected ConnectWithHydroModel(Parcel in) {
        id = in.readInt();
        fkUserId = in.readInt();
        hydro_customer_id = in.readString();
        enbridge_customer_id = in.readString();
        hasHydroPermission = in.readString();
        hasEnbridgePermission = in.readString();
        enbridge_customer_code = in.readString();
        hydroPermissionDate = in.readInt();
        enbridgePermissionDate = in.readInt();
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fkUserId = Commons.getJsonInt(jsonObject, "fk_user_id");
        hydro_customer_id = Commons.getJsonString(jsonObject, "hydro_customer_id");
        enbridge_customer_id = Commons.getJsonString(jsonObject, "enbridge_customer_id");
        hasHydroPermission = Commons.getJsonString(jsonObject, "hasHydroPermission");
        hasEnbridgePermission = Commons.getJsonString(jsonObject, "hasEnbridgePermission");
        enbridge_customer_code = Commons.getJsonString(jsonObject, "enbridge_customer_code");
        hydroPermissionDate = Commons.getJsonInt(jsonObject, "hydroPermissionDate");
        enbridgePermissionDate = Commons.getJsonInt(jsonObject, "enbridgePermissionDate");

    }

    public static final Creator<ConnectWithHydroModel> CREATOR = new Creator<ConnectWithHydroModel>() {
        @Override
        public ConnectWithHydroModel createFromParcel(Parcel in) {
            return new ConnectWithHydroModel(in);
        }

        @Override
        public ConnectWithHydroModel[] newArray(int size) {
            return new ConnectWithHydroModel[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeInt(fkUserId);
        dest.writeString(hydro_customer_id);
        dest.writeString(enbridge_customer_id);
        dest.writeString(hasHydroPermission);
        dest.writeString(hasEnbridgePermission);
        dest.writeString(enbridge_customer_code);
        dest.writeInt(hydroPermissionDate);
        dest.writeInt(enbridgePermissionDate);
    }
}
