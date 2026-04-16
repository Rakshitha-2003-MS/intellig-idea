package com.facebook.usermanager.useraccount;

public class UserAccount {

        private int uId;
        private String fName ;
        private String sName ;
        private String dob ;
        private String email ;
        private long mobileNumber;
        private String password ;
        private String gender ;

        public UserAccount(){

        }

        public void setUserId(int uId){
            this.uId = uId;
        }
        public int getUserId(){
            return this.uId;
        }

        public void setFirstName(String fName){
            this.fName = fName;
        }
        public String getFirstName(){
            return this.fName;
        }

        public void setSurName(String sName){
            this.sName = sName;
        }
        public String getSurName(){
            return this.sName;
        }

        public void setDob(String dob){
            this.dob = dob;
        }
        public String getDob(){
            return this.dob;
        }

        public void setEmail(String email){
            this.email = email;
        }
        public String getEmail(){
            return this.email;
        }

        public void setMobileNumber(long mobileNumber) {
            this.mobileNumber = mobileNumber;
        }

        public long getMobileNumber() {
            return mobileNumber;
        }

    public void setPassword(String password){
                this.password = password;
        }
        public String getPassword(){
            return this.password;
        }

        public void setGender(String gender){
            this.gender = gender;
        }
        public String getGender(){
            return this.gender;
        }
}
