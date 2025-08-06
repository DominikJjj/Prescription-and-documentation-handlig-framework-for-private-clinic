package s27400.pjatk.masfinal.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OpiniaDTO {
    @NotNull
    @Min(value = 1, message = "Ilość gwiazdek nie może być mniejsza niż 1")
    @Max(value = 5, message = "Ilość gwiazdek nie może być większa niż 5")
    private Integer iloscGwiazdek;
    @NotBlank
    @Size(max = 200, message = "Opis nie może być dłuższy niz 200 znaków.")
    private String opis;
    @NotNull
    private Long wizyta_id;
}
