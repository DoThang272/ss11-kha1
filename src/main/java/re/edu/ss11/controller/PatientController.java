package re.edu.ss11.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import re.edu.ss11.common.ApiRequest;
import re.edu.ss11.entity.Patient;
import re.edu.ss11.service.PatientService;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@Slf4j
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<ApiRequest<Patient>> addPatient(@RequestBody Patient patient) {

        // Log khi API được gọi
        log.info("API /api/patients được gọi");

        Patient savedPatient = patientService.addPatient(patient);

        return ResponseEntity.ok(
                ApiRequest.<Patient>builder()
                        .code(200)
                        .message("Thêm bệnh nhân thành công")
                        .data(savedPatient)
                        .build()
        );
    }
}