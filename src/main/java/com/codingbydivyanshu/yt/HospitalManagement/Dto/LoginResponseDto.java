package com.codingbydivyanshu.yt.HospitalManagement.Dto;

import com.codingbydivyanshu.yt.HospitalManagement.type.RoleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDto {
    private String jwt;
    private Long userid;
    private Set<RoleType> roles;
}