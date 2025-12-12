package com.codingshuttle.youtube.hospitalManagement.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileResponseDto {
    private Long id;
    private String name;
    private String email;
    private String gender;
    private Integer age;
    private String city;
}
