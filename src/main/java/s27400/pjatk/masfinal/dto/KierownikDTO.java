package s27400.pjatk.masfinal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KierownikDTO {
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
    @NotNull
    private Double pensja;
    @NotNull
    private LocalDate dataZatrudnienia;
    private LocalDate dataZwolnienia;
    @NotNull
    public Integer lataDoswiadczenia;
}
