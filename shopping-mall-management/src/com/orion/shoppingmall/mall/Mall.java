package com.orion.shoppingmall.mall;

import com.orion.shoppingmall.shop.Shop;

public class Mall {

        public int mallId;
        public String mallName;
        public String location;
        public Shop shop;

        public void getMallDetails(){
            System.out.println("Mall Id: "+this.mallId);
            System.out.println("Mall Name: "+this.mallName);
            System.out.println("Location: "+this.location);
            this.shop.getShopDetails();
            System.out.println("----------------------");
        }
}
