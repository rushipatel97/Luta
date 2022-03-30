package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class SustainabilityLocalModel {

    public int type;
    public boolean isAction;
    public boolean actionImage;
    public String message;

    public SustainabilityLocalModel(int type, boolean isAction, boolean actionImage, String message) {
        this.type = type;
        this.isAction = isAction;
        this.actionImage = actionImage;
        this.message = message;
    }
}
