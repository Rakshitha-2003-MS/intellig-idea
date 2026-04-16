package com.paytm.transaction;

import com.paytm.transaction.account.Account;
import com.paytm.transaction.paytm.Paytm;

public class PaytmExecutor {
    public static void main(String[] args) {
        System.out.println("Main begins..");

        Account account = new Account();

        Paytm paytmUserOne = new Paytm();

        paytmUserOne.setUserId(1);
        paytmUserOne.setUserName("Rakshitha M S");
        paytmUserOne.setMobileNumber(7411254225L);
        paytmUserOne.setEmail("rakshitha123@gamil.com");
        paytmUserOne.setUpiId("74117377@ybl");
        paytmUserOne.setBankName("Union Bank of India");

        account.createAccount(paytmUserOne);

        account.getAccountDetails();


        System.out.println("Main ends..");
    }
}

