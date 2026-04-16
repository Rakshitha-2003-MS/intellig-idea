package com.fortis.hospitalapp;

import com.fortis.hospitalapp.doctor.Doctor;
import com.fortis.hospitalapp.hospital.Hospital;

public class HospitalExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started..");

        Hospital hospital = new Hospital();

        Doctor doctorOne = new Doctor();

        doctorOne.setDoctorId(102);
        doctorOne.setDoctorName("Dr Anup Sharma");
        doctorOne.setDesignation("Managing Director");
        doctorOne.setSpecialization("Cardiologist");
        doctorOne.setExperience("15 years");
        doctorOne.setFees(2800);

        hospital.createDoctor(doctorOne);

        Doctor doctorTwo = new Doctor();
        doctorTwo.setDoctorId(102);
        doctorTwo.setDoctorName("Dr Anjali Gupta");
        doctorTwo.setDesignation("Chair Person");
        doctorTwo.setSpecialization("Pediatrician");
        doctorTwo.setExperience("25 years");
        doctorTwo.setFees(1800);

        hospital.createDoctor(doctorTwo);

        Doctor doctorThree = new Doctor();
        doctorThree.setDoctorId(103);
        doctorThree.setDoctorName("Dr Ravi Kumar");
        doctorThree.setDesignation("Senior Consultant");
        doctorThree.setSpecialization("Cardiologist");
        doctorThree.setExperience("18 years");
        doctorThree.setFees(2000);

        hospital.createDoctor(doctorThree);

        Doctor doctorFour = new Doctor();
        doctorFour.setDoctorId(104);
        doctorFour.setDoctorName("Dr Meera Nair");
        doctorFour.setDesignation("Consultant");
        doctorFour.setSpecialization("Dermatologist");
        doctorFour.setExperience("12 years");
        doctorFour.setFees(1500);

        hospital.createDoctor(doctorFour);

        Doctor doctorFive = new Doctor();
        doctorFive.setDoctorId(105);
        doctorFive.setDoctorName("Dr Suresh Babu");
        doctorFive.setDesignation("Head of Department");
        doctorFive.setSpecialization("Orthopedic");
        doctorFive.setExperience("22 years");
        doctorFive.setFees(2200);

        hospital.createDoctor(doctorFive);

        Doctor doctorSix = new Doctor();
        doctorSix.setDoctorId(106);
        doctorSix.setDoctorName("Dr Priya Sharma");
        doctorSix.setDesignation("Consultant");
        doctorSix.setSpecialization("Gynecologist");
        doctorSix.setExperience("14 years");
        doctorSix.setFees(1700);

        hospital.createDoctor(doctorSix);

        Doctor doctorSeven = new Doctor();
        doctorSeven.setDoctorId(107);
        doctorSeven.setDoctorName("Dr Manohar Reddy");
        doctorSeven.setDesignation("Senior Surgeon");
        doctorSeven.setSpecialization("Neurologist");
        doctorSeven.setExperience("20 years");
        doctorSeven.setFees(2500);

        hospital.createDoctor(doctorSeven);

        Doctor doctorEight = new Doctor();
        doctorEight.setDoctorId(108);
        doctorEight.setDoctorName("Dr Kavya Shetty");
        doctorEight.setDesignation("Consultant");
        doctorEight.setSpecialization("ENT Specialist");
        doctorEight.setExperience("10 years");
        doctorEight.setFees(1400);

        hospital.createDoctor(doctorEight);

        Doctor doctorNine = new Doctor();
        doctorNine.setDoctorId(109);
        doctorNine.setDoctorName("Dr Rohit Jain");
        doctorNine.setDesignation("Associate Consultant");
        doctorNine.setSpecialization("Psychiatrist");
        doctorNine.setExperience("9 years");
        doctorNine.setFees(1600);

        hospital.createDoctor(doctorNine);

        Doctor doctorTen = new Doctor();
        doctorTen.setDoctorId(110);
        doctorTen.setDoctorName("Dr Lakshmi Devi");
        doctorTen.setDesignation("Chief Medical Officer");
        doctorTen.setSpecialization("General Physician");
        doctorTen.setExperience("28 years");
        doctorTen.setFees(1900);

        hospital.createDoctor(doctorTen);

        hospital.getDoctorDetails();


        boolean expUpdated = hospital.updateDoctorExpByName("16 years", "Dr Anup Sharma");
        System.out.println(expUpdated);

        hospital.getDoctorDetails();

        int doctorIdByName = hospital.getDoctorIdByName("Dr Anjali Gupta");
        System.out.println("The doctor id of " + doctorTwo.getDoctorName() + " is: " + doctorIdByName);

        hospital.getDoctorDetails();

        boolean isFeesUpdated = hospital.updateFeesByDoctorName("Dr Ravi Kumar", 2500);
        System.out.println(isFeesUpdated);

        hospital.getDoctorDetails();

        boolean isDesignationUpdated = hospital.updateDesignationByDoctorId(104, "Senior Consultant");
        System.out.println(isDesignationUpdated);

        hospital.getDoctorDetails();

        boolean isFeesUpdatedById = hospital.updateFeesByDoctorId(105, 2500);
        System.out.println(isFeesUpdatedById);

        hospital.getDoctorDetails();

        boolean isDesignationUpdatedByName = hospital.updateDesignationByDoctorName("Dr Rohit Jain", "Chief Consultant");
        System.out.println(isDesignationUpdatedByName);

        hospital.getDoctorDetails();

        String designation = hospital.getDesignationByDoctorName("Dr Ravi Kumar");
        System.out.println(designation);

        hospital.getDoctorDetails();

        int fees = hospital.getFeesByDoctorId(105);
        System.out.println("Doctor fees is : " + fees);

        hospital.getDoctorDetails();

        hospital.getSpecializations();


        System.out.println("Main Ended..");

    }
}
