package com.luta.carbon.calculator.models;

public class DeviceTokenModel {

    public int id;
    public int fk_user_id;
    public String access_token;
    public String deviceId;
    public String deviceType;
    public String device_token;
    public String status;

    public DeviceTokenModel(int id, int fk_user_id, String access_token, String deviceId, String deviceType, String device_token, String status) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.access_token = access_token;
        this.deviceId = deviceId;
        this.deviceType = deviceType;
        this.device_token = device_token;
        this.status = status;
    }
}
