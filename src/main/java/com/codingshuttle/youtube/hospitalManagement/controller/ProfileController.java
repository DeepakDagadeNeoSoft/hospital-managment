package com.codingshuttle.youtube.hospitalManagement.controller;

import com.codingshuttle.youtube.hospitalManagement.dto.ProfileRequestDto;
import com.codingshuttle.youtube.hospitalManagement.dto.ProfileResponseDto;
import com.codingshuttle.youtube.hospitalManagement.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @PostMapping("create")
    public ProfileResponseDto addProfile(@RequestBody ProfileRequestDto dto) {
        return profileService.addProfile(dto);
    }

    @PutMapping("update/{id}")
    public ProfileResponseDto updateProfile(
            @PathVariable Long id,
            @RequestBody ProfileRequestDto dto) {
        return profileService.updateProfile(id, dto);
    }

    @GetMapping("/{id}")
    public ProfileResponseDto getProfile(@PathVariable Long id) {
        return profileService.getProfile(id);
    }

    @GetMapping("/search")
    public List<ProfileResponseDto> searchProfiles(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) Integer minAge
    ) {
        return profileService.searchProfiles(name, city, gender, minAge);
    }
}
