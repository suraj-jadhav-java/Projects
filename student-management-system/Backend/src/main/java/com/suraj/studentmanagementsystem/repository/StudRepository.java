package com.suraj.studentmanagementsystem.repository;

import com.suraj.studentmanagementsystem.entity.StudDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface StudRepository extends JpaRepository<StudDetailsEntity, Long>, JpaSpecificationExecutor<StudDetailsEntity> {


}
