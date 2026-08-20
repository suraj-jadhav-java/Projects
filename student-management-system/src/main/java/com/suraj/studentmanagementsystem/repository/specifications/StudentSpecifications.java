package com.suraj.studentmanagementsystem.repository.specifications;

import com.suraj.studentmanagementsystem.entity.Gender;
import com.suraj.studentmanagementsystem.entity.StudDetailsEntity;
import org.springframework.data.jpa.domain.Specification;

public class StudentSpecifications {

    public static Specification<StudDetailsEntity> hasGender(Gender gender) {
        return ((root, query, criteriaBuilder) -> {
            return criteriaBuilder.equal(root.get("gender"), gender);
        });
    }
}
