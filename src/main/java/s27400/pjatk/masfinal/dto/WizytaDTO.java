package s27400.pjatk.masfinal.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class WizytaDTO {
    @NotNull
    private LocalDate data;
    @NotBlank
    @Size(max = 300, message = "Opis objawów nie może być dłuższy niż 300 znaków.")
    @Column(length = 300)
    private String opisObjawow;
    private String diagnoza;
    @NotNull
    private Long lekarz_id;
    @NotNull
    private Long pacjent_id;
}
