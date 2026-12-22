package com.codingbydivyanshu.yt.HospitalManagement.service;

import com.codingbydivyanshu.yt.HospitalManagement.Dto.AppointmentRequestDto;
import com.codingbydivyanshu.yt.HospitalManagement.Dto.AppointmentResponseDto;
import com.codingbydivyanshu.yt.HospitalManagement.Repository.AppointmentRepository;
import com.codingbydivyanshu.yt.HospitalManagement.Repository.DoctorRepository;
import com.codingbydivyanshu.yt.HospitalManagement.Repository.PatientRepository;
import com.codingbydivyanshu.yt.HospitalManagement.entity.Appointment;
import com.codingbydivyanshu.yt.HospitalManagement.entity.Doctor;
import com.codingbydivyanshu.yt.HospitalManagement.entity.User;
import com.codingbydivyanshu.yt.HospitalManagement.entity.patient;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor


public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

        @Transactional
        public AppointmentResponseDto createNewAppointment(
                AppointmentRequestDto dto) {

            // 1. Patient ko database se fetch karo
            // Logged-in user ko nikalo
            User loggedInUser = (User) SecurityContextHolder
                    .getContext()
                    .getAuthentication()
                    .getPrincipal();

// Us user ka patient record nikalo
            patient patient = patientRepository.findById(loggedInUser.getId())
                    .orElseThrow(() ->
                            new EntityNotFoundException("Patient not found"));

            // 2. Doctor ko database se fetch karo
            Doctor doctor = doctorRepository.findById(dto.getDoctorid())
                    .orElseThrow(() ->
                            new EntityNotFoundException("Doctor not found"));

            // 3. Naya Appointment object banao
            Appointment appointment = new Appointment();

            // 4. DTO se normal fields set karo
            appointment.setAppointmentTime(dto.getAppointmentTime());
            appointment.setReason(dto.getReason());

            // 5. Actual Patient aur Doctor objects set karo
            appointment.setPatient(patient);
            appointment.setDoctor(doctor);

            // 6. Appointment ko MySQL mein save karo
            Appointment saved =
                    appointmentRepository.save(appointment);
            System.out.println("Appointment saved: " + saved.getId());

            // 7. Saved entity ko response DTO mein convert karo
            AppointmentResponseDto response =
                    new AppointmentResponseDto();

            response.setId(saved.getId());
            response.setAppointmentTime(saved.getAppointmentTime());
            response.setReason(saved.getReason());
            response.setPatientId(saved.getPatient().getId());
            response.setDoctorId(saved.getDoctor().getId());

            return response;
        }

    public long getTotalAppointments() {
        return appointmentRepository.count();
    }
    public List<AppointmentResponseDto> getMyAppointments() {
        User loggedInUser = (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        List<Appointment> appointments =
                appointmentRepository.findByPatient_Id(loggedInUser.getId());

        return appointments.stream().map(appointment -> {
            AppointmentResponseDto response = new AppointmentResponseDto();
            response.setId(appointment.getId());
            response.setAppointmentTime(appointment.getAppointmentTime());
            response.setReason(appointment.getReason());
            response.setPatientId(appointment.getPatient().getId());
            response.setDoctorId(appointment.getDoctor().getId());
            return response;
        }).toList();
    }

//    @Transactional
//    public Appointment appointment(AppointmentRequestDto appointmentRequestDto){
//        Doctor doctor=doctorRepository.findById(appointmentRequestDto.getDoctorid()).orElseThrow();
//        patient Patient=patientRepository.findById(appointmentRequestDto.getPatientid()).orElseThrow();
//        if(appointmentRequestDto.getId()!=null) throw new IllegalArgumentException("Appointmemt cannot be created");
//        appointment.setPatient( Patient);
//        appointment.setDoctor(doctor);
//
//        Patient.getAppointments().add(appointment);
//        return  appointmentRepository.save(appointment);
//
//
//
//
//
//
//    }
    @Transactional
    public Appointment assingingnewDoctor(Long appointmentId,Long doctorId){
        Appointment appointment=appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();
        appointment.setDoctor(doctor);
        doctor.getAppointments().add(appointment);
        return appointment;



    }
    @Transactional
    public Appointment creatingthreeAppointment(Appointment appointment,Long patientId,Long doctorId){
        patient Patient=patientRepository.findById(patientId).orElseThrow();
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();
        appointment.setPatient(Patient);
        appointment.setDoctor(doctor);
        Patient.getAppointments().add(appointment);
        doctor.getAppointments().add(appointment);
        return appointmentRepository.save(appointment);

    }
}
