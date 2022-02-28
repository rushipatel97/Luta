package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class ReportUserModel {

    public int id;
    public String post_type;
    public int fk_post_id;
    public int fk_creator_id;
    public int fk_reporter_id;

    public ReportUserModel(int id, String post_type, int fk_post_id, int fk_creator_id, int fk_reporter_id) {
        this.id = id;
        this.post_type = post_type;
        this.fk_post_id = fk_post_id;
        this.fk_creator_id = fk_creator_id;
        this.fk_reporter_id = fk_reporter_id;
    }
}
