package com.doctor_service.repository;

import com.doctor_service.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;

import java.util.List;

@EnableJpaRepositories
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    public List<Doctor> findByName(String name);

    @Query("select d from Doctor d where LOWER(d.specialization)=LOWER(:specialization) and LOWER(d.area.name)=LOWER(:areaName)")
    public List<Doctor> findBySpecializationAndArea(@Param("specialization") String specialization, @Param("areaName") String areaName);


}