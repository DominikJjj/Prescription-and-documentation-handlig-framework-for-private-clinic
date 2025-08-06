package s27400.pjatk.masfinal.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import s27400.pjatk.masfinal.dto.*;
import s27400.pjatk.masfinal.exception.MyBusinessException;
import s27400.pjatk.masfinal.model.*;
import s27400.pjatk.masfinal.repository.*;

import java.util.Optional;

@Service
@Transactional
@AllArgsConstructor
public class OsobaService {
    private final OsobaRepository osobaRepository;
    private final LekarzRepository lekarzRepository;
    private final PracownikAdministracyjnyRepository pracownikAdministracyjnyRepository;
    private final KierownikRepository kierownikRepository;
    private final OddzialRepository oddzialRepository;
    private final SpecjalizacjaRepository specjalizacjaRepository;
    private final ZdobycieSpecjalizacjiRepository zdobycieSpecjalizacjiRepository;
    private final EntityManager entityManager;



    public String dodajPacjenta(PacjentDTO dto){
        Osoba toAdd = new Osoba();
        toAdd.setPesel(dto.getPesel());
        toAdd.setImie(dto.getImie());
        toAdd.setNazwisko(dto.getNazwisko());
        toAdd.setDataUrodzenia(dto.getDataUrodzenia());
        toAdd.setAdresZamieszkania(dto.getAdresZamieszkania());
        toAdd.setNumerTelefonu(dto.getNumerTelefonu());
        toAdd.getRole().add(Role.PACJENT);
        toAdd.setPrzewlekleChorobyAlergie(dto.getPrzewlekleChorobyAlergie());
        toAdd.setDataSmierci(dto.getDataSmierci());
        Osoba o = osobaRepository.save(toAdd);
        return "Dodano pacjenta o PESELu: " + toAdd.getPesel() + ". NOWY REKORD ID: " + o.getId();
    }

    public ZdobycieSpecjalizacji dodajZdobycieSpecjalizacji(@NotNull ZdobycieSpecjalizacjiLekarzDTO dto, Lekarz lekarz){


        Specjalizacja specjalizacja = specjalizacjaRepository.findById(dto.getSpecjalizacja_id()).orElseThrow(() -> new EntityNotFoundException("Nie znaleziono specjalizacji o podanym id"));

        ZdobycieSpecjalizacji toAdd = new ZdobycieSpecjalizacji();
        toAdd.setDataUzyskaniaSpecjalizacji(dto.getDataUzyskaniaSpecjalizacji());
        toAdd.setNumerDokumentuPotwierdzajacego(dto.getNumerDokumentuPotwierdzajacego());
        toAdd.setDotyczyLekarz(lekarz);
        toAdd.setDotyczySpecjalizacji(specjalizacja);

        return zdobycieSpecjalizacjiRepository.save(toAdd);
    }


    public String dodajPracownikaLekarza(LekarzDTO dto){
        Oddzial oddzial = oddzialRepository.findById(dto.getOddzial_pracuje_id()).orElseThrow(() -> new EntityNotFoundException("Nie ma oddzialu o takim Id."));
        //Specjalizacja spec = specjalizacjaRepository.findById(dto.getZdobytaSpecjalizacja().getSpecjalizacja_id()).orElseThrow(() -> new EntityNotFoundException("Nie ma specjalizacji o takim Id."));

        Lekarz toAdd = new Lekarz();
        toAdd.setPesel(dto.getPesel());
        toAdd.setImie(dto.getImie());
        toAdd.setNazwisko(dto.getNazwisko());
        toAdd.setDataUrodzenia(dto.getDataUrodzenia());
        toAdd.setAdresZamieszkania(dto.getAdresZamieszkania());
        toAdd.setNumerTelefonu(dto.getNumerTelefonu());
        toAdd.getRole().add(Role.PRACOWNIK);
        toAdd.setPensja(dto.getPensja());
        toAdd.setDataZatrudnienia(dto.getDataZatrudnienia());
        toAdd.setDataZwolnienia(dto.getDataZwolnienia());
        toAdd.setNumerDyplomuLekarskiego(dto.getNumerDyplomuLekarskiego());
        toAdd.getOddzialNalezy().add(oddzial);
        toAdd.setOddzialProwadzony(null);

        Lekarz saved = lekarzRepository.save(toAdd);

        ZdobycieSpecjalizacji zdobycieSpecjalizacji = dodajZdobycieSpecjalizacji(dto.getZdobytaSpecjalizacja(), toAdd);


        //toAdd.getZdobyteSpecjalizacje().add(zdobycieSpecjalizacji);

        return "Dodano lekarza PESEL: " + toAdd.getPesel() + ". NOWY REKORD ID: " + saved.getId();
    }

