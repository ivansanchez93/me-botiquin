package mx.com.mebotiquin.controllers.v1;

import mx.com.mebotiquin.dto.MedicineDTO;
import mx.com.mebotiquin.entities.Medicine;
import mx.com.mebotiquin.services.MedicineService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/medicamentos")
public class MedicineController {

    private MedicineService medicineService;

    public MedicineController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    @PostMapping
    public Medicine addMedicine(Medicine medicine) {
        return medicineService.addMedicine(medicine);
    }

    @GetMapping
    public List<MedicineDTO> getMedicines() {
        return medicineService.getAllMedicines();
    }
}
