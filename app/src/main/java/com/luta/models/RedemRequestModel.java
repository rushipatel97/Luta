package com.luta.models;

public class RedemRequestModel {
    private int id;
    private int fk_user_id;
    private String transaction_type;
    private String rewards_type;
    private int ghg_coins;
    private int third_party_coins;
    private String redem_type;
    private String status;
    private String air_mile_collector_number;

    public RedemRequestModel(int id, int fk_user_id, String transaction_type, String rewards_type, int ghg_coins, int third_party_coins, String redem_type, String status, String air_mile_collector_number) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.transaction_type = transaction_type;
        this.rewards_type = rewards_type;
        this.ghg_coins = ghg_coins;
        this.third_party_coins = third_party_coins;
        this.redem_type = redem_type;
        this.status = status;
        this.air_mile_collector_number = air_mile_collector_number;
    }
}
