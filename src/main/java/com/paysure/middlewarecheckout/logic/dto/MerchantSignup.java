package com.paysure.middlewarecheckout.logic.dto;

public class MerchantSignup {
    private String FirstName;

    private String LastName;

    //[Required]
    private String Address;

    private String MerchantName;

    private String Phone;

    private String Email;

    private String Password;

    private String RegBusinessNo;

    private String PasswordConfirmation;

    private int MerchantTypeId;

    private String Role;


    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public String getMerchantName() {
        return MerchantName;
    }

    public void setMerchantName(String merchantName) {
        MerchantName = merchantName;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {
        Phone = phone;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public String getRegBusinessNo() {
        return RegBusinessNo;
    }

    public void setRegBusinessNo(String regBusinessNo) {
        RegBusinessNo = regBusinessNo;
    }

    public String getPasswordConfirmation() {
        return PasswordConfirmation;
    }

    public void setPasswordConfirmation(String passwordConfirmation) {
        PasswordConfirmation = passwordConfirmation;
    }

    public int getMerchantTypeId() {
        return MerchantTypeId;
    }

    public void setMerchantTypeId(int merchantTypeId) {
        MerchantTypeId = merchantTypeId;
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }
}
