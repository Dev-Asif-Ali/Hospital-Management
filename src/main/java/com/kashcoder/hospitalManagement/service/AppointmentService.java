package com.kashcoder.hospitalManagement.service;


import com.kashcoder.hospitalManagement.entities.Appointment;
import com.kashcoder.hospitalManagement.entities.Doctor;
import com.kashcoder.hospitalManagement.entities.Patient;
import com.kashcoder.hospitalManagement.repository.AppointmentRepository;
import com.kashcoder.hospitalManagement.repository.DoctorRepository;
import com.kashcoder.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createAppointment(Appointment appointment, Long patientId, Long doctorId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()-> new EntityNotFoundException("Patient Not Found"));

        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(()-> new EntityNotFoundException("Doctor Not Found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        patient.getAppointments().add(appointment);// maintain bidirectional consistency
        appointmentRepository.save(appointment);
        return appointment;
    }

    @Transactional
    public Appointment reasignAppointment(Long appointmentId, Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow(()-> new EntityNotFoundException("Appointment Not Found"));
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(()-> new EntityNotFoundException("Doctor Not Found"));
        appointment.setDoctor(doctor);
        return appointment;
    }
}
