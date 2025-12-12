package com.codingshuttle.youtube.hospitalManagement.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileRequestDto {
    private String name;
    private String email;
    private String gender;
    private Integer age;
    private String city;
}
