package com.railway.traincoach.train;

import com.railway.traincoach.boggie.Boggie;

public class Train {

        public int trainId;
        public String trainName;
        public String source;
        public Boggie boggie;

        public void getTrainDetails(){
            System.out.println("The train Id is "+ this.trainId);
            System.out.println("The train name is "+this.trainName);
            System.out.println("The source is "+this.source);
            this.boggie.getBoggieDetails();
            System.out.println("-----------------------------------");
    }
}
