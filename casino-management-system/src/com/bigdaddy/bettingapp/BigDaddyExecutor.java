package com.bigdaddy.bettingapp;

import com.bigdaddy.bettingapp.bigdaddy.BigDaddy;
import com.bigdaddy.bettingapp.casino.Casino;

public class BigDaddyExecutor {
    public static void main(String[] args) {

                // 1. Big Daddy Casino - Goa
                BigDaddy bigDaddyGoa1 = new BigDaddy();
                bigDaddyGoa1.casinoId = 1;
                bigDaddyGoa1.location = "Goa";
                bigDaddyGoa1.shipName = "Big Daddy Casino Ship";

                Casino pokerGoa1 = new Casino();
                pokerGoa1.gameName = "Texas Hold'em Poker";
                pokerGoa1.tables = 12;
                pokerGoa1.entryFee = 2500;
                pokerGoa1.open24Hours = true;
                pokerGoa1.manager = "Rajesh Kumar";
                bigDaddyGoa1.casino = pokerGoa1;

                // 2. Deltin Royale - Panjim
                BigDaddy deltinRoyale1 = new BigDaddy();
                deltinRoyale1.casinoId = 2;
                deltinRoyale1.location = "Panjim, Goa";
                deltinRoyale1.shipName = "Deltin Royale";
                Casino blackjack1 = new Casino();
                blackjack1.gameName = "Blackjack";
                blackjack1.tables = 20;
                blackjack1.entryFee = 3000;
                blackjack1.open24Hours = true;
                blackjack1.manager = "Sanjay Patel";
                deltinRoyale1.casino = blackjack1;

                // 3. Casino Pride - Goa
                BigDaddy casinoPride1 = new BigDaddy();
                casinoPride1.casinoId = 3;
                casinoPride1.location = "Goa";
                casinoPride1.shipName = "Casino Pride Ship";
                Casino roulette1 = new Casino();
                roulette1.gameName = "Roulette";
                roulette1.tables = 15;
                roulette1.entryFee = 2000;
                roulette1.open24Hours = true;
                roulette1.manager = "Vikram Singh";
                casinoPride1.casino = roulette1;

                // 4. Deltin JAQK - Goa
                BigDaddy deltinJaqk1 = new BigDaddy();
                deltinJaqk1.casinoId = 4;
                deltinJaqk1.location = "Goa";
                deltinJaqk1.shipName = "Deltin JAQK";
                Casino baccarat1 = new Casino();
                baccarat1.gameName = "Baccarat";
                baccarat1.tables = 8;
                baccarat1.entryFee = 5000;
                baccarat1.open24Hours = true;
                baccarat1.manager = "Anil Sharma";
                deltinJaqk1.casino = baccarat1;

                // 5. MGM Grand - Goa
                BigDaddy mgmGoa1 = new BigDaddy();
                mgmGoa1.casinoId = 5;
                mgmGoa1.location = "Goa";
                mgmGoa1.shipName = "MGM Casino Ship";
                Casino pokerGoa2 = new Casino();
                pokerGoa2.gameName = "Omaha Poker";
                pokerGoa2.tables = 10;
                pokerGoa2.entryFee = 3500;
                pokerGoa2.open24Hours = true;
                pokerGoa2.manager = "Deepak Reddy";
                mgmGoa1.casino = pokerGoa2;

                // 6. Lucky Shot - Goa
                BigDaddy luckyShot1 = new BigDaddy();
                luckyShot1.casinoId = 6;
                luckyShot1.location = "Goa";
                luckyShot1.shipName = "Lucky Shot";
                Casino slots1 = new Casino();
                slots1.gameName = "Slot Machines";
                slots1.tables = 50;
                slots1.entryFee = 1000;
                slots1.open24Hours = true;
                slots1.manager = "Priya Menon";
                luckyShot1.casino = slots1;

                // 7. Club Tiara - Goa
                BigDaddy clubTiara1 = new BigDaddy();
                clubTiara1.casinoId = 7;
                clubTiara1.location = "Goa";
                clubTiara1.shipName = "Club Tiara";
                Casino craps1 = new Casino();
                craps1.gameName = "Craps";
                craps1.tables = 6;
                craps1.entryFee = 4000;
                craps1.open24Hours = false;
                craps1.manager = "Rohit Desai";
                clubTiara1.casino = craps1;

                // 8. Floatilha - Panjim
                BigDaddy floatilha1 = new BigDaddy();
                floatilha1.casinoId = 8;
                floatilha1.location = "Panjim";
                floatilha1.shipName = "Floatilha Casino";
                Casino roulette2 = new Casino();
                roulette2.gameName = "European Roulette";
                roulette2.tables = 18;
                roulette2.entryFee = 2800;
                roulette2.open24Hours = true;
                roulette2.manager = "Neha Gupta";
                floatilha1.casino = roulette2;

                // 9. Crown Casino - Goa (Fictional)
                BigDaddy crownGoa1 = new BigDaddy();
                crownGoa1.casinoId = 9;
                crownGoa1.location = "Goa";
                crownGoa1.shipName = "Crown Casino";
                Casino pokerGoa3 = new Casino();
                pokerGoa3.gameName = "Cash Poker";
                pokerGoa3.tables = 14;
                pokerGoa3.entryFee = 2200;
                pokerGoa3.open24Hours = true;
                pokerGoa3.manager = "Karan Malhotra";
                crownGoa1.casino = pokerGoa3;

                // 10. Royal Flush - Goa
                BigDaddy royalFlush1 = new BigDaddy();
                royalFlush1.casinoId = 10;
                royalFlush1.location = "Goa";
                royalFlush1.shipName = "Royal Flush Ship";
                Casino baccarat2 = new Casino();
                baccarat2.gameName = "Mini Baccarat";
                baccarat2.tables = 12;
                baccarat2.entryFee = 4500;
                baccarat2.open24Hours = true;
                baccarat2.manager = "Sunita Rao";
                royalFlush1.casino = baccarat2;

                // 11. Golden Nugget - Goa
                BigDaddy goldenNugget1 = new BigDaddy();
                goldenNugget1.casinoId = 11;
                goldenNugget1.location = "Goa";
                goldenNugget1.shipName = "Golden Nugget";
                Casino slots2 = new Casino();
                slots2.gameName = "Progressive Slots";
                slots2.tables = 60;
                slots2.entryFee = 1500;
                slots2.open24Hours = true;
                slots2.manager = "Amit Joshi";
                goldenNugget1.casino = slots2;

                // 12. Diamond Jack - Panjim
                BigDaddy diamondJack1 = new BigDaddy();
                diamondJack1.casinoId = 12;
                diamondJack1.location = "Panjim";
                diamondJack1.shipName = "Diamond Jack";
                Casino blackjack2 = new Casino();
                blackjack2.gameName = "VIP Blackjack";
                blackjack2.tables = 10;
                blackjack2.entryFee = 6000;
                blackjack2.open24Hours = true;
                blackjack2.manager = "Meera Nair";
                diamondJack1.casino = blackjack2;

                // 13. Sea Pearl - Goa
                BigDaddy seaPearl1 = new BigDaddy();
                seaPearl1.casinoId = 13;
                seaPearl1.location = "Goa";
                seaPearl1.shipName = "Sea Pearl";
                Casino pokerGoa4 = new Casino();
                pokerGoa4.gameName = "Tournament Poker";
                pokerGoa4.tables = 16;
                pokerGoa4.entryFee = 3200;
                pokerGoa4.open24Hours = false;
                pokerGoa4.manager = "Vishal Thakur";
                seaPearl1.casino = pokerGoa4;

                // 14. Neptune Casino - Goa
                BigDaddy neptune1 = new BigDaddy();
                neptune1.casinoId = 14;
                neptune1.location = "Goa";
                neptune1.shipName = "Neptune Casino";
                Casino roulette3 = new Casino();
                roulette3.gameName = "American Roulette";
                roulette3.tables = 22;
                roulette3.entryFee = 2600;
                roulette3.open24Hours = true;
                roulette3.manager = "Pooja Sharma";
                neptune1.casino = roulette3;

                // 15. Star Casino - Goa
                BigDaddy starCasino1 = new BigDaddy();
                starCasino1.casinoId = 15;
                starCasino1.location = "Goa";
                starCasino1.shipName = "Star Casino Ship";
                Casino sicbo1 = new Casino();
                sicbo1.gameName = "Sic Bo";
                sicbo1.tables = 5;
                sicbo1.entryFee = 1800;
                sicbo1.open24Hours = true;
                sicbo1.manager = "Ravi Shankar";
                starCasino1.casino = sicbo1;

                // 16. Paradise Casino - Goa
                BigDaddy paradise1 = new BigDaddy();
                paradise1.casinoId = 16;
                paradise1.location = "Goa";
                paradise1.shipName = "Paradise Floating Casino";
                Casino baccarat3 = new Casino();
                baccarat3.gameName = "Point Baccarat";
                baccarat3.tables = 9;
                baccarat3.entryFee = 3800;
                baccarat3.open24Hours = true;
                baccarat3.manager = "Lata Mangeshkar";
                paradise1.casino = baccarat3;

                // 17. Fortune Casino - Panjim
                BigDaddy fortune1 = new BigDaddy();
                fortune1.casinoId = 17;
                fortune1.location = "Panjim";
                fortune1.shipName = "Fortune Casino";
                Casino slots3 = new Casino();
                slots3.gameName = "Video Poker Slots";
                slots3.tables = 45;
                slots3.entryFee = 1200;
                slots3.open24Hours = true;
                slots3.manager = "Nilesh Patel";
                fortune1.casino = slots3;

                // 18. Emperor Casino - Goa
                BigDaddy emperor1 = new BigDaddy();
                emperor1.casinoId = 18;
                emperor1.location = "Goa";
                emperor1.shipName = "Emperor Casino Ship";
                Casino pokerGoa5 = new Casino();
                pokerGoa5.gameName = "No Limit Poker";
                pokerGoa5.tables = 18;
                pokerGoa5.entryFee = 4200;
                pokerGoa5.open24Hours = true;
                pokerGoa5.manager = "Shalini Roy";
                emperor1.casino = pokerGoa5;

                // 19. Vegas Dreams - Goa
                BigDaddy vegasDreams1 = new BigDaddy();
                vegasDreams1.casinoId = 19;
                vegasDreams1.location = "Goa";
                vegasDreams1.shipName = "Vegas Dreams";
                Casino blackjack3 = new Casino();
                blackjack3.gameName = "Multi-Hand Blackjack";
                blackjack3.tables = 25;
                blackjack3.entryFee = 2900;
                blackjack3.open24Hours = true;
                blackjack3.manager = "Arjun Mehra";
                vegasDreams1.casino = blackjack3;

                // 20. King's Casino - Goa
                BigDaddy kingsCasino1 = new BigDaddy();
                kingsCasino1.casinoId = 20;
                kingsCasino1.location = "Goa";
                kingsCasino1.shipName = "King's Casino Ship";
                Casino roulette4 = new Casino();
                roulette4.gameName = "French Roulette";
                roulette4.tables = 14;
                roulette4.entryFee = 3400;
                roulette4.open24Hours = true;
                roulette4.manager = "Divya Kapoor";
                kingsCasino1.casino = roulette4;

                // Execute all 20 casinos
                bigDaddyGoa1.getBigDaddyDetails();
                deltinRoyale1.getBigDaddyDetails();
                casinoPride1.getBigDaddyDetails();
                deltinJaqk1.getBigDaddyDetails();
                mgmGoa1.getBigDaddyDetails();
                luckyShot1.getBigDaddyDetails();
                clubTiara1.getBigDaddyDetails();
                floatilha1.getBigDaddyDetails();
                crownGoa1.getBigDaddyDetails();
                royalFlush1.getBigDaddyDetails();
                goldenNugget1.getBigDaddyDetails();
                diamondJack1.getBigDaddyDetails();
                seaPearl1.getBigDaddyDetails();
                neptune1.getBigDaddyDetails();
                starCasino1.getBigDaddyDetails();
                paradise1.getBigDaddyDetails();
                fortune1.getBigDaddyDetails();
                emperor1.getBigDaddyDetails();
                vegasDreams1.getBigDaddyDetails();
                kingsCasino1.getBigDaddyDetails();
            }
        }