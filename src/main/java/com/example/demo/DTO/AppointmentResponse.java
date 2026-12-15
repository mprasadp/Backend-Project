package com.example.demo.DTO;

import java.time.LocalDate;
import java.time.LocalTime;

import com.example.demo.Entity.Appointment.AppointmentStatus;

import lombok.Data;

@Data
public class AppointmentResponse {
	private Long appointmentId;

    private Long patientId;

    private Long doctorId;

    private LocalDate appointmentDate;

    private LocalTime appointmentTime;

    private String reason;

    private AppointmentStatus status;
}
