package s27400.pjatk.masfinal.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.SuperBuilder;
import s27400.pjatk.masfinal.exception.MyBusinessException;

import java.time.LocalDate;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
@SuperBuilder
public class Osoba {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false, unique = true)
    @NotBlank
    private String pesel;
    @NotBlank
    private String imie;
    @NotBlank
    private String nazwisko;
    @NotNull
    private LocalDate dataUrodzenia;
    @NotBlank
    private String adresZamieszkania;
    @NotBlank
    private String numerTelefonu;

    @ElementCollection
    @CollectionTable(name = "osoba_role", joinColumns = @JoinColumn(name = "osoba_id"))
    @Enumerated(EnumType.STRING)
    @Builder.Default
    @EqualsAndHashCode.Exclude
    private Set<Role> role = EnumSet.of(Role.OSOBA); //overlapping przechowywanie ról

    //Pacjent
    private LocalDate dataSmierci;

    @ElementCollection
    @CollectionTable(name = "przewlekle_choroby_alergie", joinColumns = @JoinColumn(name = "pacjent_id"))
    @Builder.Default
    private Set<String> przewlekleChorobyAlergie = new HashSet<>();

    //Asocjacja do Wizyta
    @OneToMany(mappedBy = "pacjent", fetch = FetchType.LAZY)
    @Builder.Default
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Wizyta> wizyty = new HashSet<>();

    //Asocjacja do Opinia (o wizycie)
    @OneToMany(mappedBy = "wystawiajacy", fetch = FetchType.LAZY)
    @Builder.Default
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Opinia> opinie = new HashSet<>();


    //Pracownik
    private Double pensja;

    private LocalDate dataZatrudnienia;

    private LocalDate dataZwolnienia;

    //Ograniczenia dotyczące ról

    public void setDataSmierci(LocalDate dataSmierci) {
        if (this.role.contains(Role.PACJENT)){
            this.dataSmierci = dataSmierci;
        }
    }

    public void setPrzewlekleChorobyAlergie(Set<String> przewlekleChorobyAlergie) {
        if (this.role.contains(Role.PACJENT)){
            this.przewlekleChorobyAlergie = przewlekleChorobyAlergie;
        }
    }

    public void setWizyty(Set<Wizyta> wizyty) {
        if (this.role.contains(Role.PACJENT)){
            this.wizyty = wizyty;
        }
    }

    public void setOpinie(Set<Opinia> opinie) {
        if (this.role.contains(Role.PACJENT)){
            this.opinie = opinie;
        }
    }

    public void setPensja(Double pensja) {
        if (this.role.contains(Role.PRACOWNIK)) {
            this.pensja = pensja;
        }

    }

    public void setDataZatrudnienia(LocalDate dataZatrudnienia) {
        if (this.role.contains(Role.PRACOWNIK)) {
            this.dataZatrudnienia = dataZatrudnienia;
        }
    }

    public void setDataZwolnienia(LocalDate dataZwolnienia) {
        if (this.role.contains(Role.PRACOWNIK)) {
            this.dataZwolnienia = dataZwolnienia;
        }
    }

    public void dodajPrzewlekleChorobyAlergie(String choroba) {
        if (this.role.contains(Role.PACJENT)){
            this.przewlekleChorobyAlergie.add(choroba);
        }else{
            throw new MyBusinessException("Dostepne tylko dla pacjenta.");
        }

    }

    public void dodajWizyty(Wizyta w) {
        if (this.role.contains(Role.PACJENT)){
            this.wizyty.add(w);
        }else{
            throw new MyBusinessException("Dostepne tylko dla pacjenta.");
        }

    }

    public void dodajOpinie(Opinia o) {
        if (this.role.contains(Role.PACJENT)){
            this.opinie.add(o);
        }else{
            throw new MyBusinessException("Dostepne tylko dla pacjenta.");
        }

    }
}
