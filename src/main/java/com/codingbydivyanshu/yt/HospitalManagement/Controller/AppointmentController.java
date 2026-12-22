package com.codingbydivyanshu.yt.HospitalManagement.Controller;

import com.codingbydivyanshu.yt.HospitalManagement.Dto.AppointmentRequestDto;
import com.codingbydivyanshu.yt.HospitalManagement.Dto.AppointmentResponseDto;
import com.codingbydivyanshu.yt.HospitalManagement.Dto.Patientdto;
import com.codingbydivyanshu.yt.HospitalManagement.Dto.addPatientdto;
import com.codingbydivyanshu.yt.HospitalManagement.entity.Appointment;
import com.codingbydivyanshu.yt.HospitalManagement.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;
    @PreAuthorize("hasAnyRole('PATIENT', 'ADMIN')")
    @PostMapping("/appointments")
    public ResponseEntity<AppointmentResponseDto> addappointment(
            @RequestBody AppointmentRequestDto appointment) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(appointmentService.createNewAppointment(appointment));
    }
    @PreAuthorize("hasRole('PATIENT')")
    @GetMapping("/appointments/my")
    public ResponseEntity<List<AppointmentResponseDto>> getMyAppointments() {
        return ResponseEntity.ok(appointmentService.getMyAppointments());
    }
}
