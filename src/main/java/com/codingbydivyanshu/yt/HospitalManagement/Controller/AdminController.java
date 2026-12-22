package com.codingbydivyanshu.yt.HospitalManagement.Controller;

import com.codingbydivyanshu.yt.HospitalManagement.Dto.Doctordto;
import com.codingbydivyanshu.yt.HospitalManagement.Dto.OnboardDoctorRequestDto;
import com.codingbydivyanshu.yt.HospitalManagement.Dto.Patientdto;
import com.codingbydivyanshu.yt.HospitalManagement.service.AppointmentService;
import com.codingbydivyanshu.yt.HospitalManagement.service.DoctorService;
import com.codingbydivyanshu.yt.HospitalManagement.service.Patientservice;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor


public class AdminController {
    private final Patientservice patientservice;
    private final DoctorService doctorService;
    private final AppointmentService appointmentService;
    @GetMapping("/patients")
    public ResponseEntity<List<Patientdto>>get(
            @RequestParam (value = "page",defaultValue = "0")Integer pagenumber,
            @RequestParam(value = "size",defaultValue = "10")Integer pagesize){
        return ResponseEntity.ok(patientservice.getallPatient(pagenumber,pagesize));

    }
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Long>> getDashboard() {
        Map<String, Long> dashboard = new HashMap<>();

        dashboard.put("totalPatients", patientservice.getTotalPatients());
        dashboard.put("totalDoctors", doctorService.getTotalDoctors());
        dashboard.put("totalAppointments", appointmentService.getTotalAppointments());

        return ResponseEntity.ok(dashboard);
    }
//    @PostMapping("/doctors")
//    public ResponseEntity<Doctordto>onboard(@RequestBody OnboardDoctorRequestDto onboardDoctorRequestDto){
//        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.addonboarddoctor(onboardDoctorRequestDto));
//    }

}
