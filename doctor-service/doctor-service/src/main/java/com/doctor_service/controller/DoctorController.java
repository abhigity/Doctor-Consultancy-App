package com.doctor_service.controller;

import com.doctor_service.dto.SearchResultDto;
import com.doctor_service.entity.Doctor;
import com.doctor_service.entity.DoctorAppointmentSchedule;
import com.doctor_service.entity.TimeSlots;
import com.doctor_service.repository.DoctorRepository;
import com.doctor_service.service.DoctorService;
import com.doctor_service.service.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.print.Doc;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private S3Service s3Service;

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    //http://localhost:8081/api/doctors/create-profile
    @PostMapping("/create-profile")
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        return doctorService.registerDoctorDetails(doctor);
    }

    //http://localhost:8081/api/doctors/searchbyname?name=Dr. Abhijeet Anand
    @GetMapping("/searchbyname")
    public List<Doctor> searchByName(@RequestParam String name){
        return doctorService.searchDoctorByName(name);
    }


    //http://localhost:8081/api/doctors/searchbyid?id=1
    @GetMapping("/getbydoctorid")
    public Doctor getDoctorById(@RequestParam long id){
        return doctorService.searchDoctorById(id);
    }

    //localhost:8081/api/doctors/search?specialization=Dermatology&areaName=Sector 18
    @GetMapping("/search")
    public ResponseEntity<List<SearchResultDto>> searchDoctor(@Param("specialization")String specialization,
                                                              @Param("area")String areaName){

        List<SearchResultDto> searchResultDtos = doctorService.searchBySpecialityAndArea(specialization, areaName);
        return new ResponseEntity<>(searchResultDtos, HttpStatus.OK);
    }


    @PostMapping("/image-upload")
    public ResponseEntity<String> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("doctorId") long doctorId
    ) throws Exception {

        String imageUrl = s3Service.uploadFile(file);

            Doctor doctor = doctorService.searchDoctorById(doctorId);
            doctor.setUrl(imageUrl);
            doctorService.registerDoctorDetails(doctor);
        return ResponseEntity.ok(imageUrl);
    }
}