    public PracownikAdministracyjny dodajPracownikAdministracyjny(PracownikAdministracyjnyDTO dto){
        PracownikAdministracyjny toAdd = new PracownikAdministracyjny();
        toAdd.setPesel(dto.getPesel());
        toAdd.setImie(dto.getImie());
        toAdd.setNazwisko(dto.getNazwisko());
        toAdd.setDataUrodzenia(dto.getDataUrodzenia());
        toAdd.setAdresZamieszkania(dto.getAdresZamieszkania());
        toAdd.setNumerTelefonu(dto.getNumerTelefonu());
        toAdd.getRole().add(Role.PRACOWNIK);
        toAdd.setPensja(dto.getPensja());
        toAdd.setDataZatrudnienia(dto.getDataZatrudnienia());
        toAdd.setDataZwolnienia(dto.getDataZwolnienia());

        return pracownikAdministracyjnyRepository.save(toAdd);
    }

    public String dodajPracownikKierownik(KierownikDTO dto){
        Kierownik toAdd = new Kierownik();
        toAdd.setPesel(dto.getPesel());
        toAdd.setImie(dto.getImie());
        toAdd.setNazwisko(dto.getNazwisko());
        toAdd.setDataUrodzenia(dto.getDataUrodzenia());
        toAdd.setAdresZamieszkania(dto.getAdresZamieszkania());
        toAdd.setNumerTelefonu(dto.getNumerTelefonu());
        toAdd.getRole().add(Role.PRACOWNIK);
        toAdd.setPensja(dto.getPensja());
        toAdd.setDataZatrudnienia(dto.getDataZatrudnienia());
        toAdd.setDataZwolnienia(dto.getDataZwolnienia());
        toAdd.setLataDoswiadczeniaKierownika(dto.getLataDoswiadczenia());

        Kierownik k = kierownikRepository.save(toAdd);

        return "Dodano kierownika PESEL: " + toAdd.getPesel() + ". NOWY REKORD ID: " + k.getId();
    }

    public String degradujKierownika(Long id){
        Kierownik k = kierownikRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Nie ma kierownika z takim id."));


        PracownikAdministracyjny p = new PracownikAdministracyjny();
        p.setPesel(k.getPesel());
        p.setImie(k.getImie());
        p.setNazwisko(k.getNazwisko());
        p.setDataUrodzenia(k.getDataUrodzenia());
        p.setAdresZamieszkania(k.getAdresZamieszkania());
        p.setNumerTelefonu(k.getNumerTelefonu());
        p.setPensja(k.getPensja());
        p.setDataZatrudnienia(k.getDataZatrudnienia());
        p.setDataZwolnienia(k.getDataZwolnienia());
        osobaRepository.delete(k);
        entityManager.flush();

        pracownikAdministracyjnyRepository.save(p);

        return "Kierownik o peselu: " + p.getPesel() + " został pracownikiem administracyjnym.";

    }

    public String awansujPracownikaAdministacji(Long id, Integer lataDoswiadczenia){
        PracownikAdministracyjny p = pracownikAdministracyjnyRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Nie ma pracownika administracyjnego z takim id."));
        Kierownik k = new Kierownik();
        k.setPesel(p.getPesel());
        k.setImie(p.getImie());
        k.setNazwisko(p.getNazwisko());
        k.setDataUrodzenia(p.getDataUrodzenia());
        k.setAdresZamieszkania(p.getAdresZamieszkania());
        k.setNumerTelefonu(p.getNumerTelefonu());
        k.setPensja(p.getPensja());
        k.setDataZatrudnienia(p.getDataZatrudnienia());
        k.setDataZwolnienia(p.getDataZwolnienia());
        k.setLataDoswiadczeniaKierownika(lataDoswiadczenia);

        osobaRepository.delete(p);
        entityManager.flush();

        kierownikRepository.save(k);

        return "Pracownik administracyjny o peselu: " + p.getPesel() + " został kierownikiem.";
    }

    public void dodajRolePacjent(Long id, DodatekPacjentDTO dto){
        Osoba o = osobaRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Nie ma osoby z takim id."));

        if (o.getRole().contains(Role.PACJENT)){
            throw new MyBusinessException("Podana osoba jest już Pacjentem.");
        }

        o.getRole().add(Role.PACJENT);
        o.setDataSmierci(dto.getDataSmierci());
        o.setPrzewlekleChorobyAlergie(dto.getPrzewlekleChorobyAlergie());
    }


}
