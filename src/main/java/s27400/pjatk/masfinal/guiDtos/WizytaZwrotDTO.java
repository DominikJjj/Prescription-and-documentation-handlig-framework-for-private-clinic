package s27400.pjatk.masfinal.guiDtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WizytaZwrotDTO {
    private Long wizyta_id;
    private Long lekarz_id;
    private Long pacjent_id;
    private Long recepta_id;
}
