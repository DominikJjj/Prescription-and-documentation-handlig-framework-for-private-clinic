package s27400.pjatk.masfinal.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = {"lekarz_id", "specjalizacja_id"})
})
public class ZdobycieSpecjalizacji {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotNull
    private LocalDate dataUzyskaniaSpecjalizacji;
    @NotNull
    private Integer numerDokumentuPotwierdzajacego;

    //Asocjacja do Specjalizacji
    @ManyToOne
    @JoinColumn(name = "specjalizacja_id", nullable = false)
    @NotNull
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Specjalizacja dotyczySpecjalizacji;

    //Asocjacja do Lekarz
    @ManyToOne
    @JoinColumn(name = "lekarz_id", nullable = false)
    @NotNull
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Lekarz dotyczyLekarz;
}
