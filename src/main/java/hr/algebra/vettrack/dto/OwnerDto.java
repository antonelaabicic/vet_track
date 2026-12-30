package hr.algebra.vettrack.dto;

import jakarta.validation.constraints.Email;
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
public class OwnerDto {

    private Long id;

    @NotBlank(message = "First name is required.")
    @Pattern(regexp = "[\\p{L} '-]*", message = "First name contains invalid characters.")
    @Size(max = 100, message = "First name can't exceed 100 characters.")
    private String firstName;

    @NotBlank(message = "Last name is required.")
    @Pattern(regexp = "[\\p{L} '-]*", message = "Last name contains invalid characters.")
    @Size(max = 100, message = "Last name can't exceed 100 characters.")
    private String lastName;

    @NotBlank(message = "Email is required.")
    @Email(message = "Email must be valid.")
    @Size(max = 255, message = "Email can't exceed 255 characters.")
    private String email;
}
