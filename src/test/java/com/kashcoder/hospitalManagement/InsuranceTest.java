package com.kashcoder.hospitalManagement;


import com.kashcoder.hospitalManagement.entities.Appointment;
import com.kashcoder.hospitalManagement.entities.Insurance;
import com.kashcoder.hospitalManagement.entities.Patient;
import com.kashcoder.hospitalManagement.repository.InsuranceRepository;
import com.kashcoder.hospitalManagement.service.AppointmentService;
import com.kashcoder.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;
    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void insuranceTest() {
        Insurance insurance = Insurance.builder()
                .insuranceNumber("HDFC_123")
                .insuranceProvider("On_Surity")
                .validUntil(LocalDate.of(2030, 12, 3))
                .build();
        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println("Insurance Assigned to Patient "+patient);
        var newPatient  = insuranceService.dissocateInsuranceToPatient(patient.getId());
        System.out.println("New Patient without insurance "+newPatient);
    }

    @Test
    public void createAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025, 12, 13, 12, 12, 12))
                .reason("Body Pain")
                .build();

       var newAppointment =  appointmentService.createAppointment(appointment, 2L, 2L);

        System.out.print("New Appointment Created Successfully------------->" + newAppointment);

       var reAsignedAppointment =  appointmentService.reasignAppointment(newAppointment.getId(), 1L);
       System.out.println("Re-Assigned Appointment Successfully------------->"+reAsignedAppointment);
    }
}
