package com.orion.shoppingmall.shop;

public class Shop {

        public String shopName;
        public String category;
        public int floorNumber;
        public String owner;
        public boolean open;

        public void getShopDetails(){
            System.out.println("Shop Name: "+this.shopName);
            System.out.println("Category: "+this.category);
            System.out.println("Floor Number: "+this.floorNumber);
            System.out.println("Owner: "+this.owner);
            System.out.println("Open: "+this.open);
        }
}
