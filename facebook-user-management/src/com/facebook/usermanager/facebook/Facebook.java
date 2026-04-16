package com.facebook.usermanager.facebook;

import com.facebook.usermanager.useraccount.UserAccount;

public class Facebook {

        UserAccount userAccounts[] = new UserAccount[8];
        int index;

        public boolean createAccount(UserAccount userAccount){
            boolean isAccountCreated = false;

            boolean isUidValid = false;
            boolean isFNameValid = false;
            boolean isSNameValid = false;
            boolean isDobValid = false;
            boolean isEidValid = false;
            boolean isMobileNumberValid = false;
            boolean isPasswordValid = false;
            boolean isGenValid = false;

            int uId = userAccount.getUserId();
            if(uId>0){
                isUidValid = true;
            }

            String fName = userAccount.getFirstName();
            if(fName != null && !fName.isEmpty()){
                isFNameValid = true ;
            }else{
                System.out.println("First name not valid");
            }

            String sName = userAccount.getSurName();
            if(sName != null && !sName.isEmpty()){
                isSNameValid = true;
            }else{
                System.out.println("Surname not valid");
            }

            String dob = userAccount.getDob();
            if(dob != null && !dob.isEmpty()){
                isDobValid = true;
            }else{
                System.out.println("Date of Birth not valid");
            }

            String email = userAccount.getEmail();
            if(email != null && !email.isEmpty()){
                isEidValid = true;
            }else{
                System.out.println("Email not valid");
            }

            long mobileNumber = userAccount.getMobileNumber();
            if(mobileNumber >0 ){
                isMobileNumberValid = true;
            }else{
                System.out.println("Mobile Number not valid");
            }

            String password = userAccount.getPassword();
            if(password != null && !password.isEmpty()){
                isPasswordValid = true;
            }else{
                System.out.println("Password not valid");
            }

            String gender = userAccount.getGender();
            if(gender != null && !gender.isEmpty()){
                isGenValid = true;
            }else{
                System.out.println("Gender not valid");
            }

            if(isUidValid == true && isFNameValid == true && isSNameValid == true && isDobValid == true && isEidValid == true && isMobileNumberValid == true && isPasswordValid == true && isGenValid == true){
                this.userAccounts[index++] = userAccount;
                isAccountCreated = true;
            }

            return isAccountCreated;
        }

        public void getAccountDetails(){

            System.out.println("Fetching Account Details...........");

            for(UserAccount userAccount : userAccounts){
                System.out.println("------------------------------------------");
                System.out.println("User id is : "+ userAccount.getUserId());
                System.out.println("First name is : "+ userAccount.getFirstName());
                System.out.println("Surname is : "+ userAccount.getSurName());
                System.out.println("Date of Birth is : "+ userAccount.getDob());
                System.out.println("Email ID is : "+ userAccount.getEmail());
                System.out.println("Mobile Number is : " + userAccount.getMobileNumber());
                System.out.println("Password is : "+ userAccount.getPassword());
                System.out.println("Gender is : "+ userAccount.getGender());
                System.out.println("------------------------------------------");
            }
        }

    public boolean updateEmailByUserId(int userId, String newEmail) {
        boolean isEmailUpdated = false;
        for(int index = 0; index < userAccounts.length; index++) {
            if (userId == userAccounts[index].getUserId()){
                userAccounts[index].setEmail(newEmail);
                isEmailUpdated = true;
            }
        }
        return isEmailUpdated;
    }

    public boolean updateMobileNumberByFirstName(String firstName, long newMobileNumber) {
            boolean isMobileNumberUpdated = false;
            for(int index = 0; index < userAccounts.length; index++) {
            if (userAccounts[index].getFirstName().equals(firstName)) {
                userAccounts[index].setMobileNumber(newMobileNumber);
                isMobileNumberUpdated = true;
            }
        }
        return isMobileNumberUpdated;
    }

    public boolean updatePasswordByEmail(String email, String newPassword) {
        boolean isPasswordUpdated = false;
        for (int index = 0; index < userAccounts.length; index++) {
            UserAccount userAcc = userAccounts[index];
            if (userAcc.getEmail().equalsIgnoreCase(email)) {
                userAcc.setPassword(newPassword);
                 isPasswordUpdated = true;
            }
        }
        return isPasswordUpdated;
    }

    public void getAllAccountsEmail() {
        System.out.println("ALl Users EmailId are:");
        for (int index = 0; index < userAccounts.length; index++) {
            UserAccount userAccount = userAccounts[index];
            if (userAccount != null) {
                System.out.println(userAccount.getEmail());
            }
        }
    }
}
