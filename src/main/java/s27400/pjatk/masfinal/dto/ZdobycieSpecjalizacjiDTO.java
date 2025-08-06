package s27400.pjatk.masfinal.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ZdobycieSpecjalizacjiDTO {
    @NotNull
    private LocalDate dataUzyskaniaSpecjalizacji;
    @NotNull
    private Integer numerDokumentuPotwierdzajacego;
    @NotNull
    private Long specjalizacja_id;
    @NotNull
    private Long lekarz_id;
}
