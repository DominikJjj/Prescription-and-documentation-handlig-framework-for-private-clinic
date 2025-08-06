package s27400.pjatk.masfinal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class LekarzOutputDTO {
    @NotBlank
    @Size(min = 11, max = 11)
    @Pattern(regexp = "\\d+")
    private String pesel;
    @NotBlank
    private String imie;
    @NotBlank
    private String nazwisko;
}
