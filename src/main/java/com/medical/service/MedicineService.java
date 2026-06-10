package com.medical.service;

import com.medical.entity.Medicine;
import com.medical.repository.MedicineRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MedicineService {

    private final MedicineRepository medicineRepository;

    public MedicineService(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    public Medicine create(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    public Optional<Medicine> findById(Long id) {
        return medicineRepository.findById(id);
    }

    public Optional<Medicine> findByCode(String code) {
        return medicineRepository.findByCode(code);
    }

    public List<Medicine> findAll() {
        return medicineRepository.findAll();
    }

    public List<Medicine> findByCategory(String category) {
        return medicineRepository.findByCategory(category);
    }

    public List<Medicine> searchByName(String name) {
        return medicineRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Medicine> findLowStock() {
        return medicineRepository.findByStockLessThanEqual(0).stream()
                .filter(m -> m.getStock() <= m.getMinStock())
                .toList();
    }

    public Medicine restock(Long id, Integer quantity) {
        Medicine med = medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("药品不存在"));
        med.setStock(med.getStock() + quantity);
        return medicineRepository.save(med);
    }

    public boolean checkStock(Long medicineId, Integer requiredQty) {
        Medicine med = medicineRepository.findById(medicineId)
                .orElseThrow(() -> new RuntimeException("药品不存在"));
        return med.getStock() >= requiredQty;
    }

    public void deductStock(Long medicineId, Integer quantity) {
        Medicine med = medicineRepository.findById(medicineId)
                .orElseThrow(() -> new RuntimeException("药品不存在"));
        if (med.getStock() < quantity) {
            throw new RuntimeException("库存不足: " + med.getName());
        }
        med.setStock(med.getStock() - quantity);
        medicineRepository.save(med);
    }

    public Medicine update(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    public void delete(Long id) {
        medicineRepository.deleteById(id);
    }
}
