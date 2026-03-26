package edu.sau.bigdata.devops_project_2.repository;

// Bunları ekle:
import edu.sau.bigdata.devops_project_2.entity.Appointment;
import edu.sau.bigdata.devops_project_2.entity.Doctor;
import edu.sau.bigdata.devops_project_2.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {}