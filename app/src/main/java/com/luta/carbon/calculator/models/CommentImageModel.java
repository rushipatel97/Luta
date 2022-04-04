package com.luta.carbon.calculator.models;

public class CommentImageModel {

    public String image;
    public int mediaType;
    public String videoPath;

    public CommentImageModel(String image) {
        this.image = image;
    }


    public CommentImageModel(String image, int mediaType, String videoPath) {
        this.image = image;
        this.mediaType = mediaType;
        this.videoPath = videoPath;
    }
}
