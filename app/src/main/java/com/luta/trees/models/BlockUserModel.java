package com.luta.trees.models;

public class BlockUserModel {

    public int id;
    public int fk_blocked_user_id;
    public int fk_user_id;
    public String block;

    public BlockUserModel(int id, int fk_blocked_user_id, int fk_user_id, String block) {
        this.id = id;
        this.fk_blocked_user_id = fk_blocked_user_id;
        this.fk_user_id = fk_user_id;
        this.block = block;
    }
}
