package com.suraj.studentmanagementsystem.service;

import com.suraj.studentmanagementsystem.dto.PageResponse;
import com.suraj.studentmanagementsystem.dto.StudDetailsDto;
import com.suraj.studentmanagementsystem.entity.Gender;
import com.suraj.studentmanagementsystem.entity.StudDetailsEntity;
import com.suraj.studentmanagementsystem.exception.InvalidPageException;
import com.suraj.studentmanagementsystem.exception.StudentNotFoundException;
import com.suraj.studentmanagementsystem.mapper.StudentMapper;
import com.suraj.studentmanagementsystem.repository.StudRepository;
import com.suraj.studentmanagementsystem.repository.specifications.StudentSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class StudService {

    private final StudRepository repository;
    private final StudentMapper mapper;

    // Constructor dependency injection
    public StudService(StudRepository repository, StudentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<StudDetailsDto> postAll(List<StudDetailsDto> studDetailsDto) {
        List<StudDetailsEntity> entities = new ArrayList<>();
        for(StudDetailsDto dto : studDetailsDto) {
            entities.add(mapper.toEntity(dto));
        }
        List<StudDetailsEntity> output = repository.saveAll(entities);
        List<StudDetailsDto> list = new ArrayList<>();
        for(StudDetailsEntity entity : output) {
            list.add(mapper.toDto(entity));
        }
        return list;
    }

    // post call
    public StudDetailsDto postStudentData(StudDetailsDto studDetailsDto) {
        StudDetailsEntity entity = mapper.toEntity(studDetailsDto);
        StudDetailsEntity output = repository.save(entity);
        return mapper.toDto(output);
    }

    // get by id
    public StudDetailsDto getById(Long id) {
        StudDetailsEntity entity = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student Not Found with Id: " + id));
        return mapper.toDto(entity);
    }

    // get All Student Details
    
    public PageResponse<StudDetailsDto> getAllStudents(
            int pageNo,
            int size,
            String sortBy,
            String direction
    ) {
        if (!sortBy.equals("name") && !sortBy.equals("age")) {
            throw new IllegalArgumentException(
                    "Invalid sort field. Allowed fields: name, age"
            );
        }

        Sort sort;

        if (direction.equalsIgnoreCase("asc")) {
            sort = Sort.by(sortBy).ascending();
        } else if (direction.equalsIgnoreCase("desc")) {
            sort = Sort.by(sortBy).descending();
        } else {
            throw new IllegalArgumentException(
                    "Invalid sort direction. Use asc or desc"
            );
        }

        Pageable pageable = PageRequest.of(pageNo, size, sort);

        Page<StudDetailsEntity> page = repository.findAll(pageable);

        if (pageNo >= page.getTotalPages() && !page.isEmpty()) {
            throw new InvalidPageException(
                    "Page " + pageNo + " does not exist!"
            );
        }

        Page<StudDetailsDto> detailsDto = page.map(mapper::toDto);

        return new PageResponse<>(detailsDto);
    }


    // get Student with matching gender
    
    public PageResponse<StudDetailsDto> getStudentByMatchingGender(
        Gender gender,
        int pageNo,
        int pageSize,
        String sortBy,
        String direction
    ) {
        if (!sortBy.equals("name") && !sortBy.equals("age")) {
            throw new IllegalArgumentException(
                    "Invalid sort field. Allowed fields: name, age"
            );
        }

        Sort sort;

        if (direction.equalsIgnoreCase("asc")) {
            sort = Sort.by(sortBy).ascending();
        } else if (direction.equalsIgnoreCase("desc")) {
            sort = Sort.by(sortBy).descending();
        } else {
            throw new IllegalArgumentException(
                    "Invalid sort direction. Use asc or desc"
            );
        }

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        Page<StudDetailsEntity> page = repository.findAll(
                StudentSpecifications.hasGender(gender),
                pageable
        );

        if (page.getTotalPages() > 0 && pageNo >= page.getTotalPages()) {
            throw new InvalidPageException(
                    "Page " + pageNo + " does not exist."
            );
        }

        Page<StudDetailsDto> studDetailsDto = page.map(mapper::toDto);

        return new PageResponse<>(studDetailsDto);
    }


    // get age Greater than given value
    public PageResponse<StudDetailsDto> getStudentByAgeGreaterThan(int age, int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize, Sort.by("age").ascending());
        Page<StudDetailsEntity> page = repository.findAll(StudentSpecifications.ageGreaterThanEqualTo(age), pageable);
        if(pageNo >= page.getTotalPages()) throw new InvalidPageException("page " + pageNo + " not Exist!");
        Page<StudDetailsDto> studDetailsDtoPage = page.map(mapper::toDto);
        return new PageResponse<>(studDetailsDtoPage);
    }

    // get Matching Name
    
    public PageResponse<StudDetailsDto> getStudentByName(
            String name,
            int pageNo,
            int pageSize,
            String sortBy,
            String direction
    ) {
        if (!sortBy.equals("name") && !sortBy.equals("age")) {
            throw new IllegalArgumentException(
                    "Invalid sort field. Allowed fields: name, age"
            );
        }

        Sort sort;

        if (direction.equalsIgnoreCase("asc")) {
            sort = Sort.by(sortBy).ascending();
        } else if (direction.equalsIgnoreCase("desc")) {
            sort = Sort.by(sortBy).descending();
        } else {
            throw new IllegalArgumentException(
                    "Invalid sort direction. Use asc or desc"
            );
        }

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        Page<StudDetailsEntity> page =
                repository.findAll(
                        StudentSpecifications.hasName(name),
                        pageable
                );

        if (page.getTotalPages() > 0 && pageNo >= page.getTotalPages()) {
            throw new InvalidPageException(
                    "Page " + pageNo + " does not exist."
            );
        }

        Page<StudDetailsDto> studDetailsDto = page.map(mapper::toDto);

        return new PageResponse<>(studDetailsDto);
    }


    // get Name Starting with
    public PageResponse<StudDetailsDto> getByNameStartingWith(String name, int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<StudDetailsEntity> page = repository.findAll(StudentSpecifications.startingWith(name), pageable);
        if(page.getTotalPages() > 0 && pageNo >= page.getTotalPages()) throw new InvalidPageException("page " + pageNo + " does not exist.");
        Page<StudDetailsDto> studDetailsDtoPage = page.map(mapper::toDto);
        return new PageResponse<>(studDetailsDtoPage);
    }

    // get mail
    public ResponseEntity<StudDetailsDto> getMail(String mail) {
        Optional<StudDetailsEntity> optional = repository.findOne(StudentSpecifications.hasEmail(mail));
        if(optional.isPresent()) {
            StudDetailsDto dto =  mapper.toDto(optional.get());
            return ResponseEntity.status(HttpStatus.OK)
                    .body(dto);
        }
        else throw new StudentNotFoundException("Student Not Found with the Given mail");
    }

    // get phone
    public ResponseEntity<StudDetailsDto> getPhone(String phone) {
        Optional<StudDetailsEntity> optional = repository.findOne(StudentSpecifications.hasPhone(phone));
        if(optional.isPresent()) {
            StudDetailsDto dto =  mapper.toDto(optional.get());
            return ResponseEntity.status(HttpStatus.OK)
                    .body(dto);
        }
        else throw new StudentNotFoundException("Student Not Found with the Given phone");
    }

    // get matching DOB
    public PageResponse<StudDetailsDto> getStudentByDOB(LocalDate date, int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<StudDetailsEntity> page = repository.findAll(StudentSpecifications.hasDOB(date), pageable);
        if(page.getTotalPages() > 0 && pageNo >= page.getTotalPages()) throw new InvalidPageException("page " + pageNo + "page Not exist!");
        Page<StudDetailsDto> studDetailsDtoPage = page.map(mapper::toDto);
        return new PageResponse<>(studDetailsDtoPage);
    }

    // get by city
    public PageResponse<StudDetailsDto> getByCity(String city, int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<StudDetailsEntity> page = repository.findAll(StudentSpecifications.hasCity(city), pageable);
        Page<StudDetailsDto> detailsDto = page.map(entity -> mapper.toDto(entity));
        return new PageResponse<>(detailsDto);
    }

    // update
    public StudDetailsDto updateStudentById(long id, StudDetailsDto dto) {
        StudDetailsEntity entity = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student Not Found!"));

        if(dto.getAge() != null) entity.setAge(dto.getAge());
        if(dto.getStudName() != null) entity.setName(dto.getStudName());
        if(dto.getEmail() != null) entity.setEmail(dto.getEmail());

        if(dto.getGender() != null) entity.setGender(dto.getGender());
        if(dto.getPhoneNo() != null) entity.setPhone(dto.getPhoneNo());
        if(dto.getDateOfBirth() != null) entity.setDateOfBirth(dto.getDateOfBirth());

        if(dto.getStudAddressDto() != null) {
            if(dto.getStudAddressDto().getCity() != null) entity.getStudAddressEntity().setCity(dto.getStudAddressDto().getCity());
            if(dto.getStudAddressDto().getState() != null) entity.getStudAddressEntity().setState(dto.getStudAddressDto().getState());
            if(dto.getStudAddressDto().getCountry() != null) entity.getStudAddressEntity().setCountry(dto.getStudAddressDto().getCountry());

            if(dto.getStudAddressDto().getDistrict() != null) entity.getStudAddressEntity().setDistrict(dto.getStudAddressDto().getDistrict());
            if(dto.getStudAddressDto().getSubDistrict() != null) entity.getStudAddressEntity().setSubDistrict(dto.getStudAddressDto().getSubDistrict());
        }

        StudDetailsEntity studDetailsEntity = repository.save(entity);
        return mapper.toDto(studDetailsEntity);
    }

    // delete
    public void deleteById(long id) {
        StudDetailsEntity entity = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student does not Exist!"));
        repository.delete(entity);
    }
}
