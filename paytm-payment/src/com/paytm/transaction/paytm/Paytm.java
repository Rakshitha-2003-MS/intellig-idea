package com.paytm.transaction.paytm;

public class Paytm {

        private int userId;
        private String userName;
        private long mobileNumber;
        private String email;
        private String upiId;
        private String bankName;

        public void setUserId(int userId) {
            this.userId = userId;
        }

        public int getUserId() {
            return this.userId;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getUserName() {
            return this.userName;
        }

        public void setMobileNumber(long mobileNumber) {
            this.mobileNumber = mobileNumber;
        }

        public long getMobileNumber() {
            return this.mobileNumber;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getEmail() {
            return this.email;
        }

        public void setUpiId(String upiId) {
            this.upiId = upiId;
        }

        public String getUpiId() {
            return this.upiId;
        }

        public void setBankName(String bankName) {
            this.bankName = bankName;
        }

        public String getBankName() {
            return this.bankName;
        }
    }
