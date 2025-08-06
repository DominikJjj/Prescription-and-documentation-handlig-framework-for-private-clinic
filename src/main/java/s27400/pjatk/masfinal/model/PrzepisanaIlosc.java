package s27400.pjatk.masfinal.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = {"lek_id", "recepta_id"})
})
public class PrzepisanaIlosc{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotNull
    private Integer przepisanaIlosc;
    @NotBlank
    private String zalecaneDawkowanie;

    //Asocjacja do Lek
    @ManyToOne
    @JoinColumn(name = "lek_id", nullable = false)
    @NotNull
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Lek dotyczyLek;

    //Asocjacja do Recepta
    @ManyToOne
    @JoinColumn(name = "recepta_id", nullable = false)
    @NotNull
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Recepta dotyczyRecepta;
}
