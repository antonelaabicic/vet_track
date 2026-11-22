package hr.algebra.vettrack.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnimalDto {
    private Long id;
    private String name;
    private LocalDate dateOfBirth;
    private BigDecimal weight;

    private Long ownerId;
    private String ownerName;

    private Long speciesId;
    private String speciesName;
}
