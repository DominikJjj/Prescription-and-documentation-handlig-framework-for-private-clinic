package s27400.pjatk.masfinal.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Recepta {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotNull
    private LocalDate dataPrzepisania;
    @NotNull
    private LocalDate dataWaznosci;
    @NotNull
    @Enumerated(EnumType.STRING)
    private ReceptaStan stan;

    //Asocjacja do Wizyta
    @OneToOne
    @JoinColumn(name = "wizyta_id")
    @NotNull
    private Wizyta wRamachWizyty;

    //Asocjacja do PrzepisanaIlosc
    @OneToMany(mappedBy = "dotyczyRecepta", cascade = CascadeType.REMOVE)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    //@NotEmpty(message = "Recepta musi zawierać najmniej jeden lek.")
    @Builder.Default
    private Set<PrzepisanaIlosc> uwzglednioneLeki = new HashSet<>();
}
