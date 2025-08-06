package s27400.pjatk.masfinal.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Lekarz extends Osoba{
    @NotBlank
    private String NumerDyplomuLekarskiego;

    //Asocjacja do ZdobycieSpecjalizacji
    @OneToMany(mappedBy = "dotyczyLekarz", cascade = {CascadeType.REMOVE, CascadeType.PERSIST, CascadeType.MERGE})
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    @Builder.Default
    private Set<ZdobycieSpecjalizacji> zdobyteSpecjalizacje = new HashSet<>();

    //Asocjacja do Oddzial (nalezy do)
    @ManyToMany
    @Builder.Default
    @JoinTable(
            name = "lekarz_oddzial_praca",
            joinColumns = @JoinColumn(name = "lekarz_id"),
            inverseJoinColumns = @JoinColumn(name = "oddzial_id")
    )
    //@NotEmpty(message = "Lekarz musi pracować na jakimś oddziale.")
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Oddzial> oddzialNalezy = new HashSet<>();

    //Asocjacja do Oddzial (prowadzi)
    @OneToOne(mappedBy = "prowadzacy")
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Oddzial oddzialProwadzony;

    //Asocjacja do Wizyta
    @OneToMany(mappedBy = "lekarz", fetch = FetchType.LAZY)
    @Builder.Default
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Wizyta> wizytyPrzeprowadzone = new HashSet<>();
}
