package com.codingshuttle.youtube.hospitalManagement.mapper;

import com.codingshuttle.youtube.hospitalManagement.dto.AppointmentResponseDto;
import com.codingshuttle.youtube.hospitalManagement.entity.Appointment;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {
                DoctorMapper.class,
                PatientMapper.class
        }
)
public interface AppointmentMapper {

    AppointmentResponseDto toDto(Appointment appointment);

    List<AppointmentResponseDto> toDtoList(List<Appointment> appointments);
}
