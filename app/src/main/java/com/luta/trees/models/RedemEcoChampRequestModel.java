package com.luta.trees.models;

public class RedemEcoChampRequestModel {
    public int id;

    public String fk_user_id;
    public int fk_redem_id;
    public int fk_monthly_draw_id;
    public int ghg_coins;

    public String rank;

    public RedemEcoChampRequestModel() {
    }

    public RedemEcoChampRequestModel(String fk_user_id, int fk_redem_id, int ghg_coins, int fk_monthly_draw_id) {
        this.fk_user_id = fk_user_id;
        this.fk_redem_id = fk_redem_id;
        this.ghg_coins = ghg_coins;
        this.fk_monthly_draw_id = fk_monthly_draw_id;
    }
}
