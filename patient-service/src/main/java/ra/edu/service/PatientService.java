package ra.edu.service;

import ra.edu.dto.PatientRequest;
import ra.edu.dto.PatientResponse;
import ra.edu.entity.Patient;

import java.util.List;

public interface PatientService {
    PatientResponse savePatient(PatientRequest patientRequest);
    PatientResponse getPatientById(Long id);
    List<PatientResponse> getAllPatients();
    PatientResponse updatePatient(Long id, PatientRequest patientRequest);
    boolean deletePatient(Long id);
}
