package com.nexa.motorsport.franchise;

public class Franchise {

    public String ownerName;
    public String sponsor;
    public int budget;
    public String headquarters;
    public int championships;

    public void getFranchiseDetails(){
        System.out.println("Owner Name: "+this.ownerName);
        System.out.println("Sponsor: "+this.sponsor);
        System.out.println("Budget: "+this.budget);
        System.out.println("Headquarters: "+this.headquarters);
        System.out.println("Championships: "+this.championships);
    }
}
