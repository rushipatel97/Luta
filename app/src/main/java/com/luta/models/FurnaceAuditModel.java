package com.luta.models;

public class FurnaceAuditModel {
    private int id;
    private int fk_user_id;
    private String current_furnace_age;
    private String current_furnace_type;
    private String proof_of_purchase_urls;
    private String status;

    public FurnaceAuditModel(int id, int fk_user_id, String current_furnace_age, String current_furnace_type, String proof_of_purchase_urls, String status) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.current_furnace_age = current_furnace_age;
        this.current_furnace_type = current_furnace_type;
        this.proof_of_purchase_urls = proof_of_purchase_urls;
        this.status = status;
    }

}
