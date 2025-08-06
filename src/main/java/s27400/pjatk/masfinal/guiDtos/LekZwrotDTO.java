package s27400.pjatk.masfinal.guiDtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LekZwrotDTO {
    private Long lek_id;
    private String nazwa;
    private String producent;
}
