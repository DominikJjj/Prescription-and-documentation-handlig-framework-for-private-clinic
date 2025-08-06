package s27400.pjatk.masfinal.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lek {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotBlank
    private String nazwa;
    @NotNull
    private Double iloscSubstancjiCzynnej;
    @NotBlank
    private String producent;

    //Asocjacja do PrzepisanaIlosc
    @OneToMany(mappedBy = "dotyczyLek", cascade = CascadeType.REMOVE)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    @Builder.Default
    private Set<PrzepisanaIlosc> przepisanyW = new HashSet<>();
}
