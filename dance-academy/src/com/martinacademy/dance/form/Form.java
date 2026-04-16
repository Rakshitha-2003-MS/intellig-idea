package com.martinacademy.dance.form;

public class Form {

    public String formName;
    public String origin;
    public int steps;
    public boolean classical;
    public String costume;

    public void getFormDetails(){
        System.out.println("Form Name: "+this.formName);
        System.out.println("Origin: "+this.origin);
        System.out.println("Steps: "+this.steps);
        System.out.println("Classical: "+this.classical);
        System.out.println("Costume: "+this.costume);
    }
}
