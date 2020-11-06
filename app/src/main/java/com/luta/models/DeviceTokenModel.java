package com.luta.models;

public class DeviceTokenModel {

    public int id;
    public int fk_user_id;
    public String access_token;
    public String deviceId;
    public int deviceType;
    public String device_token;
    public int status;

    public DeviceTokenModel(int id, int fk_user_id, String access_token, String deviceId, int deviceType, String device_token, int status) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.access_token = access_token;
        this.deviceId = deviceId;
        this.deviceType = deviceType;
        this.device_token = device_token;
        this.status = status;
    }
}
