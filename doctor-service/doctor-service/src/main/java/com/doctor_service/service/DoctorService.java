package com.doctor_service.service;

import com.doctor_service.dto.SearchResultDto;
import com.doctor_service.entity.Doctor;
import com.doctor_service.entity.DoctorAppointmentSchedule;
import com.doctor_service.entity.TimeSlots;
import com.doctor_service.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import com.doctor_service.dto.SearchResultDto;
import software.amazon.awssdk.services.s3.S3Client;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public Doctor registerDoctorDetails(Doctor doctor){
        // IMPORTANT: Maintain bidirectional relationships
        if (doctor.getAppointmentSchedules() != null) {
            for (DoctorAppointmentSchedule schedule : doctor.getAppointmentSchedules()) {
                schedule.setDoctor(doctor);

                if (schedule.getTimeSlots() != null) {
                    for (TimeSlots slot : schedule.getTimeSlots()) {
                        slot.setDoctorAppointmentSchedule(schedule);
                    }
                }
            }
        }
        return doctorRepository.save(doctor);
    }

    public List<Doctor> searchDoctorByName(String name){
        List<Doctor> doctors = doctorRepository.findByName(name);
        return doctors;
    }

    public Doctor searchDoctorById(long id){
        return doctorRepository.findById(id).get();
    }

    public List<SearchResultDto> searchBySpecialityAndArea(String specialization,String areaName){

        List<Doctor> doctors = doctorRepository.findBySpecializationAndArea(specialization, areaName);
        LocalDate today = LocalDate.now();
        List<SearchResultDto> result = new ArrayList<>();

        for(Doctor doctor : doctors ){
            SearchResultDto dto = new SearchResultDto();

            List<LocalDate> validDates = new ArrayList<>();
            List<LocalTime> allTimeSlots = new ArrayList<>();

            List<DoctorAppointmentSchedule> appointmentSchedules = doctor.getAppointmentSchedules();

            for(DoctorAppointmentSchedule schedule : appointmentSchedules){
                LocalTime now = LocalTime.now();
                LocalDate scheduleDate = schedule.getDate();
                List<TimeSlots> timeSlots = schedule.getTimeSlots();

                for(TimeSlots timeSlot : timeSlots){
                    LocalTime slotTime = timeSlot.getTime();

                    if (scheduleDate.isEqual(today)) {
                        if (slotTime.isAfter(now)) {
                            allTimeSlots.add(slotTime);
                        }
                    }
                    // If schedule is in the future → add all times
                    else if (scheduleDate.isAfter(today)) {
                        allTimeSlots.add(slotTime);
                    }
                }

                }
        //✅ Fill doctor info
            dto.setDoctorId(doctor.getId());
            dto.setName(doctor.getName());
            dto.setArea(doctor.getArea().getName());
            dto.setCity(doctor.getCity().getName());
            dto.setQualification(doctor.getQualification());
            dto.setSpecialization(doctor.getSpecialization());
            dto.setDates(validDates);
            dto.setTimeSlots(allTimeSlots);

            result.add(dto);
        }

        return result;
    }

}
