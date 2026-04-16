package com.techstore.pchardware.pc;

import com.techstore.pchardware.hardware.Hardware;

public class Pc {

    public int pcId;
    public String brand;
    public String processor;
    public Hardware hardware;

    public void getPcDetails(){
        System.out.println("PC Id: "+this.pcId);
        System.out.println("Brand: "+this.brand);
        System.out.println("Processor: "+this.processor);
        this.hardware.getHardwareDetails();
        System.out.println("---------------------");
    }
}
