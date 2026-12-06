package com.suraj.studentmanagementsystem.mapper;

import com.suraj.studentmanagementsystem.dto.StudAddressDto;
import com.suraj.studentmanagementsystem.entity.StudAddressEntity;
import org.springframework.stereotype.Component;

@Component
public class StudAddressMapper {

    public StudAddressEntity toEntity(StudAddressDto dto) {
        StudAddressEntity entity = new StudAddressEntity();
        entity.setCity(dto.getCity());
        entity.setState(dto.getState());
        entity.setDistrict(dto.getDistrict());
        entity.setCountry(dto.getCountry());
        entity.setSubDistrict(dto.getSubDistrict());
        return entity;
    }

    public StudAddressDto toDto(StudAddressEntity entity) {
        StudAddressDto dto = new StudAddressDto();
        dto.setCity(entity.getCity());
        dto.setCountry(entity.getCountry());
        dto.setState(entity.getState());
        dto.setDistrict(entity.getDistrict());
        dto.setSubDistrict(entity.getSubDistrict());
        return dto;
    }
}
