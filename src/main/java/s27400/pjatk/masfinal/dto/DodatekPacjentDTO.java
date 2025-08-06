package s27400.pjatk.masfinal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DodatekPacjentDTO {
    private LocalDate dataSmierci;
    private Set<String> przewlekleChorobyAlergie;
}
