package s27400.pjatk.masfinal.guiDtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PacjentZwrotDTO {
    private Long id;
    private String pesel;
    private String imie;
    private String nazwisko;
}
