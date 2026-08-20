package com.suraj.studentmanagementsystem.controller;

import com.suraj.studentmanagementsystem.dto.PageResponse;
import com.suraj.studentmanagementsystem.dto.StudDetailsDto;
import com.suraj.studentmanagementsystem.entity.Gender;
import com.suraj.studentmanagementsystem.service.StudService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/student")
@Validated
public class StudController {

    private final StudService service;

    public StudController(StudService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping("/save-all")
    public List<StudDetailsDto> saveAll(@RequestBody List<StudDetailsDto> studDetailsDto) {
        return service.postAll(studDetailsDto);
    }


    @PostMapping("/send-data")
    public ResponseEntity<StudDetailsDto> sendStudentData(@RequestBody StudDetailsDto dto) {
        StudDetailsDto output = service.postStudentData(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(output);
    }

    // READ
    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<StudDetailsDto> getStudentDetailsById(@PathVariable Long id) {
        StudDetailsDto dto = service.getById(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(dto);
    }

    @GetMapping("/get-all")
    public PageResponse<StudDetailsDto> getAll(
                    @RequestParam(required = false, defaultValue = "0") @Min(0) int pageNo,
                    @RequestParam(required = false, defaultValue = "5") @Min(1) int size)
    {
        return service.getAllStudents(pageNo, size);
    }

    @GetMapping("/get-matching-gender")
    public PageResponse<StudDetailsDto> getMatchingGender(
            @RequestParam Gender gender,
            @RequestParam(required = false, defaultValue = "0") @Min(0) int pageNo,
            @RequestParam(required = false, defaultValue = "3") @Min(1) int pageSize
    ) {
        return service.getStudentByMatchingGender(gender, pageNo, pageSize);
    }

    @GetMapping("get-age-greater-than/{age}")
    public PageResponse<StudDetailsDto> getAgeGreaterThan(@PathVariable @Min(1) @Max(150) int age,
                                                          @RequestParam(required = false, defaultValue = "0") @Min(0) int pageNo,
                                                          @RequestParam(required = false, defaultValue = "5") @Min(1) int pageSize) {
        return service.getStudentByAgeGreaterThan(age, pageNo, pageSize);
    }
}
