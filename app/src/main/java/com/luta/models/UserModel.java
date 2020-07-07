package com.luta.models;

public class UserModel {
    private int id;
    private String full_name;
    private String username;
    private String email_address;
    private String password;
    private String profile_image;
    private String city;
    private String province;
    private String postalcode;
    private String rewards_points;

    public UserModel(int id, String full_name, String username, String email_address, String password, String profile_image, String city, String province, String postalcode, String rewards_points) {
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
    }
}