package com.railway.traincoach.boggie;

public class Boggie {

        public String boggieType;
        public String boggieNumber;
        public int seatCapacity;
        public String classType;
        public String condition;

        public void getBoggieDetails(){
            System.out.println("The boggie type is "+this.boggieType);
            System.out.println("The boggie number is "+this.boggieNumber);
            System.out.println("The seat capacity is "+this.seatCapacity);
            System.out.println("The class type is "+this.classType);
            System.out.println("The condition is "+this.condition);
        }
}
