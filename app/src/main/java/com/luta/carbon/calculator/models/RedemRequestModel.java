package com.luta.carbon.calculator.models;

public class RedemRequestModel {
    public int id;
    public int fk_user_id;
    public String transaction_type;
    public String rewards_type;
    public int ghg_coins;
    public int third_party_coins;
    public String redem_type;
    public String status;
    public String air_mile_collector_number;

    public RedemRequestModel(){

    }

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
