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
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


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
    public PageResponse<StudDetailsDto> getAllStudents(int pageNo, int size) {
        /*
        // method 1
        // map using a loop.
//        for(StudDetailsEntity entity : page) {
//            studDetailsDto.add(mapper.toDto(entity));
//        }
        // method 2
        // instead of loop use map() method provided by Page class;
        //page.map(entity -> mapper.toDto(entity));
        // method 3 more modern technique.
        // instead of lambda function use method reference
        // all the above three methods are doing the same thing and are valid.
        // page.map(mapper::toDto);
*/

        // Note that when you provide Sort now when you will get result it will first sort
        // the whole result then apply the pagination.
        // so first sort all result then pagination is applied.
        Pageable pageable = PageRequest.of(pageNo, size, Sort.by("name").ascending());

        Page<StudDetailsEntity> page = repository.findAll(pageable);

        if(pageNo >= page.getTotalPages()) {
            throw new InvalidPageException("Page " + pageNo + " dose Not Exist!");
        }
        Page<StudDetailsDto> detailsDto = page.map(mapper::toDto);

        PageResponse<StudDetailsDto> pageResponse = new PageResponse<>(detailsDto);

        return pageResponse;
    }

    // get Student with matching gender
    public PageResponse<StudDetailsDto> getStudentByMatchingGender(Gender gender, int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<StudDetailsEntity> page = repository.findAll(StudentSpecifications.hasGender(gender), pageable);
        if(pageNo >= page.getTotalPages()) throw new InvalidPageException("page Number " + pageNo + " does Not Exist.!");
        Page<StudDetailsDto> studDetailsDto = page.map(entity -> mapper.toDto(entity));
        PageResponse<StudDetailsDto> pageResponse = new PageResponse<>(studDetailsDto);
        return pageResponse;
    }

    // get age Greater than given value
    public PageResponse<StudDetailsDto> getStudentByAgeGreaterThan(int age, int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize, Sort.by("age").ascending());
        Page<StudDetailsEntity> page = repository.findAll(StudentSpecifications.ageGreaterThanEqualTo(age), pageable);
        if(pageNo >= page.getTotalPages()) throw new InvalidPageException("page " + pageNo + " not Exist!");
        Page<StudDetailsDto> studDetailsDtoPage = page.map(mapper::toDto);
        return new PageResponse<>(studDetailsDtoPage);
    }
}
