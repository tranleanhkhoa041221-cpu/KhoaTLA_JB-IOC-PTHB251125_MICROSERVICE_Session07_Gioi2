package ra.edu.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.dto.PatientRequest;
import ra.edu.dto.PatientResponse;
import ra.edu.entity.Patient;
import ra.edu.repository.PatientRepository;
import ra.edu.service.PatientService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public PatientResponse savePatient(PatientRequest patientRequest) {
        Patient patient = Patient.builder()
                .id(patientRequest.getId())
                .fullName(patientRequest.getFullName())
                .dateOfBirth(patientRequest.getDateOfBirth())
                .gender(patientRequest.getGender())
                .phoneNumber(patientRequest.getPhoneNumber())
                .address(patientRequest.getAddress())
                .medicalHistory(patientRequest.getMedicalHistory())
                .build();

        Patient savedPatient = patientRepository.save(patient);
        return convertToResponse(savedPatient);
    }

    @Override
    public PatientResponse getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));
        return convertToResponse(patient);
    }

    @Override
    public List<PatientResponse> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PatientResponse updatePatient(Long id, PatientRequest patientRequest) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));

        patient.setFullName(patientRequest.getFullName());
        patient.setDateOfBirth(patientRequest.getDateOfBirth());
        patient.setGender(patientRequest.getGender());
        patient.setPhoneNumber(patientRequest.getPhoneNumber());
        patient.setAddress(patientRequest.getAddress());
        patient.setMedicalHistory(patientRequest.getMedicalHistory());

        Patient updatedPatient = patientRepository.save(patient);
        return convertToResponse(updatedPatient);
    }

    @Override
    public boolean deletePatient(Long id) {
        if (patientRepository.existsById(id)) {
            patientRepository.deleteById(id);
            return true;
        }
        throw new RuntimeException("Patient not found with id: " + id);
    }

    private PatientResponse convertToResponse(Patient patient) {
        return PatientResponse.builder()
                .id(patient.getId())
                .fullName(patient.getFullName())
                .dateOfBirth(patient.getDateOfBirth())
                .gender(patient.getGender())
                .phoneNumber(patient.getPhoneNumber())
                .address(patient.getAddress())
                .medicalHistory(patient.getMedicalHistory())
                .build();
    }
}
