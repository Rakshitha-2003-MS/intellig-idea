package com.bigdaddy.bettingapp.bigdaddy;

import com.bigdaddy.bettingapp.casino.Casino;

public class BigDaddy {

    public int casinoId;
    public String location;
    public String shipName;
    public Casino casino;

        public void getBigDaddyDetails(){
            System.out.println("Casino Id: "+this.casinoId);
            System.out.println("Location: "+this.location);
            System.out.println("Ship Name: "+this.shipName);
            this.casino.getCasinoDetails();
            System.out.println("---------------------");
        }
    }
