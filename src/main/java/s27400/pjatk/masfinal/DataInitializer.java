package s27400.pjatk.masfinal;

import lombok.RequiredArgsConstructor;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import s27400.pjatk.masfinal.model.*;
import s27400.pjatk.masfinal.repository.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer {
    private final OsobaRepository osobaRepository;
    private final LekarzRepository lekarzRepository;
    private final SpecjalizacjaRepository specjalizacjaRepository;
    private final ZdobycieSpecjalizacjiRepository zdobycieSpecjalizacjiRepository;
    private final OddzialRepository oddzialRepository;
    private final LekRepository lekRepository;
    private final PrzepisanaIloscRepository przepisanaIloscRepository;
    private final ReceptaRepository receptaRepository;
    private final WizytaRepository wizytaRepository;

    private List<Osoba> pacjenci = new ArrayList<>();
    private List<Lekarz> lekarze = new ArrayList<>();
    private List<Specjalizacja> specjalizacje = new ArrayList<>();

    private List<Lek> leki= new ArrayList<>();
    private List<Wizyta> wizyty= new ArrayList<>();
    private List<Recepta> recepty= new ArrayList<>();

    @EventListener
    public void atStart(ContextRefreshedEvent event){
        if (osobaRepository.count() == 0){
            Osoba osoba = new Osoba();
            osoba.setPesel("80011500007");
            osoba.setImie("Anna");
            osoba.setNazwisko("Nowak");
            osoba.setDataUrodzenia(LocalDate.of(1908,1,15));
            osoba.setAdresZamieszkania("Długa 12, Warszawa");
            osoba.getPrzewlekleChorobyAlergie().add("Alergia");
            osoba.getPrzewlekleChorobyAlergie().add("Cukrzyca");
            osoba.setNumerTelefonu("629912042");
            osoba.getRole().add(Role.PACJENT);
            osoba.setDataSmierci(null);

            Osoba osoba2 = new Osoba();
            osoba2.setPesel("80011500002");
            osoba2.setImie("Michal");
            osoba2.setNazwisko("Nasiłowski");
            osoba2.setDataUrodzenia(LocalDate.of(1999,1,15));
            osoba2.setAdresZamieszkania("Długa 12, Wroclaw");
            osoba2.setNumerTelefonu("629912042");
            osoba2.getRole().add(Role.PACJENT);
            osoba2.setDataSmierci(null);

            Osoba o1 = osobaRepository.save(osoba);
            Osoba o2 = osobaRepository.save(osoba2);
            pacjenci.add(o1);
            pacjenci.add(o2);
        }

        if (lekarzRepository.count() == 0){
            Lekarz lekarz = new Lekarz();
            lekarz.setPesel("70120100005");
            lekarz.setImie("Julia");
            lekarz.setNazwisko("Kowalska");
            lekarz.setDataUrodzenia(LocalDate.of(1970,12,1));
            lekarz.setAdresZamieszkania("Nowy Świat 10, Warszawa");
            lekarz.setNumerTelefonu("473201893");
            lekarz.getRole().add(Role.PRACOWNIK);
            lekarz.setPensja(20000.00);
            lekarz.setDataZatrudnienia(LocalDate.of(2022,12,12));
            lekarz.setNumerDyplomuLekarskiego("123123321");
            lekarz.setDataZwolnienia(null);


            Lekarz l = lekarzRepository.save(lekarz);
            lekarze.add(l);
        }

        if (specjalizacjaRepository.count() == 0){
            Specjalizacja specjalizacja = new Specjalizacja();
            specjalizacja.setNazwa("Kardiologia");

            Specjalizacja s = specjalizacjaRepository.save(specjalizacja);
            specjalizacje.add(s);
        }

        if (zdobycieSpecjalizacjiRepository.count() == 0){
            ZdobycieSpecjalizacji zs = new ZdobycieSpecjalizacji();
            zs.setDataUzyskaniaSpecjalizacji(LocalDate.of(2021,12,12));
            zs.setNumerDokumentuPotwierdzajacego(123321);
            zs.setDotyczySpecjalizacji(specjalizacje.get(0));
            zs.setDotyczyLekarz(lekarze.get(0));

            zdobycieSpecjalizacjiRepository.save(zs);
        }

        if (oddzialRepository.count() == 0){
            Oddzial oddzial = new Oddzial();
            oddzial.setProwadzacy(lekarze.get(0));
            oddzial.setNazwa("Kardiologiczny");
            oddzial.setDataZalozenia(LocalDate.of(2022,12,12));

            oddzialRepository.save(oddzial);
        }

        if (lekRepository.count() == 0){
            Lek lek1 = new Lek();
            lek1.setNazwa("Paracetamol");
            lek1.setProducent("Bayer");
            lek1.setIloscSubstancjiCzynnej(200.00);

            Lek l = lekRepository.save(lek1);
            leki.add(l);

            Lek lek2 = new Lek();
            lek2.setNazwa("Ketonal");
            lek2.setProducent("ProducentKetonalu");
            lek2.setIloscSubstancjiCzynnej(50.00);
            Lek l2 = lekRepository.save(lek2);
            leki.add(l2);
        }

        if (wizytaRepository.count() == 0){
            Wizyta w1 = new Wizyta();
            w1.setData(LocalDate.of(2025,5,5));
            w1.setOpisObjawow("goraczka");
            w1.setDiagnoza("grypa");
            w1.setLekarz(lekarze.get(0));
            w1.setPacjent(pacjenci.get(0));

            Wizyta ww1 = wizytaRepository.save(w1);
            wizyty.add(ww1);

            Wizyta w2 = new Wizyta();
            w2.setData(LocalDate.of(2025,6,6));
            w2.setOpisObjawow("bol");
            w2.setDiagnoza("siniak");
            w2.setLekarz(lekarze.get(0));
            w2.setPacjent(pacjenci.get(0));

            Wizyta ww2 = wizytaRepository.save(w2);
            wizyty.add(ww2);

            Wizyta w3 = new Wizyta();
            w3.setData(LocalDate.of(2025,1,16));
            w3.setOpisObjawow("drgawki");
            w3.setDiagnoza("choroba powazna");
            w3.setLekarz(lekarze.get(0));
            w3.setPacjent(pacjenci.get(0));

            Wizyta ww3 = wizytaRepository.save(w3);
            wizyty.add(ww3);

            Wizyta w4 = new Wizyta();
            w4.setData(LocalDate.of(2025,1,16));
            w4.setOpisObjawow("bol");
            w4.setDiagnoza("siniak");
            w4.setLekarz(lekarze.get(0));
            w4.setPacjent(pacjenci.get(1));

            Wizyta ww4 = wizytaRepository.save(w4);
            wizyty.add(ww4);
        }

        if (receptaRepository.count() == 0){
            Recepta r1 = new Recepta();
            r1.setStan(ReceptaStan.AKTYWNA);
            r1.setDataPrzepisania(LocalDate.of(2025,5,5));
            r1.setDataWaznosci(LocalDate.of(2025,12,5));
            r1.setWRamachWizyty(wizyty.get(0));

            Recepta rr1 = receptaRepository.save(r1);
            recepty.add(rr1);

            Recepta r2 = new Recepta();
            r2.setStan(ReceptaStan.WYGASLA);
            r2.setDataPrzepisania(LocalDate.of(2025,1,16));
            r2.setDataWaznosci(LocalDate.of(2025,5,5));
            r2.setWRamachWizyty(wizyty.get(2));

            Recepta rr2 = receptaRepository.save(r2);
            recepty.add(rr2);

            Recepta r3 = new Recepta();
            r3.setStan(ReceptaStan.AKTYWNA);
            r3.setDataPrzepisania(LocalDate.of(2025,1,16));
            r3.setDataWaznosci(LocalDate.of(2025,12,5));
            r3.setWRamachWizyty(wizyty.get(3));

            Recepta rr3 = receptaRepository.save(r3);
            recepty.add(rr3);
        }

        if (przepisanaIloscRepository.count() == 0){
            PrzepisanaIlosc p1 = new PrzepisanaIlosc();
            p1.setPrzepisanaIlosc(2);
            p1.setZalecaneDawkowanie("1 tabletka");
            p1.setDotyczyLek(leki.get(0));
            p1.setDotyczyRecepta(recepty.get(0));
            przepisanaIloscRepository.save(p1);

            PrzepisanaIlosc p2 = new PrzepisanaIlosc();
            p2.setPrzepisanaIlosc(3);
            p2.setZalecaneDawkowanie("2 tabletka");
            p2.setDotyczyLek(leki.get(1));
            p2.setDotyczyRecepta(recepty.get(0));
            przepisanaIloscRepository.save(p2);

            PrzepisanaIlosc p3 = new PrzepisanaIlosc();
            p3.setPrzepisanaIlosc(5);
            p3.setZalecaneDawkowanie("1 tabletka");
            p3.setDotyczyLek(leki.get(0));
            p3.setDotyczyRecepta(recepty.get(1));
            przepisanaIloscRepository.save(p3);

            PrzepisanaIlosc p4 = new PrzepisanaIlosc();
            p4.setPrzepisanaIlosc(5);
            p4.setZalecaneDawkowanie("1 tabletka");
            p4.setDotyczyLek(leki.get(1));
            p4.setDotyczyRecepta(recepty.get(2));
            przepisanaIloscRepository.save(p4);
        }
    }
}
