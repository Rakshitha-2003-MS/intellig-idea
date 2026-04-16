package com.bigdaddy.bettingapp.casino;

public class Casino {

        public String gameName;
        public  int tables;
        public int entryFee;
        public boolean open24Hours;
        public String manager;

        public void getCasinoDetails(){
            System.out.println("Game Name: "+this.gameName);
            System.out.println("Tables: "+this.tables);
            System.out.println("Entry Fee: "+this.entryFee);
            System.out.println("Open 24 Hours: "+this.open24Hours);
            System.out.println("Manager: "+this.manager);
        }
    }
