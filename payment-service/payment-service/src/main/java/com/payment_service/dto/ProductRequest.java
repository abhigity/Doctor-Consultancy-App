package com.payment_service.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequest {
    private float amount;
    private Long quantity;
    private String name;
    private String currency;

    private long bookingId;

}

/*
* {
  "doctorId": 101,
  "patientName": "Rahul Sharma",
  "patientContact": "9876543210",
  "appointmentDate": "2026-02-20",
  "timeSlotId": 12,
  "symptoms": "Fever and sore throat",
  "payment": {
    "amount": 500,
    "currency": "INR"
  }
}
*/