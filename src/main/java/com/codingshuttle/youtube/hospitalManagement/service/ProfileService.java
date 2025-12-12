package com.codingshuttle.youtube.hospitalManagement.service;

import com.codingshuttle.youtube.hospitalManagement.dto.ProfileRequestDto;
import com.codingshuttle.youtube.hospitalManagement.dto.ProfileResponseDto;

import java.util.List;

public interface ProfileService {

    ProfileResponseDto addProfile(ProfileRequestDto dto);

    ProfileResponseDto updateProfile(Long id, ProfileRequestDto dto);

    ProfileResponseDto getProfile(Long id);

    List<ProfileResponseDto> searchProfiles(
            String name,
            String city,
            String gender,
            Integer minAge
    );
}
