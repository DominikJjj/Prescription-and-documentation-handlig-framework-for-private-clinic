package s27400.pjatk.masfinal.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashSet;
import java.util.Set;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class PracownikAdministracyjny extends Osoba{
    //Asocjacja do Zamowienie
    @OneToMany(mappedBy = "zamawiajacy", fetch = FetchType.LAZY)
    @Builder.Default
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Zamowienie> zamowienia = new HashSet<>();

    public Integer wyswietlLataPracyWPrzychodni(){
        if (this.getDataZwolnienia() == null){
            Period p = Period.between(this.getDataZatrudnienia(), LocalDate.now());
            return p.getYears();
        }
        return Period.between(this.getDataZatrudnienia(), this.getDataZwolnienia()).getYears();
    }
}
