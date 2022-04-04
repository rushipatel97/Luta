package com.luta.carbon.calculator.models;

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
