package com.nexa.motorsport.formula1;

import com.nexa.motorsport.franchise.Franchise;

public class Formula1 {

    public int teamId;
    public String teamName;
    public String country;
    public Franchise franchise;

    public void getFormulaDetails(){
        System.out.println("Team Id: "+this.teamId);
        System.out.println("Team Name: "+this.teamName);
        System.out.println("Country: "+this.country);
        this.franchise.getFranchiseDetails();
        System.out.println("---------------------------");
    }
}
