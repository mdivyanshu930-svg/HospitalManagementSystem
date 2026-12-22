package com.codingbydivyanshu.yt.HospitalManagement.Repository;

import com.codingbydivyanshu.yt.HospitalManagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
    List<Appointment> findByPatient_Id(Long patientId);
}
