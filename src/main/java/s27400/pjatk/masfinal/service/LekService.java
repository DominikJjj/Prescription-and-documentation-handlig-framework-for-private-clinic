package s27400.pjatk.masfinal.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import s27400.pjatk.masfinal.dto.LekDTO;
import s27400.pjatk.masfinal.dto.PrzepisanaIloscDTO;
import s27400.pjatk.masfinal.model.Lek;
import s27400.pjatk.masfinal.model.PrzepisanaIlosc;
import s27400.pjatk.masfinal.model.Recepta;
import s27400.pjatk.masfinal.repository.LekRepository;
import s27400.pjatk.masfinal.repository.LekarzRepository;
import s27400.pjatk.masfinal.repository.PrzepisanaIloscRepository;
import s27400.pjatk.masfinal.repository.ReceptaRepository;

@Service
@Transactional
@AllArgsConstructor
public class LekService {
    private final LekRepository lekRepository;
    private final ReceptaRepository receptaRepository;
    private final PrzepisanaIloscRepository przepisanaIloscRepository;

    public String dodajLek(LekDTO dto){
        Lek lek = new Lek();
        lek.setNazwa(dto.getNazwa());
        lek.setProducent(dto.getProducent());
        lek.setIloscSubstancjiCzynnej(dto.getIloscSubstancjiCzynnej());

        Lek l = lekRepository.save(lek);

        return "Poprawnie zapisano lek do bazy danych pod ID: " + l.getId();
    }

    public String dodajLekRecepta(PrzepisanaIloscDTO dto){
        Lek lek = lekRepository.findById(dto.getLekId()).orElseThrow(() -> new EntityNotFoundException("Brak leku o podanym id."));
        Recepta recepta = receptaRepository.findById(dto.getReceptaId()).orElseThrow(() -> new EntityNotFoundException("Brak recepty o podanym id."));

        PrzepisanaIlosc toAdd = new PrzepisanaIlosc();
        toAdd.setPrzepisanaIlosc(dto.getPrzepisanaIlosc());
        toAdd.setZalecaneDawkowanie(dto.getZalecaneDawkowanie());
        toAdd.setDotyczyLek(lek);
        toAdd.setDotyczyRecepta(recepta);

        PrzepisanaIlosc p = przepisanaIloscRepository.save(toAdd);
        return "Poporawnie dodano lek o ID: " + lek.getId() + " do recepty o ID: " + recepta.getId() + ". NOWY REKORD ID: " + p.getId();
    }
}
