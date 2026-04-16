package com.facebook.usermanager;

import com.facebook.usermanager.facebook.Facebook;
import com.facebook.usermanager.useraccount.UserAccount;

public class FacebookExecutor {
    public static void main(String[] args) {

            Facebook facebook = new Facebook();

            UserAccount firstUser = new UserAccount();
            firstUser.setUserId(1);
            firstUser.setFirstName("Rakshitha");
            firstUser.setSurName("M S");
            firstUser.setDob("10-01-2004");
            firstUser.setEmail("rakshithams106@gmail.com");
            firstUser.setMobileNumber(7411254225L);
            firstUser.setPassword("Rakshitha@2004");
            firstUser.setGender("Female");

            boolean userOne = facebook.createAccount(firstUser);
            System.out.println(userOne);

            UserAccount secondUser = new UserAccount();
            secondUser.setUserId(2);
            secondUser.setFirstName("Prasad");
            secondUser.setSurName("M S");
            secondUser.setDob("10-01-2004");
            secondUser.setEmail("prasadms113@gmail.com");
            secondUser.setMobileNumber(9902240604L);
            secondUser.setPassword("Prasad@2001");
            secondUser.setGender("Male");

            boolean userTwo = facebook.createAccount(secondUser);
            System.out.println(userTwo);

            UserAccount thirdUser = new UserAccount();
            thirdUser.setUserId(3);
            thirdUser.setFirstName("Shankar");
            thirdUser.setSurName("M D");
            thirdUser.setDob("31-01-1975");
            thirdUser.setEmail("shankarmd31@gmail.com");
            thirdUser.setMobileNumber(9901268830L);
            thirdUser.setPassword("Shankar$31");
            thirdUser.setGender("Male");

            boolean userThree = facebook.createAccount(thirdUser);
            System.out.println(userThree);

            UserAccount fourthUser = new UserAccount();
            fourthUser.setUserId(4);
            fourthUser.setFirstName("Ananya");
            fourthUser.setSurName("R");
            fourthUser.setDob("15-08-2002");
            fourthUser.setEmail("ananyar@gmail.com");
            fourthUser.setMobileNumber(9902597614L);
            fourthUser.setPassword("Ananya@123");
            fourthUser.setGender("Female");

            boolean userFour = facebook.createAccount(fourthUser);
            System.out.println(userFour);

            UserAccount fifthUser = new UserAccount();
            fifthUser.setUserId(5);
            fifthUser.setFirstName("Kiran");
            fifthUser.setSurName("Kumar");
            fifthUser.setDob("22-05-2001");
            fifthUser.setEmail("kirankumar@gmail.com");
            fifthUser.setMobileNumber(8952270604L);
            fifthUser.setPassword("Kiran@456");
            fifthUser.setGender("Male");

            boolean userFive = facebook.createAccount(fifthUser);
            System.out.println(userFive);

            UserAccount sixthUser = new UserAccount();
            sixthUser.setUserId(6);
            sixthUser.setFirstName("Sneha");
            sixthUser.setSurName("P");
            sixthUser.setDob("09-11-2003");
            sixthUser.setEmail("snehap@gmail.com");
            sixthUser.setMobileNumber(9902896253L);
            sixthUser.setPassword("Sneha@789");
            sixthUser.setGender("Female");

            boolean userSix = facebook.createAccount(sixthUser);
            System.out.println(userSix);

            UserAccount seventhUser = new UserAccount();
            seventhUser.setUserId(7);
            seventhUser.setFirstName("Arjun");
            seventhUser.setSurName("Rao");
            seventhUser.setDob("18-03-2000");
            seventhUser.setEmail("arjunrao@gmail.com");
            seventhUser.setMobileNumber(9852243609L);
            seventhUser.setPassword("Arjun@321");
            seventhUser.setGender("Male");

            boolean userSeven = facebook.createAccount(seventhUser);
            System.out.println(userSeven);

            UserAccount eighthUser = new UserAccount();
            eighthUser.setUserId(8);
            eighthUser.setFirstName("Divya");
            eighthUser.setSurName("S");
            eighthUser.setDob("27-07-2002");
            eighthUser.setEmail("divyas@gmail.com");
            eighthUser.setMobileNumber(8902240777L);
            eighthUser.setPassword("Divya@654");
            eighthUser.setGender("Female");

            boolean userEight = facebook.createAccount(eighthUser);
            System.out.println(userEight);

            facebook.getAccountDetails();

            boolean isEmailUpdated = facebook.updateEmailByUserId(3, "shankarnew@gmail.com");
            System.out.println("Email id updated successfully :" + isEmailUpdated);

            facebook.getAccountDetails();

            boolean isMobileNumberUpdated = facebook.updateMobileNumberByFirstName("Arjun", 8876543210L);
            System.out.println(isMobileNumberUpdated);

            facebook.getAccountDetails();

            boolean isPasswordUpdated = facebook.updatePasswordByEmail("snehap@gmail.com", "Sneha#0911");
            System.out.println(isPasswordUpdated);

            facebook.getAccountDetails();

            facebook.getAllAccountsEmail();

            System.out.println("----Main Ended----");
    }
}
