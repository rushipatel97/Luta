package com.luta.models;

public class FurnaceAuditModel {
    private int id;
    private int fk_user_id;
    private String current_furnace_age;
    private String state_name;
    private String city_name;
    private String postal_code;
    private String status;

    public FurnaceAuditModel(int id, int fk_user_id, String current_furnace_age, String state_name, String city_name, String postal_code, String status) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.current_furnace_age = current_furnace_age;
        this.state_name = state_name;
        this.city_name = city_name;
        this.postal_code = postal_code;
        this.status = status;
    }

}
