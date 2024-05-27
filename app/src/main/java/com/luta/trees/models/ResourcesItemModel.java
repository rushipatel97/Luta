package com.luta.trees.models;

public class ResourcesItemModel {
    public String title;
    public String subTitleOne;
    public String subTitleTwo;

    public String date;
    public String imageUrl;
    public String videoUrl;
    public Boolean isVideoAvailable;

    public ResourcesItemModel(String title, String subTitleOne, String subTitleTwo, String date, String imageUrl, String videoUrl,Boolean isVideoAvailable) {
        this.title = title;
        this.subTitleOne = subTitleOne;
        this.subTitleTwo = subTitleTwo;
        this.date = date;
        this.imageUrl = imageUrl;
        this.videoUrl = videoUrl;
        this.isVideoAvailable = isVideoAvailable;
    }
}
