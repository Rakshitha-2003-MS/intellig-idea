package com.railway.traincoach;

import com.railway.traincoach.boggie.Boggie;
import com.railway.traincoach.train.Train;

public class TrainExecutor {

    public static void main(String[] args) {

                Train train1 = new Train();
                train1.trainId = 1;
                train1.trainName = "Shatabdi Express";
                train1.source = "Bangalore";

                Boggie boggie1 = new Boggie();
                boggie1.boggieType = "AC Chair Car";
                boggie1.boggieNumber = "C1";
                boggie1.seatCapacity = 72;
                boggie1.classType = "AC";
                boggie1.condition = "Good";
                train1.boggie = boggie1;

                Train train2 = new Train();
                train2.trainId = 2;
                train2.trainName = "Rajdhani Express";
                train2.source = "Delhi";

                Boggie boggie2 = new Boggie();
                boggie2.boggieType = "AC 3 Tier";
                boggie2.boggieNumber = "B1";
                boggie2.seatCapacity = 64;
                boggie2.classType = "AC";
                boggie2.condition = "Excellent";
                train2.boggie = boggie2;

                Train train3 = new Train();
                train3.trainId = 3;
                train3.trainName = "Duronto Express";
                train3.source = "Mumbai";

                Boggie boggie3 = new Boggie();
                boggie3.boggieType = "Sleeper";
                boggie3.boggieNumber = "S1";
                boggie3.seatCapacity = 72;
                boggie3.classType = "Non AC";
                boggie3.condition = "Good";
                train3.boggie = boggie3;

                Train train4 = new Train();
                train4.trainId = 4;
                train4.trainName = "Garib Rath";
                train4.source = "Chennai";

                Boggie boggie4 = new Boggie();
                boggie4.boggieType = "AC 3 Tier";
                boggie4.boggieNumber = "B2";
                boggie4.seatCapacity = 72;
                boggie4.classType = "AC";
                boggie4.condition = "Average";
                train4.boggie = boggie4;

                Train train5 = new Train();
                train5.trainId = 5;
                train5.trainName = "Intercity Express";
                train5.source = "Mysore";

                Boggie boggie5 = new Boggie();
                boggie5.boggieType = "Chair Car";
                boggie5.boggieNumber = "C2";
                boggie5.seatCapacity = 90;
                boggie5.classType = "Non AC";
                boggie5.condition = "Good";
                train5.boggie = boggie5;

                Train train6 = new Train();
                train6.trainId = 6;
                train6.trainName = "Humsafar Express";
                train6.source = "Pune";

                Boggie boggie6 = new Boggie();
                boggie6.boggieType = "AC 3 Tier";
                boggie6.boggieNumber = "B3";
                boggie6.seatCapacity = 72;
                boggie6.classType = "AC";
                boggie6.condition = "Excellent";
                train6.boggie = boggie6;

                Train train7 = new Train();
                train7.trainId = 7;
                train7.trainName = "Vande Bharat Express";
                train7.source = "Delhi";

                Boggie boggie7 = new Boggie();
                boggie7.boggieType = "Executive Chair Car";
                boggie7.boggieNumber = "E1";
                boggie7.seatCapacity = 52;
                boggie7.classType = "AC";
                boggie7.condition = "Excellent";
                train7.boggie = boggie7;

                Train train8 = new Train();
                train8.trainId = 8;
                train8.trainName = "Tejas Express";
                train8.source = "Mumbai";

                Boggie boggie8 = new Boggie();
                boggie8.boggieType = "Chair Car";
                boggie8.boggieNumber = "C3";
                boggie8.seatCapacity = 78;
                boggie8.classType = "AC";
                boggie8.condition = "Excellent";
                train8.boggie = boggie8;

                Train train9 = new Train();
                train9.trainId = 9;
                train9.trainName = "Udyan Express";
                train9.source = "Bangalore";

                Boggie boggie9 = new Boggie();
                boggie9.boggieType = "Sleeper";
                boggie9.boggieNumber = "S2";
                boggie9.seatCapacity = 72;
                boggie9.classType = "Non AC";
                boggie9.condition = "Good";
                train9.boggie = boggie9;

                Train train10 = new Train();
                train10.trainId = 10;
                train10.trainName = "Karnataka Express";
                train10.source = "Hubli";

                Boggie boggie10 = new Boggie();
                boggie10.boggieType = "AC 2 Tier";
                boggie10.boggieNumber = "A1";
                boggie10.seatCapacity = 48;
                boggie10.classType = "AC";
                boggie10.condition = "Good";
                train10.boggie = boggie10;

                Train train11 = new Train();
                train11.trainId = 11;
                train11.trainName = "Chamundi Express";
                train11.source = "Mysore";

                Boggie boggie11 = new Boggie();
                boggie11.boggieType = "Chair Car";
                boggie11.boggieNumber = "C4";
                boggie11.seatCapacity = 90;
                boggie11.classType = "Non AC";
                boggie11.condition = "Good";
                train11.boggie = boggie11;

                Train train12 = new Train();
                train12.trainId = 12;
                train12.trainName = "Brindavan Express";
                train12.source = "Chennai";

                Boggie boggie12 = new Boggie();
                boggie12.boggieType = "AC Chair Car";
                boggie12.boggieNumber = "C5";
                boggie12.seatCapacity = 72;
                boggie12.classType = "AC";
                boggie12.condition = "Good";
                train12.boggie = boggie12;

                Train train13 = new Train();
                train13.trainId = 13;
                train13.trainName = "Goa Express";
                train13.source = "Vasco";

                Boggie boggie13 = new Boggie();
                boggie13.boggieType = "Sleeper";
                boggie13.boggieNumber = "S3";
                boggie13.seatCapacity = 72;
                boggie13.classType = "Non AC";
                boggie13.condition = "Average";
                train13.boggie = boggie13;

                Train train14 = new Train();
                train14.trainId = 14;
                train14.trainName = "Konkan Kanya Express";
                train14.source = "Mumbai";

                Boggie boggie14 = new Boggie();
                boggie14.boggieType = "AC 3 Tier";
                boggie14.boggieNumber = "B5";
                boggie14.seatCapacity = 72;
                boggie14.classType = "AC";
                boggie14.condition = "Good";
                train14.boggie = boggie14;

                Train train15 = new Train();
                train15.trainId = 15;
                train15.trainName = "Jan Shatabdi";
                train15.source = "Bangalore";

                Boggie boggie15 = new Boggie();
                boggie15.boggieType = "Chair Car";
                boggie15.boggieNumber = "C6";
                boggie15.seatCapacity = 90;
                boggie15.classType = "Non AC";
                boggie15.condition = "Good";
                train15.boggie = boggie15;

                Train train16 = new Train();
                train16.trainId = 16;
                train16.trainName = "Double Decker Express";
                train16.source = "Ahmedabad";

                Boggie boggie16 = new Boggie();
                boggie16.boggieType = "Double Decker";
                boggie16.boggieNumber = "D1";
                boggie16.seatCapacity = 120;
                boggie16.classType = "AC";
                boggie16.condition = "Excellent";
                train16.boggie = boggie16;

                Train train17 = new Train();
                train17.trainId = 17;
                train17.trainName = "Netravati Express";
                train17.source = "Kerala";

                Boggie boggie17 = new Boggie();
                boggie17.boggieType = "Sleeper";
                boggie17.boggieNumber = "S4";
                boggie17.seatCapacity = 72;
                boggie17.classType = "Non AC";
                boggie17.condition = "Good";
                train17.boggie = boggie17;

                Train train18 = new Train();
                train18.trainId = 18;
                train18.trainName = "Malabar Express";
                train18.source = "Kerala";

                Boggie boggie18 = new Boggie();
                boggie18.boggieType = "AC 2 Tier";
                boggie18.boggieNumber = "A2";
                boggie18.seatCapacity = 48;
                boggie18.classType = "AC";
                boggie18.condition = "Good";
                train18.boggie = boggie18;

                Train train19 = new Train();
                train19.trainId = 19;
                train19.trainName = "Howrah Express";
                train19.source = "Kolkata";

                Boggie boggie19 = new Boggie();
                boggie19.boggieType = "AC 3 Tier";
                boggie19.boggieNumber = "B6";
                boggie19.seatCapacity = 72;
                boggie19.classType = "AC";
                boggie19.condition = "Good";
                train19.boggie = boggie19;

                Train train20 = new Train();
                train20.trainId = 20;
                train20.trainName = "Deccan Queen";
                train20.source = "Pune";

                Boggie boggie20 = new Boggie();
                boggie20.boggieType = "Chair Car";
                boggie20.boggieNumber = "C7";
                boggie20.seatCapacity = 90;
                boggie20.classType = "AC";
                boggie20.condition = "Excellent";
                train20.boggie = boggie20;

                train1.getTrainDetails();
                train2.getTrainDetails();
                train3.getTrainDetails();
                train4.getTrainDetails();
                train5.getTrainDetails();
                train6.getTrainDetails();
                train7.getTrainDetails();
                train8.getTrainDetails();
                train9.getTrainDetails();
                train10.getTrainDetails();
                train11.getTrainDetails();
                train12.getTrainDetails();
                train13.getTrainDetails();
                train14.getTrainDetails();
                train15.getTrainDetails();
                train16.getTrainDetails();
                train17.getTrainDetails();
                train18.getTrainDetails();
                train19.getTrainDetails();
                train20.getTrainDetails();
            }
}
