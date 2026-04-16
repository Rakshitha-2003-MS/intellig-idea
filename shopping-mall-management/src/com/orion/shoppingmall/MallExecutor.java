package com.orion.shoppingmall;

import com.orion.shoppingmall.mall.Mall;
import com.orion.shoppingmall.shop.Shop;

public class MallExecutor {
    public static void main(String[] args) {

            Mall orionMall = new Mall();
            orionMall.mallId = 1;
            orionMall.mallName = "Orion Mall";
            orionMall.location = "Bangalore";
            Shop orionShop1 = new Shop();
            orionShop1.shopName = "Reliance Trends";
            orionShop1.category = "Apparel";
            orionShop1.floorNumber = 2;
            orionShop1.owner = "Reliance Retail";
            orionShop1.open = true;
            orionMall.shop = orionShop1;

            Mall phoenixPuneMall = new Mall();
            phoenixPuneMall.mallId = 2;
            phoenixPuneMall.mallName = "Phoenix Marketcity";
            phoenixPuneMall.location = "Pune";
            Shop phoenixShop1 = new Shop();
            phoenixShop1.shopName = "Westside";
            phoenixShop1.category = "Fashion";
            phoenixShop1.floorNumber = 1;
            phoenixShop1.owner = "Tata Trent";
            phoenixShop1.open = true;
            phoenixPuneMall.shop = phoenixShop1;

            Mall luluMall = new Mall();
            luluMall.mallId = 3;
            luluMall.mallName = "Lulu Mall";
            luluMall.location = "Kochi";
            Shop luluShop1 = new Shop();
            luluShop1.shopName = "Lulu Hypermarket";
            luluShop1.category = "Hypermarket";
            luluShop1.floorNumber = 0;
            luluShop1.owner = "Lulu Group";
            luluShop1.open = true;
            luluMall.shop = luluShop1;

            Mall inorbitHyderabadMall = new Mall();
            inorbitHyderabadMall.mallId = 4;
            inorbitHyderabadMall.mallName = "Inorbit Mall";
            inorbitHyderabadMall.location = "Hyderabad";
            Shop inorbitShop1 = new Shop();
            inorbitShop1.shopName = "Lifestyle";
            inorbitShop1.category = "Department Store";
            inorbitShop1.floorNumber = 3;
            inorbitShop1.owner = "Landmark Group";
            inorbitShop1.open = true;
            inorbitHyderabadMall.shop = inorbitShop1;

            Mall vrBengaluruMall = new Mall();
            vrBengaluruMall.mallId = 5;
            vrBengaluruMall.mallName = "VR Bengaluru";
            vrBengaluruMall.location = "Bangalore";
            Shop vrShop1 = new Shop();
            vrShop1.shopName = "Max Fashion";
            vrShop1.category = "Apparel";
            vrShop1.floorNumber = 2;
            vrShop1.owner = "Landmark Group";
            vrShop1.open = true;
            vrBengaluruMall.shop = vrShop1;

            Mall expressAvenueMall = new Mall();
            expressAvenueMall.mallId = 6;
            expressAvenueMall.mallName = "Express Avenue";
            expressAvenueMall.location = "Chennai";
            Shop expressShop1 = new Shop();
            expressShop1.shopName = "Pantaloon";
            expressShop1.category = "Department Store";
            expressShop1.floorNumber = 1;
            expressShop1.owner = "Future Group";
            expressShop1.open = true;
            expressAvenueMall.shop = expressShop1;

            Mall nexusHyderabadMall = new Mall();
            nexusHyderabadMall.mallId = 7;
            nexusHyderabadMall.mallName = "Nexus Mall";
            nexusHyderabadMall.location = "Hyderabad";
            Shop nexusShop1 = new Shop();
            nexusShop1.shopName = "Spar Hypermarket";
            nexusShop1.category = "Hypermarket";
            nexusShop1.floorNumber = 0;
            nexusShop1.owner = "Pantaloon Retail";
            nexusShop1.open = true;
            nexusHyderabadMall.shop = nexusShop1;

            Mall forumMall = new Mall();
            forumMall.mallId = 8;
            forumMall.mallName = "Forum Mall";
            forumMall.location = "Bangalore";
            Shop forumShop1 = new Shop();
            forumShop1.shopName = "Samsung Store";
            forumShop1.category = "Electronics";
            forumShop1.floorNumber = 2;
            forumShop1.owner = "Samsung India";
            forumShop1.open = true;
            forumMall.shop = forumShop1;

            Mall oberoiMall = new Mall();
            oberoiMall.mallId = 9;
            oberoiMall.mallName = "Oberoi Mall";
            oberoiMall.location = "Mumbai";
            Shop oberoiShop1 = new Shop();
            oberoiShop1.shopName = "Nike Store";
            oberoiShop1.category = "Sports";
            oberoiShop1.floorNumber = 3;
            oberoiShop1.owner = "Nike India";
            oberoiShop1.open = true;
            oberoiMall.shop = oberoiShop1;

            Mall phoenixMumbaiMall = new Mall();
            phoenixMumbaiMall.mallId = 10;
            phoenixMumbaiMall.mallName = "Phoenix Marketcity";
            phoenixMumbaiMall.location = "Mumbai";
            Shop phoenixMumbaiShop1 = new Shop();
            phoenixMumbaiShop1.shopName = "Adidas";
            phoenixMumbaiShop1.category = "Sports";
            phoenixMumbaiShop1.floorNumber = 2;
            phoenixMumbaiShop1.owner = "Adidas India";
            phoenixMumbaiShop1.open = true;
            phoenixMumbaiMall.shop = phoenixMumbaiShop1;

            Mall southCityMall = new Mall();
            southCityMall.mallId = 11;
            southCityMall.mallName = "South City Mall";
            southCityMall.location = "Kolkata";
            Shop southCityShop1 = new Shop();
            southCityShop1.shopName = "Shoppers Stop";
            southCityShop1.category = "Department Store";
            southCityShop1.floorNumber = 4;
            southCityShop1.owner = "K Raheja Corp";
            southCityShop1.open = true;
            southCityMall.shop = southCityShop1;

            Mall elanteMall = new Mall();
            elanteMall.mallId = 12;
            elanteMall.mallName = "Elante Mall";
            elanteMall.location = "Chandigarh";
            Shop elanteShop1 = new Shop();
            elanteShop1.shopName = "Big Bazaar";
            elanteShop1.category = "Hypermarket";
            elanteShop1.floorNumber = 0;
            elanteShop1.owner = "Future Group";
            elanteShop1.open = true;
            elanteMall.shop = elanteShop1;

            Mall dlfPromenadeMall = new Mall();
            dlfPromenadeMall.mallId = 13;
            dlfPromenadeMall.mallName = "DLF Promenade";
            dlfPromenadeMall.location = "Delhi";
            Shop dlfShop1 = new Shop();
            dlfShop1.shopName = "Zara";
            dlfShop1.category = "Fashion";
            dlfShop1.floorNumber = 1;
            dlfShop1.owner = "Inditex";
            dlfShop1.open = true;
            dlfPromenadeMall.shop = dlfShop1;

            Mall mantriSquareMall = new Mall();
            mantriSquareMall.mallId = 14;
            mantriSquareMall.mallName = "Mantri Square";
            mantriSquareMall.location = "Bangalore";
            Shop mantriShop1 = new Shop();
            mantriShop1.shopName = "Croma";
            mantriShop1.category = "Electronics";
            mantriShop1.floorNumber = 3;
            mantriShop1.owner = "Tata Group";
            mantriShop1.open = true;
            mantriSquareMall.shop = mantriShop1;

            Mall gvkOneMall = new Mall();
            gvkOneMall.mallId = 15;
            gvkOneMall.mallName = "GVK One";
            gvkOneMall.location = "Hyderabad";
            Shop gvkShop1 = new Shop();
            gvkShop1.shopName = "Home Centre";
            gvkShop1.category = "Home Decor";
            gvkShop1.floorNumber = 2;
            gvkShop1.owner = "Landmark Group";
            gvkShop1.open = true;
            gvkOneMall.shop = gvkShop1;

            Mall palladiumMall = new Mall();
            palladiumMall.mallId = 16;
            palladiumMall.mallName = "Palladium";
            palladiumMall.location = "Mumbai";
            Shop palladiumShop1 = new Shop();
            palladiumShop1.shopName = "Louis Vuitton";
            palladiumShop1.category = "Luxury";
            palladiumShop1.floorNumber = 4;
            palladiumShop1.owner = "LVMH";
            palladiumShop1.open = true;
            palladiumMall.shop = palladiumShop1;

            Mall questMall = new Mall();
            questMall.mallId = 17;
            questMall.mallName = "Quest Mall";
            questMall.location = "Kolkata";
            Shop questShop1 = new Shop();
            questShop1.shopName = "Gucci";
            questShop1.category = "Luxury";
            questShop1.floorNumber = 5;
            questShop1.owner = "Kering";
            questShop1.open = true;
            questMall.shop = questShop1;

            Mall ampaSkywalkMall = new Mall();
            ampaSkywalkMall.mallId = 18;
            ampaSkywalkMall.mallName = "Ampa Skywalk";
            ampaSkywalkMall.location = "Ahmedabad";
            Shop ampaShop1 = new Shop();
            ampaShop1.shopName = "Vijay Sales";
            ampaShop1.category = "Electronics";
            ampaShop1.floorNumber = 2;
            ampaShop1.owner = "Vijay Sales";
            ampaShop1.open = true;
            ampaSkywalkMall.shop = ampaShop1;

            Mall lakesideMall = new Mall();
            lakesideMall.mallId = 19;
            lakesideMall.mallName = "R City Mall";
            lakesideMall.location = "Mumbai";
            Shop lakesideShop1 = new Shop();
            lakesideShop1.shopName = "Decathlon";
            lakesideShop1.category = "Sports";
            lakesideShop1.floorNumber = 1;
            lakesideShop1.owner = "Decathlon India";
            lakesideShop1.open = true;
            lakesideMall.shop = lakesideShop1;

            Mall worldTradeParkMall = new Mall();
            worldTradeParkMall.mallId = 20;
            worldTradeParkMall.mallName = "World Trade Park";
            worldTradeParkMall.location = "Jaipur";
            Shop worldTradeShop1 = new Shop();
            worldTradeShop1.shopName = "Reliance Digital";
            worldTradeShop1.category = "Electronics";
            worldTradeShop1.floorNumber = 3;
            worldTradeShop1.owner = "Reliance Retail";
            worldTradeShop1.open = true;
            worldTradeParkMall.shop = worldTradeShop1;


            orionMall.getMallDetails();
            phoenixPuneMall.getMallDetails();
            luluMall.getMallDetails();
            inorbitHyderabadMall.getMallDetails();
            vrBengaluruMall.getMallDetails();
            expressAvenueMall.getMallDetails();
            nexusHyderabadMall.getMallDetails();
            forumMall.getMallDetails();
            oberoiMall.getMallDetails();
            phoenixMumbaiMall.getMallDetails();
            southCityMall.getMallDetails();
            elanteMall.getMallDetails();
            dlfPromenadeMall.getMallDetails();
            mantriSquareMall.getMallDetails();
            gvkOneMall.getMallDetails();
            palladiumMall.getMallDetails();
            questMall.getMallDetails();
            ampaSkywalkMall.getMallDetails();
            lakesideMall.getMallDetails();
            worldTradeParkMall.getMallDetails();
        }
}
