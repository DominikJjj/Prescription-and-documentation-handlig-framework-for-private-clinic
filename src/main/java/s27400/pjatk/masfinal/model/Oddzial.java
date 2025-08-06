package s27400.pjatk.masfinal.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Oddzial {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotBlank
    private String nazwa;
    @NotNull
    private LocalDate dataZalozenia;

    //Asocjacja do Lekarz (pracujący)
    @ManyToMany(mappedBy = "oddzialNalezy")
    @Builder.Default
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    @NotEmpty(message = "Na oddziale musi pracować najmniej jeden lekarz.")
    private Set<Lekarz> pracujacyLekarze = new HashSet<>();

    //Asocjacja do Lekarz (prowadzący)
    @NotNull
    @OneToOne
    @JoinColumn(name = "prowadzacy_id")
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Lekarz prowadzacy;

    //Subset
    public void setProwadzacy(Lekarz prowadzacy) {
        this.prowadzacy = prowadzacy;
        this.pracujacyLekarze.add(prowadzacy);
        prowadzacy.setOddzialProwadzony(this);
        prowadzacy.getOddzialNalezy().add(this);
    }
}
