package com.luta.trees.models;

public class FlagPostModel {

    public int id;
    public int fk_user_id;
    public int fk_post_id;
    public String flag_type;

    public FlagPostModel(int id, int fk_user_id, int fk_post_id, String flag_type) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.fk_post_id = fk_post_id;
        this.flag_type = flag_type;
    }
}
