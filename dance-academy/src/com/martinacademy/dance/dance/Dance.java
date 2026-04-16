package com.martinacademy.dance.dance;

import com.martinacademy.dance.form.Form;

public class Dance {

    public int danceId;
    public String dancerName;
    public String country;
    public Form form;

    public void getDanceDetails(){
        System.out.println("Dance Id: "+this.danceId);
        System.out.println("Dancer Name: "+this.dancerName);
        System.out.println("Country: "+this.country);
        this.form.getFormDetails();
        System.out.println("--------------------");
    }
}
