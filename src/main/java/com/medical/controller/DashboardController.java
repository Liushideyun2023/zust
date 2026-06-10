package com.medical.controller;

import com.medical.entity.AppointmentStatus;
import com.medical.entity.PrescriptionStatus;
import com.medical.entity.UserRole;
import com.medical.service.AppointmentService;
import com.medical.service.MedicineService;
import com.medical.service.PrescriptionService;
import com.medical.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin
public class DashboardController {

    private final UserService userService;
    private final AppointmentService appointmentService;
    private final PrescriptionService prescriptionService;
    private final MedicineService medicineService;

    public DashboardController(UserService userService,
                               AppointmentService appointmentService,
                               PrescriptionService prescriptionService,
                               MedicineService medicineService) {
        this.userService = userService;
        this.appointmentService = appointmentService;
        this.prescriptionService = prescriptionService;
        this.medicineService = medicineService;
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalPatients", userService.findByRole(UserRole.PATIENT).size());
        stats.put("totalDoctors", userService.findByRole(UserRole.DOCTOR).size());
        stats.put("todayAppointments", appointmentService.countByDate(LocalDate.now()));
        stats.put("pendingPrescriptions", prescriptionService.countByStatus(PrescriptionStatus.PENDING));
        stats.put("lowStockMedicines", medicineService.findLowStock().size());
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/today")
    public ResponseEntity<Map<String, Object>> getTodayOverview() {
        Map<String, Object> overview = new HashMap<>();
        LocalDate today = LocalDate.now();
        overview.put("appointments", appointmentService.findByDate(today));
        overview.put("appointmentCount", appointmentService.countByDate(today));
        overview.put("pendingPrescriptions", prescriptionService.findByStatus(PrescriptionStatus.PENDING));
        overview.put("lowStockMedicines", medicineService.findLowStock());
        return ResponseEntity.ok(overview);
    }
}
