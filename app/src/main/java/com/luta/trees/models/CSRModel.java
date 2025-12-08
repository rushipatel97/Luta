package com.luta.trees.models;

import java.io.Serializable;


public class CSRModel implements Serializable {

    public int id;
    public String name;
    public String image;
    public String url;
    public int status;
    public int public_status;
    public int likeCount;
    public int dislikeCount;
    public int commentCount;
    public int isLikeByYou;
    public int isDisLikeByYou;
    public int fk_customer_id;
    public String created;
    public String updated;

}
