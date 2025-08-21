package com.example.portal.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ClientInfoRequest {

    // Personal
    @NotBlank @Size(max = 100)
    private String firstName;
    @NotBlank @Size(max = 100)
    private String lastName;
    @NotBlank @Email @Size(max = 255)
    private String email;
    @NotBlank @Size(max = 50)
    private String phone;

    // Address
    @NotBlank @Size(max = 255)
    private String streetAddress;
    @NotBlank @Size(max = 100)
    private String city;
    @NotBlank @Size(max = 100)
    private String province;
    @NotBlank @Size(max = 20)
    private String zipCode;

    // Preferences
    @NotBlank @Size(max = 20)
    private String contactMethod; // email | phone | both
    @Size(max = 20)
    private String bestTimeToCall; // morning | afternoon | evening | anytime

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getStreetAddress() { return streetAddress; }
    public void setStreetAddress(String streetAddress) { this.streetAddress = streetAddress; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getProvince() { return province; }
    public void setProvince(String province) { this.province = province; }
    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }
    public String getContactMethod() { return contactMethod; }
    public void setContactMethod(String contactMethod) { this.contactMethod = contactMethod; }
    public String getBestTimeToCall() { return bestTimeToCall; }
    public void setBestTimeToCall(String bestTimeToCall) { this.bestTimeToCall = bestTimeToCall; }
}

