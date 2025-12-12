package com.codingshuttle.youtube.hospitalManagement.mapper;

import com.codingshuttle.youtube.hospitalManagement.dto.DoctorResponseDto;
import com.codingshuttle.youtube.hospitalManagement.entity.Doctor;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DoctorMapper {

    DoctorResponseDto toDto(Doctor doctor);

    List<DoctorResponseDto> toDtoList(List<Doctor> doctors);
}
