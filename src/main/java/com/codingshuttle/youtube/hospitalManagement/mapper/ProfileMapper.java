package com.codingshuttle.youtube.hospitalManagement.mapper;

import com.codingshuttle.youtube.hospitalManagement.dto.ProfileRequestDto;
import com.codingshuttle.youtube.hospitalManagement.dto.ProfileResponseDto;
import com.codingshuttle.youtube.hospitalManagement.entity.Profile;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

    Profile toEntity(ProfileRequestDto dto);

    ProfileResponseDto toDto(Profile profile);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(ProfileRequestDto dto, @MappingTarget Profile entity);
}
