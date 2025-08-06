package s27400.pjatk.masfinal.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import s27400.pjatk.masfinal.dto.SpecjalizacjaDTO;
import s27400.pjatk.masfinal.dto.ZdobycieSpecjalizacjiDTO;
import s27400.pjatk.masfinal.exception.MyBusinessException;
import s27400.pjatk.masfinal.model.Lekarz;
import s27400.pjatk.masfinal.model.Specjalizacja;
import s27400.pjatk.masfinal.model.ZdobycieSpecjalizacji;
import s27400.pjatk.masfinal.repository.LekarzRepository;
import s27400.pjatk.masfinal.repository.SpecjalizacjaRepository;
import s27400.pjatk.masfinal.repository.ZdobycieSpecjalizacjiRepository;

import java.util.Optional;

@Service
@Transactional
@AllArgsConstructor
public class SpecjalizacjaService {
    private final SpecjalizacjaRepository specjalizacjaRepository;
    private final ZdobycieSpecjalizacjiRepository zdobycieSpecjalizacjiRepository;
    private final LekarzRepository lekarzRepository;

    public String dodajSpecjalizajce(SpecjalizacjaDTO dto){
        Specjalizacja toAdd = new Specjalizacja();
        toAdd.setNazwa(dto.getNazwa());
        Specjalizacja specjalizacja = specjalizacjaRepository.save(toAdd);
        return "Specjalizacja o nazwie: " + toAdd.getNazwa() + " dodana. NOWY REKORD ID: " + specjalizacja.getId();
    }

    public String dodajZdobycieSpecjalizacji(ZdobycieSpecjalizacjiDTO dto){

        Lekarz lekarz = lekarzRepository.findById(dto.getLekarz_id()).orElseThrow(() -> new EntityNotFoundException("Nie znaleziono lekarza o podanym id"));
        Specjalizacja specjalizacja = specjalizacjaRepository.findById(dto.getSpecjalizacja_id()).orElseThrow(() -> new EntityNotFoundException("Nie znaleziono specjalizacji o podanym id"));


        ZdobycieSpecjalizacji toAdd = new ZdobycieSpecjalizacji();
        toAdd.setDataUzyskaniaSpecjalizacji(dto.getDataUzyskaniaSpecjalizacji());
        toAdd.setNumerDokumentuPotwierdzajacego(dto.getNumerDokumentuPotwierdzajacego());
        toAdd.setDotyczyLekarz(lekarz);
        toAdd.setDotyczySpecjalizacji(specjalizacja);

        ZdobycieSpecjalizacji zs = zdobycieSpecjalizacjiRepository.save(toAdd);

        return "Lekarz id: " + lekarz.getId() + " zdobyl specjalizacje id: " + specjalizacja.getId() + ". NOWY REKORD ID: " + zs.getId();
    }


}
