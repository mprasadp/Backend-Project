package com.example.demo.DTO;

import com.example.demo.Entity.Appointment.AppointmentStatus;

import lombok.Data;

@Data
public class UpdateAppointmentStatusRequest {

    private AppointmentStatus status;
}
