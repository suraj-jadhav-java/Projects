package com.suraj.studentmanagementsystem.dto;

import com.suraj.studentmanagementsystem.entity.Gender;
import com.suraj.studentmanagementsystem.entity.StudAddressEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToOne;

import java.time.LocalDate;

public class StudDetailsDto {
    private Long id;
    private String studName;
    private String email;
    private Integer age;
    private String phoneNo;

    @OneToOne(cascade = CascadeType.ALL)
    private StudAddressDto studAddressDto;

    private LocalDate dateOfBirth;
    private Gender gender;

    public StudDetailsDto() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public StudAddressDto getStudAddressDto() {
        return studAddressDto;
    }

    public void setStudAddressDto(StudAddressDto studAddressDto) {
        this.studAddressDto = studAddressDto;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public Gender getGender() {
        return gender;
    }

    public Integer getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public String getStudName() {
        return studName;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public void setStudName(String studName) {
        this.studName = studName;
    }
}
