package com.example.demo.Controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Appointment;
import com.example.demo.Entity.Appointment.AppointmentStatus;
import com.example.demo.Service.AppointmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AppointmentController {
	
	private final AppointmentService appointmentService;
	
	public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }
	
	// 1. Book Appointment
	@PostMapping("/book")
	public Appointment bookAppointment(@RequestParam("patientId") Long patientId,@RequestParam("doctorId") Long doctorId,
	        @RequestParam("date") LocalDate date,@RequestParam("time") LocalTime time,@RequestParam("reason") String reason) {
	    return appointmentService.bookAppointment(patientId, doctorId, date, time, reason);
	}
	
	// 2. Cancel Appointment
	@PutMapping("/{id}/cancel")
	public Appointment cancelAppointment(@PathVariable("id") Long Id) {
		return appointmentService.cancelAppointment(Id);
	}
	
	 // 3. Get Appointment By ID
	@GetMapping("/by-id/{id}")
	public Appointment getAppointmentById(@PathVariable("id") Long id) {
		return appointmentService.getAppointmentById(id);
	}
	
	// 4. Get All Appointments
	@GetMapping("/all")
	public List<Appointment> getAllAppointments(){
		return appointmentService.getAllAppointments();
	}
	
    // 5. Get Patient Appointments
    @GetMapping("/patient/{patientId}")
	public List<Appointment> getPatientAppointments(@PathVariable("patientId") Long patientId){
		return appointmentService.getPatientAppointments(patientId);
	}
    
    @GetMapping("/doctor/{doctorId}")
    public List<Appointment> getDoctorAppointments(@PathVariable("doctorId") Long doctorId) {
        return appointmentService.getDoctorAppointments(doctorId);
    }

    // 7. Update Appointment Status
    @PutMapping("/{id}/status")
    public Appointment updateAppointmentStatus(@PathVariable("id") Long id,@RequestParam("status") AppointmentStatus status) {
        return appointmentService.updateAppointmentStatus(id, status);
    }

}
