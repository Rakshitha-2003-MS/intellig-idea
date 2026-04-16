package com.nexa.motorsport;

import com.nexa.motorsport.formula1.Formula1;
import com.nexa.motorsport.franchise.Franchise;

public class Formula1Executor {

    public static void main(String[] args) {
        Formula1 mclarenTeam = new Formula1();
        mclarenTeam.teamId = 1;
        mclarenTeam.teamName = "McLaren Mastercard F1 Team";
        mclarenTeam.country = "UK";

        Franchise mclarenFranchise = new Franchise();
        mclarenFranchise.ownerName = "Zak Brown";
        mclarenFranchise.sponsor = "Mastercard";
        mclarenFranchise.budget = 450;
        mclarenFranchise.headquarters = "Woking, UK";
        mclarenFranchise.championships = 1;
        mclarenTeam.franchise = mclarenFranchise;

        // 2. Mercedes-AMG PETRONAS Formula One Team
        Formula1 mercedesTeam = new Formula1();
        mercedesTeam.teamId = 2;
        mercedesTeam.teamName = "Mercedes-AMG PETRONAS Formula One Team";
        mercedesTeam.country = "Germany";

        Franchise mercedesFranchise = new Franchise();
        mercedesFranchise.ownerName = "Toto Wolff";
        mercedesFranchise.sponsor = "Petronas";
        mercedesFranchise.budget = 484;
        mercedesFranchise.headquarters = "Brackley, UK";
        mercedesFranchise.championships = 8;
        mercedesTeam.franchise = mercedesFranchise;

        // 3. Oracle Red Bull Racing
        Formula1 redBullTeam = new Formula1();
        redBullTeam.teamId = 3;
        redBullTeam.teamName = "Oracle Red Bull Racing";
        redBullTeam.country = "Austria";

        Franchise redBullFranchise = new Franchise();
        redBullFranchise.ownerName = "Christian Horner";
        redBullFranchise.sponsor = "Oracle";
        redBullFranchise.budget = 400;
        redBullFranchise.headquarters = "Milton Keynes, UK";
        redBullFranchise.championships = 6;
        redBullTeam.franchise = redBullFranchise;

        // 4. Scuderia Ferrari HP
        Formula1 ferrariTeam = new Formula1();
        ferrariTeam.teamId = 4;
        ferrariTeam.teamName = "Scuderia Ferrari HP";
        ferrariTeam.country = "Italy";

        Franchise ferrariFranchise = new Franchise();
        ferrariFranchise.ownerName = "Fred Vasseur";
        ferrariFranchise.sponsor = "HP";
        ferrariFranchise.budget = 463;
        ferrariFranchise.headquarters = "Maranello, Italy";
        ferrariFranchise.championships = 16;
        ferrariTeam.franchise = ferrariFranchise;

        // 5. Aston Martin Aramco F1 Team
        Formula1 astonMartinTeam = new Formula1();
        astonMartinTeam.teamId = 5;
        astonMartinTeam.teamName = "Aston Martin Aramco F1 Team";
        astonMartinTeam.country = "UK";

        Franchise astonMartinFranchise = new Franchise();
        astonMartinFranchise.ownerName = "Lawrence Stroll";
        astonMartinFranchise.sponsor = "Aramco";
        astonMartinFranchise.budget = 400;
        astonMartinFranchise.headquarters = "Silverstone, UK";
        astonMartinFranchise.championships = 0;
        astonMartinTeam.franchise = astonMartinFranchise;

        // 6. Atlassian Williams F1 Team
        Formula1 williamsTeam = new Formula1();
        williamsTeam.teamId = 6;
        williamsTeam.teamName = "Atlassian Williams F1 Team";
        williamsTeam.country = "UK";

        Franchise williamsFranchise = new Franchise();
        williamsFranchise.ownerName = "James Vowles";
        williamsFranchise.sponsor = "Atlassian";
        williamsFranchise.budget = 250;
        williamsFranchise.headquarters = "Grove, UK";
        williamsFranchise.championships = 9;
        williamsTeam.franchise = williamsFranchise;

        // 7. TGR Haas F1 Team
        Formula1 haasTeam = new Formula1();
        haasTeam.teamId = 7;
        haasTeam.teamName = "TGR Haas F1 Team";
        haasTeam.country = "USA";

        Franchise haasFranchise = new Franchise();
        haasFranchise.ownerName = "Ayao Komatsu";
        haasFranchise.sponsor = "Toyota";
        haasFranchise.budget = 250;
        haasFranchise.headquarters = "Kannapolis, USA";
        haasFranchise.championships = 0;
        haasTeam.franchise = haasFranchise;

        // 8. Visa Cash App Racing Bulls F1 Team
        Formula1 racingBullsTeam = new Formula1();
        racingBullsTeam.teamId = 8;
        racingBullsTeam.teamName = "Visa Cash App Racing Bulls F1 Team";
        racingBullsTeam.country = "Italy";

        Franchise racingBullsFranchise = new Franchise();
        racingBullsFranchise.ownerName = "Laurent Mekies";
        racingBullsFranchise.sponsor = "Visa";
        racingBullsFranchise.budget = 250;
        racingBullsFranchise.headquarters = "Faenza, Italy";
        racingBullsFranchise.championships = 0;
        racingBullsTeam.franchise = racingBullsFranchise;

        // 9. Audi Revolut F1 Team
        Formula1 audiTeam = new Formula1();
        audiTeam.teamId = 9;
        audiTeam.teamName = "Audi Revolut F1 Team";
        audiTeam.country = "Germany";

        Franchise audiFranchise = new Franchise();
        audiFranchise.ownerName = "Jonathan Wheatley";
        audiFranchise.sponsor = "Revolut";
        audiFranchise.budget = 300;
        audiFranchise.headquarters = "Hinwil, Switzerland";
        audiFranchise.championships = 0;
        audiTeam.franchise = audiFranchise;

        // 10. Cadillac Formula 1 Team
        Formula1 cadillacTeam = new Formula1();
        cadillacTeam.teamId = 10;
        cadillacTeam.teamName = "Cadillac Formula 1 Team";
        cadillacTeam.country = "USA";

        Franchise cadillacFranchise = new Franchise();
        cadillacFranchise.ownerName = "Graham Watson";
        cadillacFranchise.sponsor = "Cadillac";
        cadillacFranchise.budget = 250;
        cadillacFranchise.headquarters = "Silverstone, UK";
        cadillacFranchise.championships = 0;
        cadillacTeam.franchise = cadillacFranchise;

        // Execute all (exact TrainExecutor structure)
        mclarenTeam.getFormulaDetails();
        mercedesTeam.getFormulaDetails();
        redBullTeam.getFormulaDetails();
        ferrariTeam.getFormulaDetails();
        astonMartinTeam.getFormulaDetails();
        williamsTeam.getFormulaDetails();
        haasTeam.getFormulaDetails();
        racingBullsTeam.getFormulaDetails();
        audiTeam.getFormulaDetails();
        cadillacTeam.getFormulaDetails();
    }
}
