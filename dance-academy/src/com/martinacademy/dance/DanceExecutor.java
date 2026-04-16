package com.martinacademy.dance;

import com.martinacademy.dance.dance.Dance;
import com.martinacademy.dance.form.Form;

public class DanceExecutor {

    public static void main(String[] args) {

        // 1. Bharatanatyam - Rukmini Devi
        Dance bharatanatyamDance = new Dance();
        bharatanatyamDance.danceId = 1;
        bharatanatyamDance.dancerName = "Rukmini Devi Arundale";
        bharatanatyamDance.country = "India";
        Form bharatanatyamForm = new Form();
        bharatanatyamForm.formName = "Bharatanatyam";
        bharatanatyamForm.origin = "Tamil Nadu";
        bharatanatyamForm.steps = 108;
        bharatanatyamForm.classical = true;
        bharatanatyamForm.costume = "Temple Saree";
        bharatanatyamDance.form = bharatanatyamForm;

        // 2. Kathak - Birju Maharaj
        Dance kathakDance = new Dance();
        kathakDance.danceId = 2;
        kathakDance.dancerName = "Birju Maharaj";
        kathakDance.country = "India";
        Form kathakForm = new Form();
        kathakForm.formName = "Kathak";
        kathakForm.origin = "North India";
        kathakForm.steps = 96;
        kathakForm.classical = true;
        kathakForm.costume = "Ghagra Choli";
        kathakDance.form = kathakForm;

        // 3. Kuchipudi - Yamini Krishnamurthy
        Dance kuchipudiDance = new Dance();
        kuchipudiDance.danceId = 3;
        kuchipudiDance.dancerName = "Yamini Krishnamurthy";
        kuchipudiDance.country = "India";
        Form kuchipudiForm = new Form();
        kuchipudiForm.formName = "Kuchipudi";
        kuchipudiForm.origin = "Andhra Pradesh";
        kuchipudiForm.steps = 120;
        kuchipudiForm.classical = true;
        kuchipudiForm.costume = "Saree with Dhoti";
        kuchipudiDance.form = kuchipudiForm;

        // 4. Odissi - Kelucharan Mohapatra
        Dance odissiDance = new Dance();
        odissiDance.danceId = 4;
        odissiDance.dancerName = "Kelucharan Mohapatra";
        odissiDance.country = "India";
        Form odissiForm = new Form();
        odissiForm.formName = "Odissi";
        odissiForm.origin = "Odisha";
        odissiForm.steps = 64;
        odissiForm.classical = true;
        odissiForm.costume = "Sambalpuri Saree";
        odissiDance.form = odissiForm;

        // 5. Manipuri - Guru Bipin Singh
        Dance manipuriDance = new Dance();
        manipuriDance.danceId = 5;
        manipuriDance.dancerName = "Guru Bipin Singh";
        manipuriDance.country = "India";
        Form manipuriForm = new Form();
        manipuriForm.formName = "Manipuri";
        manipuriForm.origin = "Manipur";
        manipuriForm.steps = 72;
        manipuriForm.classical = true;
        manipuriForm.costume = "Potloi";
        manipuriDance.form = manipuriForm;

        // 6. Mohiniyattam - Kalamandalam Kalyanikutty
        Dance mohiniyattamDance = new Dance();
        mohiniyattamDance.danceId = 6;
        mohiniyattamDance.dancerName = "Kalamandalam Kalyanikutty";
        mohiniyattamDance.country = "India";
        Form mohiniyattamForm = new Form();
        mohiniyattamForm.formName = "Mohiniyattam";
        mohiniyattamForm.origin = "Kerala";
        mohiniyattamForm.steps = 80;
        mohiniyattamForm.classical = true;
        mohiniyattamForm.costume = "Kasavu Saree";
        mohiniyattamDance.form = mohiniyattamForm;

        // 7. Kathakali - Guru Kunchu Kurup
        Dance kathakaliDance = new Dance();
        kathakaliDance.danceId = 7;
        kathakaliDance.dancerName = "Guru Kunchu Kurup";
        kathakaliDance.country = "India";
        Form kathakaliForm = new Form();
        kathakaliForm.formName = "Kathakali";
        kathakaliForm.origin = "Kerala";
        kathakaliForm.steps = 101;
        kathakaliForm.classical = true;
        kathakaliForm.costume = "Vesham Makeup";
        kathakaliDance.form = kathakaliForm;

        // 8. Sattriya - Raseswar Saikia Barbayan
        Dance sattriyaDance = new Dance();
        sattriyaDance.danceId = 8;
        sattriyaDance.dancerName = "Raseswar Saikia Barbayan";
        sattriyaDance.country = "India";
        Form sattriyaForm = new Form();
        sattriyaForm.formName = "Sattriya";
        sattriyaForm.origin = "Assam";
        sattriyaForm.steps = 68;
        sattriyaForm.classical = true;
        sattriyaForm.costume = "Makhela Chador";
        sattriyaDance.form = sattriyaForm;

        // 9. Ballet - Anna Pavlova
        Dance balletDance = new Dance();
        balletDance.danceId = 9;
        balletDance.dancerName = "Anna Pavlova";
        balletDance.country = "Russia";
        Form balletForm = new Form();
        balletForm.formName = "Ballet";
        balletForm.origin = "France";
        balletForm.steps = 150;
        balletForm.classical = true;
        balletForm.costume = "Tutu";
        balletDance.form = balletForm;

        // 10. Flamenco - Antonio Gades
        Dance flamencoDance = new Dance();
        flamencoDance.danceId = 10;
        flamencoDance.dancerName = "Antonio Gades";
        flamencoDance.country = "Spain";
        Form flamencoForm = new Form();
        flamencoForm.formName = "Flamenco";
        flamencoForm.origin = "Andalusia";
        flamencoForm.steps = 88;
        flamencoForm.classical = false;
        flamencoForm.costume = "Flamenco Dress";
        flamencoDance.form = flamencoForm;

        // 11. Salsa - Eddie Torres
        Dance salsaDance = new Dance();
        salsaDance.danceId = 11;
        salsaDance.dancerName = "Eddie Torres";
        salsaDance.country = "Cuba";
        Form salsaForm = new Form();
        salsaForm.formName = "Salsa";
        salsaForm.origin = "Cuba";
        salsaForm.steps = 104;
        salsaForm.classical = false;
        salsaForm.costume = "Latin Wear";
        salsaDance.form = salsaForm;

        // 12. Tango - Carlos Gardel
        Dance tangoDance = new Dance();
        tangoDance.danceId = 12;
        tangoDance.dancerName = "Carlos Gardel";
        tangoDance.country = "Argentina";
        Form tangoForm = new Form();
        tangoForm.formName = "Tango";
        tangoForm.origin = "Buenos Aires";
        tangoForm.steps = 76;
        tangoForm.classical = false;
        tangoForm.costume = "Tango Suit";
        tangoDance.form = tangoForm;

        // 13. Hula - Iolani Luahine
        Dance hulaDance = new Dance();
        hulaDance.danceId = 13;
        hulaDance.dancerName = "Iolani Luahine";
        hulaDance.country = "Hawaii";
        Form hulaForm = new Form();
        hulaForm.formName = "Hula";
        hulaForm.origin = "Hawaii";
        hulaForm.steps = 92;
        hulaForm.classical = false;
        hulaForm.costume = "Grass Skirt";
        hulaDance.form = hulaForm;

        // 14. Bhangra - Folk Dance
        Dance bhangraDance = new Dance();
        bhangraDance.danceId = 14;
        bhangraDance.dancerName = "Gurdeep Pandher";
        bhangraDance.country = "India";
        Form bhangraForm = new Form();
        bhangraForm.formName = "Bhangra";
        bhangraForm.origin = "Punjab";
        bhangraForm.steps = 110;
        bhangraForm.classical = false;
        bhangraForm.costume = "Punjabi Kurta";
        bhangraDance.form = bhangraForm;

        // 15. Garba - Folk Dance
        Dance garbaDance = new Dance();
        garbaDance.danceId = 15;
        garbaDance.dancerName = "Falguni Pathak";
        garbaDance.country = "India";
        Form garbaForm = new Form();
        garbaForm.formName = "Garba";
        garbaForm.origin = "Gujarat";
        garbaForm.steps = 98;
        garbaForm.classical = false;
        garbaForm.costume = "Chaniya Choli";
        garbaDance.form = garbaForm;

        // 16. Yakshagana - Siddendhra
        Dance yakshaganaDance = new Dance();
        yakshaganaDance.danceId = 16;
        yakshaganaDance.dancerName = "Siddendhra";
        yakshaganaDance.country = "India";
        Form yakshaganaForm = new Form();
        yakshaganaForm.formName = "Yakshagana";
        yakshaganaForm.origin = "Karnataka";
        yakshaganaForm.steps = 130;
        yakshaganaForm.classical = false;
        yakshaganaForm.costume = "Vesha";
        yakshaganaDance.form = yakshaganaForm;

        // 17. Lavani - Surekha Punekar
        Dance lavaniDance = new Dance();
        lavaniDance.danceId = 17;
        lavaniDance.dancerName = "Surekha Punekar";
        lavaniDance.country = "India";
        Form lavaniForm = new Form();
        lavaniForm.formName = "Lavani";
        lavaniForm.origin = "Maharashtra";
        lavaniForm.steps = 85;
        lavaniForm.classical = false;
        lavaniForm.costume = "Nauvari Saree";
        lavaniDance.form = lavaniForm;

        // 18. Ghoomar - Folk Dance
        Dance ghoomarDance = new Dance();
        ghoomarDance.danceId = 18;
        ghoomarDance.dancerName = "Deepali Goyal";
        ghoomarDance.country = "India";
        Form ghoomarForm = new Form();
        ghoomarForm.formName = "Ghoomar";
        ghoomarForm.origin = "Rajasthan";
        ghoomarForm.steps = 75;
        ghoomarForm.classical = false;
        ghoomarForm.costume = "Ghagra";
        ghoomarDance.form = ghoomarForm;

        // 19. Chhau - Dhananjay Das
        Dance chhauDance = new Dance();
        chhauDance.danceId = 19;
        chhauDance.dancerName = "Dhananjay Das";
        chhauDance.country = "India";
        Form chhauForm = new Form();
        chhauForm.formName = "Chhau";
        chhauForm.origin = "West Bengal";
        chhauForm.steps = 112;
        chhauForm.classical = false;
        chhauForm.costume = "Mask";
        chhauDance.form = chhauForm;

        // 20. Contemporary - Alarmel Valli
        Dance contemporaryDance = new Dance();
        contemporaryDance.danceId = 20;
        contemporaryDance.dancerName = "Alarmel Valli";
        contemporaryDance.country = "India";
        Form contemporaryForm = new Form();
        contemporaryForm.formName = "Contemporary";
        contemporaryForm.origin = "Modern";
        contemporaryForm.steps = 140;
        contemporaryForm.classical = false;
        contemporaryForm.costume = "Modern Wear";
        contemporaryDance.form = contemporaryForm;

        // Execute all 20 dances
        bharatanatyamDance.getDanceDetails();
        kathakDance.getDanceDetails();
        kuchipudiDance.getDanceDetails();
        odissiDance.getDanceDetails();
        manipuriDance.getDanceDetails();
        mohiniyattamDance.getDanceDetails();
        kathakaliDance.getDanceDetails();
        sattriyaDance.getDanceDetails();
        balletDance.getDanceDetails();
        flamencoDance.getDanceDetails();
        salsaDance.getDanceDetails();
        tangoDance.getDanceDetails();
        hulaDance.getDanceDetails();
        bhangraDance.getDanceDetails();
        garbaDance.getDanceDetails();
        yakshaganaDance.getDanceDetails();
        lavaniDance.getDanceDetails();
        ghoomarDance.getDanceDetails();
        chhauDance.getDanceDetails();
        contemporaryDance.getDanceDetails();
    }

}
