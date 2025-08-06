package s27400.pjatk.masfinal.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import s27400.pjatk.masfinal.model.ZdobycieSpecjalizacji;

import java.time.LocalDate;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LekarzDTO {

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
    @NotBlank
    private String NumerDyplomuLekarskiego;
    @NotNull
    private ZdobycieSpecjalizacjiLekarzDTO zdobytaSpecjalizacja;
    @NotNull
    private Long oddzial_pracuje_id;

}
