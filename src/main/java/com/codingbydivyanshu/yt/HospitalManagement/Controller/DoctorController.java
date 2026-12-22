package com.codingbydivyanshu.yt.HospitalManagement.Controller;

import com.codingbydivyanshu.yt.HospitalManagement.Dto.*;
import com.codingbydivyanshu.yt.HospitalManagement.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;
    @GetMapping("/doctors")
    public ResponseEntity<List<Doctordto>> getdoctor(){
        return ResponseEntity.status(HttpStatus.OK).body(doctorService.getalldoctor());
    }
    @PostMapping("/postdoctors")
    public ResponseEntity<Doctordto>onboard(@RequestBody OnboardDoctorRequestDto onboardDoctorRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.addonboarddoctor(onboardDoctorRequestDto));
    }



}
