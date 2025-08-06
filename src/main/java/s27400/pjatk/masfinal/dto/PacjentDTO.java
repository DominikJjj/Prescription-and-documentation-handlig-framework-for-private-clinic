package s27400.pjatk.masfinal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import s27400.pjatk.masfinal.model.Opinia;
import s27400.pjatk.masfinal.model.Wizyta;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PacjentDTO {
    @NotBlank
    @Size(min = 11, max = 11)
    @Pattern(regexp = "\\d+")
    private String pesel;
    @NotBlank
    private String imie;
    @NotBlank
    private String nazwisko;
    @NotNull
    private LocalDate dataUrodzenia;
    @NotBlank
    private String adresZamieszkania;
    @NotBlank
    private String numerTelefonu;
    private LocalDate dataSmierci;
    private Set<String> przewlekleChorobyAlergie;
}
