package re.edu.ss11.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import re.edu.ss11.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}