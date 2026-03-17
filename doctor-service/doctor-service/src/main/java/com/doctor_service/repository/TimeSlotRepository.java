package com.doctor_service.repository;

import com.doctor_service.entity.TimeSlots;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TimeSlotRepository extends JpaRepository<TimeSlots, Integer> {
}