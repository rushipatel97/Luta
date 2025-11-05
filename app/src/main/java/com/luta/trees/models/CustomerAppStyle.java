package com.luta.trees.models;

import java.io.Serializable;

public class CustomerAppStyle implements Serializable {
    public int id;
    public int fk_customer_id;
    public String primary_color;
    public String secondary_color;
    public String branding_logo;
    public String created;
    public String updated;
    public String getPrimary_color() { return primary_color; }
    public void setPrimary_color(String primary_color) { this.primary_color = primary_color; }

    public String getSecondary_color() { return secondary_color; }
    public void setSecondary_color(String secondary_color) { this.secondary_color = secondary_color; }

    public String getBranding_logo() { return branding_logo; }
    public void setBranding_logo(String branding_logo) { this.branding_logo = branding_logo; }

}

