package com.medical.config;

import com.medical.entity.*;
import com.medical.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final MedicineRepository medicineRepository;
    private final AppointmentRepository appointmentRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final PrescriptionItemRepository prescriptionItemRepository;

    public DataInitializer(UserRepository userRepository,
                           MedicineRepository medicineRepository,
                           AppointmentRepository appointmentRepository,
                           PrescriptionRepository prescriptionRepository,
                           PrescriptionItemRepository prescriptionItemRepository) {
        this.userRepository = userRepository;
        this.medicineRepository = medicineRepository;
        this.appointmentRepository = appointmentRepository;
        this.prescriptionRepository = prescriptionRepository;
        this.prescriptionItemRepository = prescriptionItemRepository;
    }

    @Override
    public void run(String... args) {
        initUsers();
        initMedicines();
        initAppointments();
        initPrescriptions();
    }

    private void initUsers() {
        List<User> users = List.of(
            new User("patient01", "123456", "张三", UserRole.PATIENT, "男", 35, "13800138001", "310101199001011234"),
            new User("patient02", "123456", "李四", UserRole.PATIENT, "女", 28, "13800138002", "310101199201021234"),
            new User("patient03", "123456", "王五", UserRole.PATIENT, "男", 52, "13800138003", "310101197401031234"),
            new User("doctor01", "123456", "刘医生", UserRole.DOCTOR, "男", 45, "13900139001", null, "内科", "主任医师", "心血管疾病"),
            new User("doctor02", "123456", "陈医生", UserRole.DOCTOR, "女", 38, "13900139002", null, "外科", "副主任医师", "骨科"),
            new User("doctor03", "123456", "赵医生", UserRole.DOCTOR, "男", 42, "13900139003", null, "儿科", "主任医师", "小儿呼吸"),
            new User("doctor04", "123456", "孙医生", UserRole.DOCTOR, "女", 35, "13900139004", null, "妇科", "主治医师", "妇科内分泌"),
            new User("doctor05", "123456", "周医生", UserRole.DOCTOR, "男", 50, "13900139005", null, "内科", "主任医师", "消化内科"),
            new User("pharmacist01", "123456", "钱药师", UserRole.PHARMACIST, "女", 32, "13900139006", null, null, null, null),
            new User("admin", "123456", "系统管理员", UserRole.ADMIN, "男", 40, "13900139000", null, null, null, null)
        );
        userRepository.saveAll(users);
    }

    private void initMedicines() {
        List<Medicine> medicines = List.of(
            new Medicine("M001", "阿莫西林胶囊", "0.5g*24粒/盒", "盒", 150, 30, new BigDecimal("12.50"), "抗生素"),
            new Medicine("M002", "布洛芬缓释胶囊", "0.3g*20粒/盒", "盒", 200, 50, new BigDecimal("18.00"), "解热镇痛"),
            new Medicine("M003", "奥美拉唑肠溶胶囊", "20mg*14粒/盒", "盒", 80, 20, new BigDecimal("35.00"), "消化系统"),
            new Medicine("M004", "阿托伐他汀钙片", "20mg*7片/盒", "盒", 120, 25, new BigDecimal("42.00"), "心血管"),
            new Medicine("M005", "氯雷他定片", "10mg*6片/盒", "盒", 300, 60, new BigDecimal("15.00"), "抗过敏"),
            new Medicine("M006", "头孢克洛胶囊", "0.25g*12粒/盒", "盒", 10, 30, new BigDecimal("28.00"), "抗生素"),
            new Medicine("M007", "蒙脱石散", "3g*10袋/盒", "盒", 180, 40, new BigDecimal("22.00"), "消化系统"),
            new Medicine("M008", "复方甘草片", "100片/瓶", "瓶", 5, 20, new BigDecimal("8.50"), "呼吸系统"),
            new Medicine("M009", "硝苯地平控释片", "30mg*7片/盒", "盒", 90, 20, new BigDecimal("38.00"), "心血管"),
            new Medicine("M010", "维生素C片", "100mg*100片/瓶", "瓶", 500, 100, new BigDecimal("5.00"), "维生素")
        );
        medicineRepository.saveAll(medicines);
    }

    private void initAppointments() {
        User patient1 = userRepository.findByUsername("patient01").orElseThrow();
        User patient2 = userRepository.findByUsername("patient02").orElseThrow();
        User patient3 = userRepository.findByUsername("patient03").orElseThrow();
        User doctor1 = userRepository.findByUsername("doctor01").orElseThrow();
        User doctor4 = userRepository.findByUsername("doctor04").orElseThrow();
        User doctor5 = userRepository.findByUsername("doctor05").orElseThrow();

        List<Appointment> appointments = List.of(
            new Appointment(patient1, doctor1, "内科", LocalDate.of(2026, 6, 10), LocalTime.of(9, 0), "头晕、胸闷", AppointmentStatus.PENDING),
            new Appointment(patient2, doctor4, "妇科", LocalDate.of(2026, 6, 10), LocalTime.of(10, 0), "月经不调", AppointmentStatus.CONFIRMED),
            new Appointment(patient3, doctor1, "内科", LocalDate.of(2026, 6, 9), LocalTime.of(14, 0), "高血压复查", AppointmentStatus.COMPLETED),
            new Appointment(patient1, doctor5, "内科", LocalDate.of(2026, 6, 8), LocalTime.of(9, 30), "胃痛", AppointmentStatus.COMPLETED)
        );
        appointmentRepository.saveAll(appointments);
    }

    private void initPrescriptions() {
        User patient1 = userRepository.findByUsername("patient01").orElseThrow();
        User patient3 = userRepository.findByUsername("patient03").orElseThrow();
        User doctor5 = userRepository.findByUsername("doctor05").orElseThrow();
        User doctor1 = userRepository.findByUsername("doctor01").orElseThrow();
        User pharmacist = userRepository.findByUsername("pharmacist01").orElseThrow();

        Medicine med3 = medicineRepository.findByCode("M003").orElseThrow();
        Medicine med7 = medicineRepository.findByCode("M007").orElseThrow();
        Medicine med9 = medicineRepository.findByCode("M009").orElseThrow();
        Medicine med4 = medicineRepository.findByCode("M004").orElseThrow();

        Prescription rx1 = new Prescription("RX001", patient1, doctor5, "内科", LocalDate.of(2026, 6, 8), "慢性胃炎", PrescriptionStatus.DISPENSED, pharmacist);
        rx1 = prescriptionRepository.save(rx1);

        PrescriptionItem item1 = new PrescriptionItem(rx1, med3, "奥美拉唑肠溶胶囊", "20mg*14粒/盒", 2, "每日2次，每次1粒，饭前服用");
        PrescriptionItem item2 = new PrescriptionItem(rx1, med7, "蒙脱石散", "3g*10袋/盒", 1, "每日3次，每次1袋");
        prescriptionItemRepository.saveAll(List.of(item1, item2));

        Prescription rx2 = new Prescription("RX002", patient3, doctor1, "内科", LocalDate.of(2026, 6, 9), "高血压2级", PrescriptionStatus.PENDING, null);
        rx2 = prescriptionRepository.save(rx2);

        PrescriptionItem item3 = new PrescriptionItem(rx2, med9, "硝苯地平控释片", "30mg*7片/盒", 4, "每日1次，每次1片");
        PrescriptionItem item4 = new PrescriptionItem(rx2, med4, "阿托伐他汀钙片", "20mg*7片/盒", 2, "每日1次，每次1片，睡前服用");
        prescriptionItemRepository.saveAll(List.of(item3, item4));
    }
}
