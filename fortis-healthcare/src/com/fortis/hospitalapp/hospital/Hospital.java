package com.fortis.hospitalapp.hospital;

import com.fortis.hospitalapp.doctor.Doctor;

public class Hospital {

    Doctor doctors[] = new Doctor[10];
    int index;

    public boolean createDoctor(Doctor doctor) {
        boolean isDoctorCreated = false;

        boolean isDoctorIdValid = false;
        boolean isDoctorNameValid = false;
        boolean isDesignationValid = false;
        boolean isSpecializationValid = false;
        boolean isExperiencedValid = false;
        boolean isFeesValid = false;

        int doctorId = doctor.getDoctorId();
        if (doctorId > 0)
            isDoctorIdValid = true;

        String doctorName = doctor.getDoctorName();
        if (doctorName != null && !doctorName.isEmpty())
            isDoctorNameValid = true;

        String designation = doctor.getDesignation();
        if (designation != null && !designation.isEmpty())
            isDesignationValid = true;

        String specialization = doctor.getSpecialization();
        if (specialization != null && !specialization.isEmpty())
            isSpecializationValid = true;

        String experience = doctor.getExperience();
        if (experience != null && !experience.isEmpty())
            isExperiencedValid = true;

        int fees = doctor.getFees();
        if (fees > 0)
            isFeesValid = true;

        if (isDoctorIdValid && isDoctorNameValid && isDesignationValid && isSpecializationValid && isExperiencedValid && isFeesValid) {
            this.doctors[index++] = doctor;
            isDoctorCreated = true;
        }
        return isDoctorCreated;
    }

    public void getDoctorDetails() {
        for (Doctor doctor : doctors) {
            System.out.println("---------------------------------------");
            System.out.println("The doctor id is: " + doctor.getDoctorId());
            System.out.println("The doctor name is: " + doctor.getDoctorName());
            System.out.println("The doctor designation is: " + doctor.getDesignation());
            System.out.println("The specialization of a doctor is: " + doctor.getSpecialization());
            System.out.println("The doctor experience is: " + doctor.getExperience());
            System.out.println("The doctor fees is: " + doctor.getFees());
            System.out.println("------------------------------------------");
        }
    }

    public boolean updateDoctorExpByName(String updatedExp, String doctorName) {
        boolean isDoctorExpUpdated = false;

        if (doctorName != null && updatedExp != null) {
            for (int index = 0; index < doctors.length; index++) {
                Doctor doctor = doctors[index];
                if (doctorName.equals(doctor.getDoctorName())) {
                    doctor.setExperience(updatedExp);
                    isDoctorExpUpdated = true;
                } else System.out.println(doctorName + "Doctor name not found!!");
            }
        }
        return isDoctorExpUpdated;
    }

    public int getDoctorIdByName(String doctorName){
        int doctorId =0;
        if(doctorName !=null){
            for(int index = 0; index< doctors.length; index++ ){
                if(doctorName.equals(doctors[index].getDoctorName())){
                    doctorId = doctors[index].getDoctorId();
                }
            }
        }
        return doctorId;
    }

    public boolean updateFeesByDoctorName(String doctorName, int newFees) {
        boolean isFeesUpdated = false;

        for (int index = 0; index < doctors.length; index++) {
            Doctor doctor = doctors[index];
            if (doctor != null && doctor.getDoctorName().equalsIgnoreCase(doctorName)) {
                doctor.setFees(newFees);
                isFeesUpdated = true;
            }
        }

        return isFeesUpdated;
    }

    public boolean updateDesignationByDoctorId(int doctorId, String newDesignation) {
        boolean isDesignationUpdated = false;

        for (int index = 0; index < doctors.length; index++) {
            Doctor doctor = doctors[index];
            if (doctor != null && doctor.getDoctorId() == doctorId) {
                doctor.setDesignation(newDesignation);
                isDesignationUpdated = true;
            }
        }

        return isDesignationUpdated;
    }

    public boolean updateFeesByDoctorId(int doctorId, int newFees) {
        boolean isFeesUpdated = false;

        for (int index = 0; index < doctors.length; index++) {
            Doctor doctor = doctors[index];
            if (doctor != null && doctor.getDoctorId() == doctorId) {
                doctor.setFees(newFees);
                isFeesUpdated = true;
            }
        }

        return isFeesUpdated;
    }

    public boolean updateDesignationByDoctorName(String doctorName, String newDesignation) {
        boolean isDesignationUpdated = false;

        for (int index = 0; index < doctors.length; index++) {
            Doctor doctor = doctors[index];
            if (doctor != null && doctor.getDoctorName().equalsIgnoreCase(doctorName)) {
                doctor.setDesignation(newDesignation);
                isDesignationUpdated = true;
            }
        }

        return isDesignationUpdated;
    }

    public String getDesignationByDoctorName(String doctorName) {
        for (int index = 0; index < doctors.length; index++) {
            Doctor doctor = doctors[index];
            if (doctor != null && doctor.getDoctorName().equalsIgnoreCase(doctorName)) {
                return doctor.getDesignation();
            }
        }
        return null;
    }

    public int getFeesByDoctorId(int doctorId) {
        for (int index = 0; index < doctors.length; index++) {
            Doctor doctor = doctors[index];
            if (doctor != null && doctor.getDoctorId() == doctorId) {
                return doctor.getFees();
            }
        }
        return 0;
    }

    public void getSpecializations() {
        System.out.println("Doctor Specializations are:");
        for (Doctor doctor : doctors) {
            if (doctor != null) {
                System.out.println(doctor.getSpecialization());
            }
        }
    }
}
