package com.medical.controller;

import com.medical.entity.Prescription;
import com.medical.entity.PrescriptionStatus;
import com.medical.service.PrescriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    @GetMapping
    public ResponseEntity<List<Prescription>> getAllPrescriptions() {
        return ResponseEntity.ok(prescriptionService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPrescriptionById(@PathVariable Long id) {
        return prescriptionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Prescription>> getByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(prescriptionService.findByPatient(patientId));
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Prescription>> getByDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(prescriptionService.findByDoctor(doctorId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Prescription>> getByStatus(@PathVariable String status) {
        return ResponseEntity.ok(prescriptionService.findByStatus(PrescriptionStatus.valueOf(status)));
    }

    @PostMapping
    public ResponseEntity<Prescription> createPrescription(@RequestBody Prescription prescription) {
        return ResponseEntity.ok(prescriptionService.create(prescription));
    }

    @PutMapping("/{id}/dispense")
    public ResponseEntity<?> dispensePrescription(@PathVariable Long id, @RequestBody Map<String, Long> request) {
        Long pharmacistId = request.get("pharmacistId");
        return ResponseEntity.ok(prescriptionService.dispense(id, pharmacistId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePrescription(@PathVariable Long id) {
        prescriptionService.delete(id);
        return ResponseEntity.ok(Map.of("message", "删除成功"));
    }

    @GetMapping("/stats/count-by-status")
    public ResponseEntity<Map<String, Long>> countByStatus(@RequestParam String status) {
        return ResponseEntity.ok(Map.of("count", prescriptionService.countByStatus(PrescriptionStatus.valueOf(status))));
    }
}
