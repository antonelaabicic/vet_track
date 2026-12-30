package hr.algebra.vettrack.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpeciesDto {

    private Long id;

    @NotBlank(message = "Species name is required.")
    @Pattern(regexp = "[\\p{L} ]*", message = "Species name can only contain letters and spaces.")
    @Size(max = 100, message = "Species Name can't exceed 100 characters.")
    private String name;
}
