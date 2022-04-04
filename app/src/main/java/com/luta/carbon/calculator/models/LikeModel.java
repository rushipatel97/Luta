package com.luta.carbon.calculator.models;

public class LikeModel {

    public int id;
    public int fkUserId;
    public String like_type;
    public int fk_post_id;
    public String like_bool;

    public LikeModel(int id, int fkUserId, String like_type, int fk_post_id, String like_bool) {
        this.id = id;
        this.fkUserId = fkUserId;
        this.like_type = like_type;
        this.fk_post_id = fk_post_id;
        this.like_bool = like_bool;
    }
}
