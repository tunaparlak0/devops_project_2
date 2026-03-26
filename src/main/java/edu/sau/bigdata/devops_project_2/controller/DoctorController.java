package edu.sau.bigdata.devops_project_2.controller;

import edu.sau.bigdata.devops_project_2.entity.Doctor;
import edu.sau.bigdata.devops_project_2.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
    @Autowired private DoctorRepository repository;

    @GetMapping
    public List<Doctor> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        return repository.save(doctor);
    }

    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable Long id, @RequestBody Doctor details) {
        Doctor doctor = repository.findById(id).orElseThrow();
        doctor.setName(details.getName());
        doctor.setClinique(details.getClinique()); // Entity'deki isme göre güncellendi
        return repository.save(doctor);
    }

    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id) {
        repository.deleteById(id);
    }
}