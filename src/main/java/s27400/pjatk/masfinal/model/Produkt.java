package s27400.pjatk.masfinal.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produkt {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long identyfikator;
    @NotBlank
    private String nazwa;
    @NotNull
    private Double cena;
    @NotBlank
    @Column(length = 200)
    @Size(max = 200, message = "Opis nie może mieć więcej niż 200 znaków.")
    private String opis;

    //Asocjacja do Zamowienie
    @ManyToMany(mappedBy = "produkty")
    @Builder.Default
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Zamowienie> wZamowieniach = new HashSet<>();
}
