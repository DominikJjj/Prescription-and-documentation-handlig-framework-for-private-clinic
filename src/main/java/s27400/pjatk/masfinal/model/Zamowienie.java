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
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Zamowienie{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long identyfikator;
    @NotNull
    private LocalDate dataZlozenia;
    @NotNull
    private Double calkowityKoszt;


    //Asocjacja do Produkt
    @ManyToMany
    @Builder.Default
    @JoinTable(
            name = "zamowienie_produkt",
            joinColumns = @JoinColumn(name = "zamowienie_id"),
            inverseJoinColumns = @JoinColumn(name = "produkt_id")
    )
    @NotEmpty(message = "Zamówienie musi zawierać przynajmniej jeden produkt")
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Produkt> produkty = new HashSet<>();

    //Asocjacja do PracownikAdministacyjny
    @ManyToOne
    @JoinColumn(name = "pracownikAdministarcyjny_id", nullable = false)
    @NotNull
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private PracownikAdministracyjny zamawiajacy;
}
