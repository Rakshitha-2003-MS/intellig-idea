package com.paytm.transaction.account;

import com.paytm.transaction.paytm.Paytm;

public class Account {

        Paytm  paytm;

        public boolean createAccount(Paytm paytm) {
            boolean isAccountCreated = false;

            boolean isUserIdValid = false;
            boolean isUserNameValid = false;
            boolean isMobileNumberValid = false;
            boolean isEmailValid = false;
            boolean isUpiIdValid = false;
            boolean isBankNameValid = false;

            int userId = paytm.getUserId();
            if (userId > 0) {
                isUserIdValid = true;
            } else {
                System.out.println("User ID not valid");
            }

            String userName = paytm.getUserName();
            if (userName != null && !userName.isEmpty()) {
                isUserNameValid = true;
            } else {
                System.out.println("User name not valid");
            }

            long mobileNumber = paytm.getMobileNumber();
            if (mobileNumber > 0) {
                isMobileNumberValid = true;
            } else {
                System.out.println("Mobile number not valid");
            }

            String email = paytm.getEmail();
            if (email != null && !email.isEmpty()) {
                isEmailValid = true;
            } else {
                System.out.println("Email not valid");
            }

            String upiId = paytm.getUpiId();
            if (upiId != null && !upiId.isEmpty()) {
                isUpiIdValid = true;
            } else {
                System.out.println("UPI ID not valid");
            }

            String bankName = paytm.getBankName();
            if (bankName != null && !bankName.isEmpty()) {
                isBankNameValid = true;
            } else {
                System.out.println("Bank name not valid");
            }

            if (isUserIdValid && isUserNameValid && isMobileNumberValid && isEmailValid && isUpiIdValid && isBankNameValid) {
                this.paytm = paytm;
                isAccountCreated = true;
            }

            return isAccountCreated;
        }

        public void getAccountDetails() {
                System.out.println("Fetching PhonePe Account Details............");
                System.out.println("User ID is : " + paytm.getUserId());
                System.out.println("User Name is : " + paytm.getUserName());
                System.out.println("Mobile Number is : " + paytm.getMobileNumber());
                System.out.println("Email is : " + paytm.getEmail());
                System.out.println("UPI ID is : " + paytm.getUpiId());
                System.out.println("Bank Name is : " + paytm.getBankName());

        }
    }
