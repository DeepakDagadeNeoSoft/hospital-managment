package com.codingshuttle.youtube.hospitalManagement.mapper;

import com.codingshuttle.youtube.hospitalManagement.dto.PatientResponseDto;
import com.codingshuttle.youtube.hospitalManagement.entity.Patient;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    PatientResponseDto toDto(Patient patient);

    List<PatientResponseDto> toDtoList(List<Patient> patients);
}
