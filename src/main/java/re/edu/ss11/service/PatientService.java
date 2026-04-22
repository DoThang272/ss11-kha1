package re.edu.ss11.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import re.edu.ss11.entity.Patient;
import re.edu.ss11.repository.PatientRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientService {

    private final PatientRepository patientRepository;

    public Patient addPatient(Patient patient) {

        // INFO log
        log.info("Đang thêm bệnh nhân với tên: {}", patient.getName());

        // WARN log
        if (patient.getAge() != null && patient.getAge() > 120) {
            log.warn("Tuổi bệnh nhân bất thường: {}", patient.getAge());
        }

        return patientRepository.save(patient);
    }
}
