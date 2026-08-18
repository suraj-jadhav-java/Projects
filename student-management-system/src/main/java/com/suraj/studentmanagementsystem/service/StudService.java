package com.suraj.studentmanagementsystem.service;

import com.suraj.studentmanagementsystem.dto.PageResponse;
import com.suraj.studentmanagementsystem.dto.StudDetailsDto;
import com.suraj.studentmanagementsystem.entity.StudDetailsEntity;
import com.suraj.studentmanagementsystem.exception.InvalidPageException;
import com.suraj.studentmanagementsystem.exception.StudentNotFoundException;
import com.suraj.studentmanagementsystem.mapper.StudentMapper;
import com.suraj.studentmanagementsystem.repository.StudRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class StudService {

    private final StudRepository repository;
    private final StudentMapper mapper;

    // Constructor dependency injection
    public StudService(StudRepository repository, StudentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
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
        if(pageNo > page.getTotalPages()) {
            throw new InvalidPageException("Page " + pageNo + " dose Not Exist!");
        }
        Page<StudDetailsDto> detailsDto = page.map(mapper::toDto);

        PageResponse<StudDetailsDto> pageResponse = new PageResponse<>();

        pageResponse.setPageNo(page.getNumber());
        pageResponse.setPageSize(page.getSize());
        pageResponse.setTotalPages(page.getTotalPages());
        pageResponse.setTotalElements(page.getTotalElements());
        pageResponse.setLast(page.isLast());
        pageResponse.setContent(detailsDto.getContent());

        return pageResponse;
    }
}
