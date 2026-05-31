package mx.com.mebotiquin.services;

import mx.com.mebotiquin.dao.MedicineRepository;
import mx.com.mebotiquin.dto.MedicineDTO;
import mx.com.mebotiquin.entities.Medicine;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicineService {

    private MedicineRepository medicineRepository;

    public MedicineService(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    public List<MedicineDTO> getAllMedicines() {
        return medicineRepository.findAll()
                .stream()
                .map(
                        medicine -> new MedicineDTO(medicine.getId(),
                                medicine.getName(),
                                medicine.getGeneric(),
                                medicine.getTotalQuantity(),
                                medicine.getExpirationDate(),
                                medicine.getMedicineType())
                )
                .toList();
    }

    public Medicine addMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }
}
