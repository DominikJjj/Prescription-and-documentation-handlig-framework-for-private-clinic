package s27400.pjatk.masfinal.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.Check;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Opinia {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotNull
    @Min(value = 1, message = "Ilość gwiazdek nie może być mniejsza niż 1")
    @Max(value = 5, message = "Ilość gwiazdek nie może być większa niż 5")
    private Integer iloscGwiazdek;
    @NotBlank
    @Column(length = 200)
    @Size(max = 200, message = "Opis nie może być dłuższy niz 200 znaków.")
    private String opis;

    //Asocjacja do Osoba (musi być pacjentem)
    @ManyToOne
    @JoinColumn(name = "wystawiajacy_pacjent_id", nullable = false)
    @NotNull
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Osoba wystawiajacy;

    //Asocjacja do Wizyta (kompozycja)
    @OneToOne(optional = false)
    @JoinColumn(name = "wizyta_id", nullable = false, updatable = false)
    @NotNull
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Wizyta dotyczyWizyty;
}
