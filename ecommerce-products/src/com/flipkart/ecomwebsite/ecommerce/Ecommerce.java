package com.flipkart.ecomwebsite.ecommerce;

import com.flipkart.ecomwebsite.product.Product;

public class Ecommerce {

        Product products[] = new Product[5];
        int index;

        public boolean createProduct(Product product) {
            boolean isProductCreated = false;

            boolean isIdValid = false;
            boolean isNameValid = false;
            boolean isMfgDateValid = false;
            boolean isCostValid = false;
            boolean isSellerValid = false;
            boolean isWarrantyYearsValid = false;
            boolean isWarrantyExpiredValid = false;
            boolean isOriginCountryValid = false;

            int uniqueId = product.getUniqueId();
            if (uniqueId > 0) {
                isIdValid = true;
            } else {
                System.out.println("Product id not valid");
            }

            String name = product.getName();
            if (name != null && !name.isEmpty()) {
                isNameValid = true;
            } else {
                System.out.println("Product name not valid");
            }

            String mfgDate = product.getMfgDate();
            if (mfgDate != null && !mfgDate.isEmpty()) {
                isMfgDateValid = true;
            } else {
                System.out.println("Manufacturing date not valid");
            }

            double cost = product.getCost();
            if (cost > 0) {
                isCostValid = true;
            } else {
                System.out.println("Cost not valid");
            }

            String seller = product.getSeller();
            if (seller != null && !seller.isEmpty()) {
                isSellerValid = true;
            } else {
                System.out.println("Seller not valid");
            }

            int warrantyYears = product.getWarrantyYears();
            if (warrantyYears >= 0) {
                isWarrantyYearsValid = true;
            } else {
                System.out.println("Warranty years not valid");
            }

            isWarrantyExpiredValid = true;

            String originCountry = product.getOriginCountry();
            if (originCountry != null && !originCountry.isEmpty()) {
                isOriginCountryValid = true;
            } else {
                System.out.println("Origin country not valid");
            }

            if (isIdValid  && isNameValid  && isMfgDateValid && isCostValid  && isSellerValid
                    && isWarrantyYearsValid &&  isWarrantyExpiredValid && isOriginCountryValid ) {

                this.products[index++] = product;
                isProductCreated = true;
            }

            return isProductCreated;
        }

        public void getProductDetails() {
            System.out.println("Fetching Product Details..........");

            for (Product product : products) {
                    System.out.println("--------------------------------------");
                    System.out.println("Product Id is : " + product.getUniqueId());
                    System.out.println("Product Name is : " + product.getName());
                    System.out.println("Mfg Date is : " + product.getMfgDate());
                    System.out.println("Cost is : " + product.getCost());
                    System.out.println("Seller is : " + product.getSeller());
                    System.out.println("Warranty Years is : " + product.getWarrantyYears());
                    System.out.println("Warranty Expired is : " + product.isWarrantyExpired());
                    System.out.println("Origin Country is : " + product.getOriginCountry());
                    System.out.println("--------------------------------------");
                }
            }

        public boolean updateCostByProductId(int productId, double newCost) {
            boolean isCostUpdated = false;

            if (newCost > 0) {
                for (int index = 0; index < products.length; index++) {
                    if (products[index] != null && products[index].getUniqueId() == productId) {
                        products[index].setCost(newCost);
                        isCostUpdated = true;
                    }
                }
            } else {
                System.out.println("New cost is not valid");
            }

            return isCostUpdated;
        }

        public boolean updateSellerByProductName(String productName, String newSeller) {
            boolean isSellerUpdated = false;

            if (newSeller != null && !newSeller.isEmpty()) {
                for(int index = 0; index < products.length; index++) {
                    if (products[index] != null && products[index].getName().equals(productName)) {
                        products[index].setSeller(newSeller);
                        isSellerUpdated = true;
                    }
                }
            } else {
                System.out.println("New seller is not valid");
            }

            return isSellerUpdated;
        }

        public boolean updateWarrantyStatusByProductId(int productId, boolean newStatus) {
            boolean isWarrantyStatusUpdated = false;

            for (int index = 0; index < products.length; index++) {
                if (products[index] != null && products[index].getUniqueId() == productId) {
                    products[index].setWarrantyExpired(newStatus);
                    isWarrantyStatusUpdated = true;
                }
            }

            return isWarrantyStatusUpdated;
        }

    public void getAllProductNames() {
        System.out.println("All Product Names are:");
        for (Product product : products) {
            if (product != null) {
                System.out.println(product.getName());
            }
        }
    }
}
