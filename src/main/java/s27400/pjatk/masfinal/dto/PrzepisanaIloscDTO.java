package s27400.pjatk.masfinal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrzepisanaIloscDTO{
    @NotNull
    private Integer przepisanaIlosc;
    @NotBlank
    private String zalecaneDawkowanie;
    @NotNull
    private Long lekId;
    @NotNull
    private Long receptaId;
}
