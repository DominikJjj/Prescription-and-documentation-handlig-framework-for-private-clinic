package s27400.pjatk.masfinal.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import s27400.pjatk.masfinal.model.ReceptaStan;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReceptaDTO {
    @NotNull
    private LocalDate dataPrzepisania;
    @NotNull
    private LocalDate dataWaznosci;
    @NotNull
    private Long wizyta_id;
    @NotNull
    PrzepisDTO przepisDTO;
}
