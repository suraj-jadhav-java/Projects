package com.suraj.studentmanagementsystem.controller;

import com.suraj.studentmanagementsystem.dto.PageResponse;
import com.suraj.studentmanagementsystem.dto.StudDetailsDto;
import com.suraj.studentmanagementsystem.entity.Gender;
import com.suraj.studentmanagementsystem.service.StudService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = {
        "http://localhost:5173",
        "http://localhost:3000",
        "https://student-management-system-rho-ashen.vercel.app"
    })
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
    public ResponseEntity<StudDetailsDto> sendStudentData(@Valid @RequestBody StudDetailsDto dto) {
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
            @RequestParam(required = false, defaultValue = "0")
            @Min(0) int pageNo,

            @RequestParam(required = false, defaultValue = "5")
            @Min(1) int size,

            @RequestParam(required = false, defaultValue = "name")
            String sortBy,

            @RequestParam(required = false, defaultValue = "asc")
            String direction
    ) {
        return service.getAllStudents(pageNo, size, sortBy, direction);
    }


        
    @GetMapping("/get-matching-gender")
    public PageResponse<StudDetailsDto> getMatchingGender(
            @RequestParam Gender gender,

            @RequestParam(required = false, defaultValue = "0")
            @Min(0) int pageNo,

            @RequestParam(required = false, defaultValue = "5")
            @Min(1) int pageSize,

            @RequestParam(required = false, defaultValue = "name")
            String sortBy,

            @RequestParam(required = false, defaultValue = "asc")
            String direction
    ) {
        return service.getStudentByMatchingGender(
                gender, pageNo, pageSize, sortBy, direction
        );
    }

    @GetMapping("get-age-greater-than/{age}")
    public PageResponse<StudDetailsDto> getAgeGreaterThan(
            @PathVariable @Min(1) @Max(150) int age,
            @RequestParam(required = false, defaultValue = "0") @Min(0) int pageNo,
            @RequestParam(required = false, defaultValue = "5") @Min(1) int pageSize) {
        return service.getStudentByAgeGreaterThan(age, pageNo, pageSize);
    }

    
    @GetMapping("/get-by-name")
    public PageResponse<StudDetailsDto> getStudentByName(
            @RequestParam String name,

            @RequestParam(required = false, defaultValue = "0")
            @Min(0) int pageNo,

            @RequestParam(required = false, defaultValue = "5")
            @Min(1) int pageSize,

            @RequestParam(required = false, defaultValue = "name")
            String sortBy,

            @RequestParam(required = false, defaultValue = "asc")
            String direction
    ) {
        return service.getStudentByName(
                name, pageNo, pageSize, sortBy, direction
        );
    }


    @GetMapping("/get-name-starting-with")
    public PageResponse<StudDetailsDto> getNameStartingWith(
            @RequestParam String name,
            @RequestParam(required = false, defaultValue = "0") @Min(0) int pageNo,
            @RequestParam(required = false, defaultValue = "5") @Min(1) int pageSize) {
        return service.getByNameStartingWith(name, pageNo, pageSize);
    }

    @GetMapping("/get-by-mail")
    public ResponseEntity<StudDetailsDto> getStudentByMail(@RequestParam String mail) {
        return service.getMail(mail);
    }

    @GetMapping("/get-by-phone")
    public ResponseEntity<StudDetailsDto> getStudentByPhone(@RequestParam String phone) {
        return service.getPhone(phone);
    }

    @GetMapping("/get-by-dob")
    public PageResponse<StudDetailsDto> getStudentByDob(
            @RequestParam LocalDate date,
            @RequestParam(required = false, defaultValue = "0") @Min(0) int pageNo,
            @RequestParam(required = false, defaultValue = "5") int pageSize
            ) {
        return service.getStudentByDOB(date, pageNo, pageSize);
    }

    @GetMapping("/get-by-city")
    public PageResponse<StudDetailsDto> getByCity(
            @RequestParam String city,
            @RequestParam(required = false, defaultValue = "0") @Min(0) int pageNo,
            @RequestParam(required = false, defaultValue = "5") @Min(5) int pageSize
            ) {
        return service.getByCity(city, pageNo,pageSize);
    }

    // UPDATE
    @PutMapping("/update-student/{id}")
    public ResponseEntity<StudDetailsDto> updateStudent(
            @PathVariable long id,
            @RequestBody StudDetailsDto dto
    ) {
        StudDetailsDto studDetailsDto = service.updateStudentById(id, dto);
        return ResponseEntity.status(HttpStatus.OK)
                .body(studDetailsDto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
