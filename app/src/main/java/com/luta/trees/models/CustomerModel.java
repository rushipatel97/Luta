package com.luta.trees.models;

import java.io.Serializable;

public class CustomerModel implements Serializable {
    public int id;
    public String customer_name;
    public String customer_address;
    public String customer_contact_person_name;
    public String customer_contact_person_email;
    public String customer_contact_person_phone_number;
    public String customer_plan;
    public long customer_plan_start_date;
    public long customer_plan_expire_date;
    public String prefix;
    public String created;
    public String updated;
    public CustomerAppStyle app_style;

    @Override
    public String toString() {
        return customer_name; // Spinner will display this
    }
    public void setCustomer_name(String customer_name) { this.customer_name = customer_name; }

    public CustomerAppStyle getApp_style() { return app_style; }

}