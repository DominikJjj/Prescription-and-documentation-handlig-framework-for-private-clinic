package s27400.pjatk.masfinal.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import s27400.pjatk.masfinal.dto.OddzialDTO;
import s27400.pjatk.masfinal.exception.MyBusinessException;
import s27400.pjatk.masfinal.model.Lekarz;
import s27400.pjatk.masfinal.model.Oddzial;
import s27400.pjatk.masfinal.model.Role;
import s27400.pjatk.masfinal.repository.LekarzRepository;
import s27400.pjatk.masfinal.repository.OddzialRepository;

@Service
@Transactional
@AllArgsConstructor
public class OddzialService {
    private final OddzialRepository oddzialRepository;
    private final LekarzRepository lekarzRepository;

    public String dodajOddzial(OddzialDTO dto){
        Lekarz pro = lekarzRepository.findById(dto.getProwadzacy_id()).orElseThrow(() -> new EntityNotFoundException("Brak lekarza o podanym Id."));
        if (pro.getOddzialProwadzony() != null){
            throw new MyBusinessException("Podany lekarz prowadzi już oddział.");
        }

        Oddzial toAdd = new Oddzial();
        toAdd.setProwadzacy(pro);
        toAdd.setNazwa(dto.getNazwa());
        toAdd.setDataZalozenia(dto.getDataZalozenia());

        Oddzial o = oddzialRepository.save(toAdd);

        //pro.setOddzialProwadzony(saved);

        return "Porawnie dodano oddział " + toAdd.getNazwa() + ". NOWY REKORD ID: " + o.getId();
    }


}
