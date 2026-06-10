package com.medical.service;

import com.medical.entity.*;
import com.medical.repository.PrescriptionRepository;
import com.medical.repository.PrescriptionItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final PrescriptionItemRepository prescriptionItemRepository;
    private final MedicineService medicineService;

    public PrescriptionService(PrescriptionRepository prescriptionRepository,
                               PrescriptionItemRepository prescriptionItemRepository,
                               MedicineService medicineService) {
        this.prescriptionRepository = prescriptionRepository;
        this.prescriptionItemRepository = prescriptionItemRepository;
        this.medicineService = medicineService;
    }

    public Prescription create(Prescription prescription) {
        prescription.setStatus(PrescriptionStatus.PENDING);
        Prescription saved = prescriptionRepository.save(prescription);
        // Save items
        for (PrescriptionItem item : prescription.getItems()) {
            item.setPrescription(saved);
            prescriptionItemRepository.save(item);
        }
        return saved;
    }

    public Optional<Prescription> findById(Long id) {
        return prescriptionRepository.findById(id);
    }

    public List<Prescription> findAll() {
        return prescriptionRepository.findAll();
    }

    public List<Prescription> findByPatient(Long patientId) {
        return prescriptionRepository.findByPatientId(patientId);
    }

    public List<Prescription> findByDoctor(Long doctorId) {
        return prescriptionRepository.findByDoctorId(doctorId);
    }

    public List<Prescription> findByStatus(PrescriptionStatus status) {
        return prescriptionRepository.findByStatus(status);
    }

    public Prescription dispense(Long id, Long pharmacistId) {
        Prescription rx = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("处方不存在"));

        // Check stock for all items
        for (PrescriptionItem item : rx.getItems()) {
            if (!medicineService.checkStock(item.getMedicine().getId(), item.getQuantity())) {
                throw new RuntimeException("库存不足: " + item.getName());
            }
        }

        // Deduct stock
        for (PrescriptionItem item : rx.getItems()) {
            medicineService.deductStock(item.getMedicine().getId(), item.getQuantity());
        }

        rx.setStatus(PrescriptionStatus.DISPENSED);
        rx.setDispensedAt(LocalDateTime.now());
        return prescriptionRepository.save(rx);
    }

    public long countByStatus(PrescriptionStatus status) {
        return prescriptionRepository.countByStatus(status);
    }

    public void delete(Long id) {
        prescriptionRepository.deleteById(id);
    }
}
