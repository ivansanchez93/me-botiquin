package mx.com.mebotiquin.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Substance {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank
    private Integer quantity;

    @NotBlank
    @Enumerated(EnumType.STRING)
    private Units unit;

    @ManyToOne
    @JoinColumn(name = "medicine_id")
    private Medicine medicine;

}
