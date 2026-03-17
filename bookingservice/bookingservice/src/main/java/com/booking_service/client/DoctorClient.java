package com.booking_service.client;

import com.booking_service.dto.Doctor;
import com.booking_service.dto.Patient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "doctor-service", url = "http://localhost:8081/api/doctors")
public interface DoctorClient {

    @GetMapping("/getbydoctorid")
    public Doctor getDoctorById(@RequestParam long id);

}