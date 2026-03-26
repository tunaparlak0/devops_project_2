package edu.sau.bigdata.devops_project_2.controller;

import edu.sau.bigdata.devops_project_2.entity.Appointment;
import edu.sau.bigdata.devops_project_2.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    @Autowired private AppointmentRepository repository;

    @GetMapping
    public List<Appointment> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        return repository.save(appointment);
    }

    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id, @RequestBody Appointment details) {
        Appointment appointment = repository.findById(id).orElseThrow();
        appointment.setAppDate(details.getAppDate()); // Entity'deki isme göre güncellendi
        appointment.setAppTime(details.getAppTime()); // Entity'deki isme göre güncellendi
        appointment.setPatient(details.getPatient());
        appointment.setDoctor(details.getDoctor());
        return repository.save(appointment);
    }

    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id) {
        repository.deleteById(id);
    }
}