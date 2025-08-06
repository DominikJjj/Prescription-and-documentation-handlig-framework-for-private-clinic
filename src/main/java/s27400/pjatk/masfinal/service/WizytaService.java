package s27400.pjatk.masfinal.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import s27400.pjatk.masfinal.dto.OpiniaDTO;
import s27400.pjatk.masfinal.dto.PrzepisanaIloscDTO;
import s27400.pjatk.masfinal.dto.ReceptaDTO;
import s27400.pjatk.masfinal.dto.WizytaDTO;
import s27400.pjatk.masfinal.exception.MyBusinessException;
import s27400.pjatk.masfinal.model.*;
import s27400.pjatk.masfinal.repository.*;

@Service
@Transactional
@AllArgsConstructor
public class WizytaService {
    private final LekarzRepository lekarzRepository;
    private final OsobaRepository osobaRepository;
    private final WizytaRepository wizytaRepository;
    private final ReceptaRepository receptaRepository;
    private final LekRepository lekRepository;
    private final PrzepisanaIloscRepository przepisanaIloscRepository;
    private final OpiniaRepository opiniaRepository;

    public String dodajWizyte(WizytaDTO dto){
        Lekarz lekarz = lekarzRepository.findById(dto.getLekarz_id()).orElseThrow(() -> new EntityNotFoundException("Nie ma lekarza o podanym id."));
        Osoba pacjent = osobaRepository.findById(dto.getPacjent_id()).orElseThrow(() -> new EntityNotFoundException("Nie ma osoby o podanym id."));
        String pesel1 = lekarz.getPesel();
        String pesel2 = pacjent.getPesel();

        if (pesel1.equals(pesel2)){
            throw new MyBusinessException("Pacjent i lekarz nie może być tą samą osobą.");
        }

        if (!pacjent.getRole().contains(Role.PACJENT)){
            throw new MyBusinessException("Osoba z którą lekarz ma przeprowadzić wizytę nie jest pacjentem");
        }

        Wizyta toAdd = new Wizyta();
        toAdd.setData(dto.getData());
        toAdd.setDiagnoza(dto.getDiagnoza());
        toAdd.setOpisObjawow(dto.getOpisObjawow());
        toAdd.setLekarz(lekarz);
        toAdd.setPacjent(pacjent);
        toAdd.setRecepta(null);
        toAdd.setOpiniaWizyty(null);

        Wizyta saved = wizytaRepository.save(toAdd);

        //lekarz.getWizytyPrzeprowadzone().add(toAdd);
        //pacjent.dodajWizyty(toAdd);

        return "Dodano nową wizytę id: " + saved.getId();
    }

    public PrzepisanaIlosc dodajLekRecepta(PrzepisanaIloscDTO dto, Recepta recepta){
        Lek lek = lekRepository.findById(dto.getLekId()).orElseThrow(() -> new EntityNotFoundException("Brak leku o podanym id."));

        PrzepisanaIlosc toAdd = new PrzepisanaIlosc();
        toAdd.setPrzepisanaIlosc(dto.getPrzepisanaIlosc());
        toAdd.setZalecaneDawkowanie(dto.getZalecaneDawkowanie());
        toAdd.setDotyczyLek(lek);
        toAdd.setDotyczyRecepta(recepta);

        return przepisanaIloscRepository.save(toAdd);
    }

    public String dodajRecepte(ReceptaDTO dto){
        Wizyta wizyta = wizytaRepository.findById(dto.getWizyta_id()).orElseThrow(() -> new EntityNotFoundException("Brak wizyty o takim id."));

        Recepta recepta = new Recepta();
        recepta.setStan(ReceptaStan.STWORZONA);
        recepta.setDataWaznosci(dto.getDataWaznosci());
        recepta.setDataPrzepisania(dto.getDataPrzepisania());
        recepta.setWRamachWizyty(wizyta);

        Recepta saved = receptaRepository.save(recepta);

        PrzepisanaIloscDTO temp = new PrzepisanaIloscDTO();
        temp.setLekId(dto.getPrzepisDTO().getLekId());
        temp.setReceptaId(saved.getId());
        temp.setPrzepisanaIlosc(dto.getPrzepisDTO().getPrzepisanaIlosc());
        temp.setZalecaneDawkowanie(dto.getPrzepisDTO().getZalecaneDawkowanie());

        PrzepisanaIlosc przepisanaIlosc = dodajLekRecepta(temp, saved);

        //saved.getUwzglednioneLeki().add(przepisanaIlosc);
        saved.setStan(ReceptaStan.AKTYWNA);
        //wizyta.setRecepta(saved);

        return "Dodano receptę id: " + saved.getId();
    }

    public String dodajOpinie(OpiniaDTO dto){
        Wizyta wizyta = wizytaRepository.findById(dto.getWizyta_id()).orElseThrow(() -> new EntityNotFoundException("Brak wizyty o takim id."));

        Opinia opinia = new Opinia();
        opinia.setOpis(dto.getOpis());
        opinia.setWystawiajacy(wizyta.getPacjent());
        opinia.setIloscGwiazdek(dto.getIloscGwiazdek());
        opinia.setDotyczyWizyty(wizyta);

        Opinia saved = opiniaRepository.save(opinia);

        //wizyta.setOpiniaWizyty(saved);

        return "Dodano opinię id: " + saved.getId();
    }
}
