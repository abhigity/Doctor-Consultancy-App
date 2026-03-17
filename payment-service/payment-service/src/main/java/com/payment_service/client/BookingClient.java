package com.payment_service.client;

import com.payment_service.dto.BookingConfirmation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "Booking-service" , url = "localhost:8086/api/booking")
public interface BookingClient {

    @GetMapping("/getbookingbyid")
    public BookingConfirmation bookingById(@RequestParam long bookingId);

    @PutMapping("/update-booking")
    public String updateBookingStatus(@RequestParam long bookingId);

}
