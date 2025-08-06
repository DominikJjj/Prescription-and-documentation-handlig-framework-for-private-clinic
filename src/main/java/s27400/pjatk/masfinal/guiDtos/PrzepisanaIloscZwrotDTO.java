package s27400.pjatk.masfinal.guiDtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrzepisanaIloscZwrotDTO {
    private Long object_Id;
    private Long lek_id;
    private Long recepta_id;
}
