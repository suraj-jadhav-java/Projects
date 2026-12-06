package com.suraj.studentmanagementsystem.dto;


public class StudAddressDto {
    private String city;
    private String subDistrict;
    private String district;
    private String state;
    private String country;

    public StudAddressDto() {}

    public String getSubDistrict() {
        return subDistrict;
    }

    public String getCountry() {
        return country;
    }

    public String getDistrict() {
        return district;
    }

    public String getState() {
        return state;
    }

    public String getCity() {
        return city;
    }

    public void setSubDistrict(String subDistrict) {
        this.subDistrict = subDistrict;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
