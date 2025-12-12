package com.codingshuttle.youtube.hospitalManagement.service;

import com.codingshuttle.youtube.hospitalManagement.dto.ProfileRequestDto;
import com.codingshuttle.youtube.hospitalManagement.dto.ProfileResponseDto;
import com.codingshuttle.youtube.hospitalManagement.entity.Profile;
import com.codingshuttle.youtube.hospitalManagement.mapper.ProfileMapper;
import com.codingshuttle.youtube.hospitalManagement.repository.ProfileRepository;
import com.codingshuttle.youtube.hospitalManagement.service.ProfileService;
import com.codingshuttle.youtube.hospitalManagement.specification.ProfileSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;

    public ProfileServiceImpl(ProfileRepository profileRepository, ProfileMapper profileMapper) {
        this.profileRepository = profileRepository;
        this.profileMapper = profileMapper;
    }

    @Override
    public ProfileResponseDto addProfile(ProfileRequestDto dto) {
        Profile profile = profileMapper.toEntity(dto);
        return profileMapper.toDto(profileRepository.save(profile));
    }

    @Override
    public ProfileResponseDto updateProfile(Long id, ProfileRequestDto dto) {
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        profileMapper.updateEntityFromDto(dto, profile);
        return profileMapper.toDto(profileRepository.save(profile));
    }

    @Override
    public ProfileResponseDto getProfile(Long id) {
        return profileRepository.findById(id)
                .map(profileMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    @Override
    public List<ProfileResponseDto> searchProfiles(
            String name, String city, String gender, Integer minAge) {

        Specification<Profile> spec = Specification.allOf(
                ProfileSpecification.hasName(name),
                ProfileSpecification.hasCity(city),
                ProfileSpecification.hasGender(gender),
                ProfileSpecification.hasMinAge(minAge)
        );

        return profileRepository.findAll(spec)
                .stream()
                .map(profileMapper::toDto)
                .toList();
    }

}
