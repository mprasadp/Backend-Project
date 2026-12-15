package com.example.demo.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Appointment;
import com.example.demo.Entity.Appointment.AppointmentStatus;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
	List<Appointment> findByPatientId(Long patientId);

    List<Appointment> findByDoctorId(Long doctorId);

    boolean existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusIn(
        Long doctorId,
        LocalDate date,
        LocalTime time,
        Collection<AppointmentStatus> status
    );
}
