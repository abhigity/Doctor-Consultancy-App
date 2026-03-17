package com.booking_service.controller;

import com.booking_service.entity.BookingConfirmation;
import com.booking_service.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;

@RestController
@RequestMapping("/api/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Example: http://localhost:8086/api/booking/book?doctorId=1&patientId=1&date=2026-02-18&time=10:30&amount=2000.0&clinicName=abc
    @GetMapping("/book")
    public long bookingAppointment(
            @RequestParam Long doctorId,
            @RequestParam Long patientId,
            @RequestParam LocalDate date,
            @RequestParam LocalTime time,
            @RequestParam float amount,
            @RequestParam String clinicName

    ) {
        return bookingService.bookingDoctorAppointment(doctorId, patientId, date, time , amount , clinicName);
    }

    @GetMapping("/getbookingbyid")
    public BookingConfirmation bookingById(@RequestParam long bookingId){
        BookingConfirmation bookingById = bookingService.getBookingById(bookingId);
        return bookingById;
    }

    //ResponseEntity<String>
    @PutMapping("/update-booking")
    public String updateBookingStatus(@RequestParam long bookingId){
        String msg = bookingService.updateBookingById(bookingId);
        return msg;
    }

}