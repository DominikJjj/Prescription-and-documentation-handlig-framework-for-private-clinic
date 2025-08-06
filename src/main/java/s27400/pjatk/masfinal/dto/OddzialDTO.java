package s27400.pjatk.masfinal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import s27400.pjatk.masfinal.model.Lekarz;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OddzialDTO {
    @NotBlank
    private String nazwa;
    @NotNull
    private LocalDate dataZalozenia;
    @NotNull
    private Long prowadzacy_id;
}
