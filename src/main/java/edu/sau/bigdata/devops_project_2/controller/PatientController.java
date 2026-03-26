package edu.sau.bigdata.devops_project_2.controller;

import edu.sau.bigdata.devops_project_2.entity.Patient;
import edu.sau.bigdata.devops_project_2.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {
    @Autowired private PatientRepository repository;

    @GetMapping
    public List<Patient> getAll() {
        return repository.findAll(); // Sadece bu kalsın, HTML kodlarını sil.
    }
    @PostMapping
    public Patient createPatient(@RequestBody Patient patient) {
        return repository.save(patient);
    }

    // VERİ GÜNCELLEME (PUT)
    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Long id, @RequestBody Patient patientDetails) {
        Patient patient = repository.findById(id).orElseThrow();
        patient.setName(patientDetails.getName());
        patient.setAddress(patientDetails.getAddress());
        patient.setTelephone(patientDetails.getTelephone());
        return repository.save(patient);
    }

    // VERİ SİLME (DELETE)
    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id) {
        repository.deleteById(id);
    }
}