package com.flipkart.ecomwebsite;

import com.flipkart.ecomwebsite.ecommerce.Ecommerce;
import com.flipkart.ecomwebsite.product.Product;

public class EcommerceExecutor {

        public static void main(String[] args) {
            System.out.println("Main Started..");

            Ecommerce ecommerce = new Ecommerce();

            Product productOne = new Product();
            productOne.setUniqueId(101);
            productOne.setName("Dell Laptop");
            productOne.setMfgDate("12-01-2025");
            productOne.setCost(65000);
            productOne.setSeller("TechMart");
            productOne.setWarrantyYears(2);
            productOne.setWarrantyExpired(false);
            productOne.setOriginCountry("India");

            ecommerce.createProduct(productOne);

            Product productTwo = new Product();
            productTwo.setUniqueId(102);
            productTwo.setName("Samsung Mobile");
            productTwo.setMfgDate("10-03-2025");
            productTwo.setCost(25000);
            productTwo.setSeller("MobileHub");
            productTwo.setWarrantyYears(1);
            productTwo.setWarrantyExpired(false);
            productTwo.setOriginCountry("Vietnam");

            ecommerce.createProduct(productTwo);

            Product productThree = new Product();
            productThree.setUniqueId(103);
            productThree.setName("iPad Air");
            productThree.setMfgDate("18-02-2025");
            productThree.setCost(55000);
            productThree.setSeller("AppleWorld");
            productThree.setWarrantyYears(2);
            productThree.setWarrantyExpired(false);
            productThree.setOriginCountry("China");

            ecommerce.createProduct(productThree);

            Product productFour = new Product();
            productFour.setUniqueId(104);
            productFour.setName("Sony Headphones");
            productFour.setMfgDate("05-04-2025");
            productFour.setCost(12000);
            productFour.setSeller("SoundZone");
            productFour.setWarrantyYears(1);
            productFour.setWarrantyExpired(true);
            productFour.setOriginCountry("Japan");

            ecommerce.createProduct(productFour);

            Product productFive = new Product();
            productFive.setUniqueId(105);
            productFive.setName("HP Printer");
            productFive.setMfgDate("20-01-2025");
            productFive.setCost(18000);
            productFive.setSeller("PrintSolutions");
            productFive.setWarrantyYears(3);
            productFive.setWarrantyExpired(false);
            productFive.setOriginCountry("Thailand");

            ecommerce.createProduct(productFive);

            ecommerce.getProductDetails();

            boolean isCostUpdated = ecommerce.updateCostByProductId(101, 62000);
            System.out.println(isCostUpdated);

            ecommerce.getProductDetails();

            boolean isSellerUpdated = ecommerce.updateSellerByProductName("Samsung Mobile", "GadgetWorld");
            System.out.println(isSellerUpdated);

            ecommerce.getProductDetails();

            boolean isWarrantyUpdated = ecommerce.updateWarrantyStatusByProductId(104, false);
            System.out.println(isWarrantyUpdated);

            ecommerce.getProductDetails();

            ecommerce.getAllProductNames();

            System.out.println("\nMain Ended..");
        }
}
