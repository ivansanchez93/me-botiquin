package mx.com.mebotiquin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import mx.com.mebotiquin.entities.MedicineType;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicineDTO {
    private Long id;
    private String name;
    private Boolean generic;
    private Integer totalQuantity;
    private LocalDate expirationDate;
    private MedicineType medicineType;
}
