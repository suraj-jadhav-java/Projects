package com.suraj.studentmanagementsystem.repository.specifications;

import com.suraj.studentmanagementsystem.entity.Gender;
import com.suraj.studentmanagementsystem.entity.StudDetailsEntity;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class StudentSpecifications {

    public static Specification<StudDetailsEntity> hasGender(Gender gender) {
        return ((root, query, criteriaBuilder) -> {
            return criteriaBuilder.equal(root.get("gender"), gender);
        });
    }

    public static Specification<StudDetailsEntity> ageGreaterThanEqualTo(int age) {
        return (((root, query, criteriaBuilder) -> {
            return criteriaBuilder.gt(root.get("age"), age);
        }));
    }


    public static Specification<StudDetailsEntity> hasName(String name) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("name")),
                        "%" + name.toLowerCase() + "%"
                );
    }


    public static Specification<StudDetailsEntity> startingWith(String name) {
        return (((root, query, criteriaBuilder) -> {
            return criteriaBuilder.like(root.get("name"), name + "%");
        }));
    }

    public static Specification<StudDetailsEntity> hasEmail(String mail) {
        return (((root, query, criteriaBuilder) -> {
            return criteriaBuilder.equal(root.get("email"), mail);
        }));
    }

    public static Specification<StudDetailsEntity> hasPhone(String number) {
        return (((root, query, criteriaBuilder) -> {
            return criteriaBuilder.equal(root.get("phone"), number);
        }));
    }

    public static Specification<StudDetailsEntity> hasDOB(LocalDate date) {
        return (((root, query, criteriaBuilder) -> {
            return criteriaBuilder.equal(root.get("dateOfBirth"), date);
        }));
    }

    public static Specification<StudDetailsEntity> hasCity(String city) {
        return (((root, query, criteriaBuilder) -> {
            return criteriaBuilder.equal(root.join("studAddressEntity").get("city"), city);
        }));
    }
}
