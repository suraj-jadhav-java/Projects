package com.suraj.studentmanagementsystem.mapper;

import com.suraj.studentmanagementsystem.dto.StudDetailsDto;
import com.suraj.studentmanagementsystem.entity.StudDetailsEntity;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    private final StudAddressMapper addressMapper;

    public StudentMapper(StudAddressMapper mapper) {
        this.addressMapper = mapper;
    }

    public StudDetailsEntity toEntity(StudDetailsDto dto) {
        StudDetailsEntity entity = new StudDetailsEntity();
        entity.setAge(dto.getAge());
        entity.setEmail(dto.getEmail());
        entity.setName(dto.getStudName());
        entity.setGender(dto.getGender());
        entity.setPhone(dto.getPhoneNo());
        entity.setDateOfBirth(dto.getDateOfBirth());
        entity.setStudAddressEntity(addressMapper.toEntity(dto.getStudAddressDto()));
        return entity;
    }

    public StudDetailsDto toDto(StudDetailsEntity entity) {
        StudDetailsDto dto = new StudDetailsDto();
        dto.setAge(entity.getAge());
        dto.setEmail(entity.getEmail());
        dto.setGender(entity.getGender());
        dto.setPhoneNo(entity.getPhone());
        dto.setDateOfBirth(entity.getDateOfBirth());
        dto.setStudName(entity.getName());
        dto.setId(entity.getId());
        dto.setStudAddressDto(addressMapper.toDto(entity.getStudAddressEntity()));
        return dto;
    }
}
