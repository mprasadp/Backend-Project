package com.example.demo.Service;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;


import org.springframework.stereotype.Service;

import com.example.demo.Entity.Appointment;
import com.example.demo.Entity.Appointment.AppointmentStatus;
import com.example.demo.Entity.Doctor;
import com.example.demo.Entity.Patient;
import com.example.demo.Repository.AppointmentRepository;
import com.example.demo.Repository.DoctorRepository;
import com.example.demo.Repository.PatientRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {
	
	private final AppointmentRepository appointmentRepository;
	private final PatientRepository patientRepository;
	private final DoctorRepository doctorRepository;
	
	public AppointmentService(
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository,
            DoctorRepository doctorRepository) {

        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }
	
	@Transactional
	public Appointment bookAppointment(Long patientId, Long doctorId,LocalDate date,LocalTime time,String reason) {
		Patient patient = patientRepository.findById(patientId)
				.orElseThrow(()-> 
				new RuntimeException("Patient not found"));
		
		Doctor doctor = doctorRepository.findById(doctorId)
				.orElseThrow(()-> 
				new RuntimeException("Doctor not found"));
		
		if(!doctor.isAvailable()) {
			throw new RuntimeException("Doctor is unavailable");
		}
		
		if (date.isBefore(LocalDate.now()) && date.equals(LocalDate.now())) {
            throw new RuntimeException("Cannot book past appointments");
        }
		
		boolean booked = appointmentRepository
				.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusIn(doctorId, date, time, 
					List.of(
							AppointmentStatus.PENDING,
							AppointmentStatus.CONFIRMED
					)
				);
		
		if (booked) {
            throw new RuntimeException("Appointment slot already booked");
        }
		
		Appointment appointment = new Appointment();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(date);
        appointment.setAppointmentTime(time);
        appointment.setReason(reason);
        appointment.setStatus(AppointmentStatus.PENDING);

        return appointmentRepository.save(appointment);
	}
	
	public Appointment cancelAppointment(Long appointmentId) {
		
		// 1. Find Appointment
		Appointment appointment = appointmentRepository.findById(appointmentId)
	            					.orElseThrow(() ->new RuntimeException("Appointment not found"));
		
		// 2. Check Existing Status
		if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
	        throw new RuntimeException("Appointment already cancelled");
	    }

	    // 3. Update Status
	    appointment.setStatus(AppointmentStatus.CANCELLED);

	    // 4. Save Updated Appointment
	    return appointmentRepository.save(appointment);
	}
	
	public Appointment getAppointmentById(Long appointmentId) {

		Appointment appointment = appointmentRepository.findById(appointmentId)
            					.orElseThrow(() ->new RuntimeException("Appointment not found"));
		return appointment;
	}
	
	public List<Appointment> getAllAppointments(){
		return appointmentRepository.findAll();
	}
	
	public List<Appointment> getPatientAppointments(Long patientId) {
		return appointmentRepository.findByPatientId(patientId);
	}
	
	
	public List<Appointment> getDoctorAppointments(Long doctorId) {

		// Check whether doctor exists
		doctorRepository.findById(doctorId).orElseThrow(() ->new RuntimeException("Doctor not found"));

		// Fetch doctor appointments
		return appointmentRepository.findByDoctorId(doctorId);
	}
	
	public Appointment updateAppointmentStatus(Long appointmentId,AppointmentStatus newStatus) {

		// 1. Find Appointment
		Appointment appointment = appointmentRepository.findById(appointmentId)
									.orElseThrow(() ->new RuntimeException("Appointment not found"));

		// 2. Check Current Status
		AppointmentStatus currentStatus = appointment.getStatus();

		// 3. Validate Status Transition
		if (currentStatus == AppointmentStatus.CANCELLED || currentStatus == AppointmentStatus.REJECTED) {
			throw new RuntimeException("Cannot update a cancelled or rejected appointment");
		}

		// 4. Update Status
		appointment.setStatus(newStatus);

		// 5. Save Updated Appointment
		return appointmentRepository.save(appointment);
	}

}
