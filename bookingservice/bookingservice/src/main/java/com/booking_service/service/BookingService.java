package com.booking_service.service;

import com.booking_service.client.DoctorClient;
import com.booking_service.client.PatientClient;
import com.booking_service.dto.Doctor;
import com.booking_service.dto.DoctorAppointmentSchedule;
import com.booking_service.dto.Patient;
import com.booking_service.dto.TimeSlots;
import com.booking_service.entity.BookingConfirmation;
import com.booking_service.repository.BookingConfirmationRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    private DoctorClient doctorClient;
    private PatientClient patientClient;
    private BookingConfirmationRepository bookingConfirmationRepository;


    public BookingService(DoctorClient doctorClient, PatientClient patientClient, BookingConfirmationRepository bookingConfirmationRepository) {
        this.doctorClient = doctorClient;
        this.patientClient = patientClient;
        this.bookingConfirmationRepository = bookingConfirmationRepository;
    }


    //BookingConfirmation
    public long bookingDoctorAppointment(Long doctorId, Long patientId, LocalDate date, LocalTime time ,float amount ,String clinicName) {

        Patient p = patientClient.getPatientById(patientId);
        Doctor d = doctorClient.getDoctorById(doctorId);

        BookingConfirmation bookingConfirmation = new BookingConfirmation();
        bookingConfirmation.setDoctorName(d.getName());
        bookingConfirmation.setPatientName(p.getName());
        bookingConfirmation.setAddress(d.getAddress());
        bookingConfirmation.setDate(date);
        bookingConfirmation.setTime(time);
        //bookingConfirmation.setStatus(true);
        bookingConfirmation.setAmount(amount);
        bookingConfirmation.setClinicName(clinicName);


        List<DoctorAppointmentSchedule> appointmentSchedules = d.getAppointmentSchedules();
        for(DoctorAppointmentSchedule app:appointmentSchedules){
            LocalDate localDate = app.getDate();
            if(localDate.isEqual(date)) {
                List<TimeSlots> timeSlots = app.getTimeSlots();
                for (TimeSlots t : timeSlots) {
                    if(t.getTime().equals(time)){
                        bookingConfirmation.setDate(date);
                        bookingConfirmation.setTime(time);
                        System.out.println("Booking Completed");
//                        return bookingConfirmationRepository.save(bookingConfirmation).getId();
                        //return bookingConfirmationRepository.save(bookingConfirmation);
                    }
                }
            }
        }

        BookingConfirmation savedBookingConfirmation = bookingConfirmationRepository.save(bookingConfirmation);
        return savedBookingConfirmation.getId();
        //return 0;
    }


    public BookingConfirmation getBookingById(long bookingId){
        return bookingConfirmationRepository.findById(bookingId).get();
    }


    public String updateBookingById(long bookingId){
        BookingConfirmation bookingDetails = bookingConfirmationRepository.findById(bookingId).get();
        bookingDetails.setStatus(true);
        bookingConfirmationRepository.save(bookingDetails);
        return "Booking is Active";
    }


}
