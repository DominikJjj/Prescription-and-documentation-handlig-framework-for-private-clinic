package s27400.pjatk.masfinal.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Wizyta {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotNull
    private LocalDate data;
    @NotBlank
    @Size(max = 300, message = "Opis objawów nie może być dłuższy niż 300 znaków.")
    @Column(length = 300)
    private String opisObjawow;
    private String diagnoza;

    //Asocjacja do Lekarz
    @ManyToOne
    @JoinColumn(name = "lekarz_id", nullable = false)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Lekarz lekarz;

    //Asocjacja do Osoba (musi być pacjentem)
    @ManyToOne
    @JoinColumn(name = "pacjent_id", nullable = false)
    @NotNull
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Osoba pacjent;

    //Asocjacja do Opinia (kompozycja)
    @OneToOne(mappedBy = "dotyczyWizyty", cascade = CascadeType.REMOVE, orphanRemoval = true) //albo .ALL
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Opinia opiniaWizyty;

    //Asocjacja do Recepta
    @OneToOne(mappedBy = "wRamachWizyty")
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Recepta recepta;
}
