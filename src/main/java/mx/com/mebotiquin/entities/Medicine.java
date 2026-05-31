package mx.com.mebotiquin.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @OneToMany(mappedBy = "medicine", cascade = CascadeType.ALL)
    @NotEmpty
    private List<Substance> substances;

    @NotBlank
    private Boolean generic;

    @NotBlank
    private Integer totalQuantity;

    @NotBlank
    private LocalDate expirationDate;

    @NotBlank
    @Enumerated(EnumType.STRING)
    private MedicineType medicineType;
}
