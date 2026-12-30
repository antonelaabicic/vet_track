package hr.algebra.vettrack.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnimalDto {

    private Long id;

    @NotBlank(message = "Animal name is required.")
    @Size(max = 100, message = "Animal name cannot exceed 100 characters.")
    private String name;

    @PastOrPresent(message = "Date of birth can't be in the future.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateOfBirth;

    @Positive(message = "Weight must be greater than 0.")
    @Digits(integer = 4, fraction = 2, message = "Weight can have up to 4 integer and 2 decimal digits.")
    private BigDecimal weight;

    @NotNull(message = "Owner is required.")
    private Long ownerId;
    private String ownerName;

    @NotNull(message = "Species is required.")
    private Long speciesId;
    private String speciesName;
}
