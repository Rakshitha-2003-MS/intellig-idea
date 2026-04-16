package com.techstore.pchardware.hardware;

public class Hardware {

    public String component;
    public String manufacturer;
    public int capacity;
    public String type;
    public double price;

    public void getHardwareDetails(){
        System.out.println("Component: "+this.component);
        System.out.println("Manufacturer: "+this.manufacturer);
        System.out.println("Capacity: "+this.capacity);
        System.out.println("Type: "+this.type);
        System.out.println("Price: "+this.price);
    }
}
