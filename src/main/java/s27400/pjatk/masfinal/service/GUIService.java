package s27400.pjatk.masfinal.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestParam;
import s27400.pjatk.masfinal.exception.MyBusinessException;
import s27400.pjatk.masfinal.guiDtos.LekZwrotDTO;
import s27400.pjatk.masfinal.guiDtos.PacjentZwrotDTO;
import s27400.pjatk.masfinal.guiDtos.PrzepisanaIloscZwrotDTO;
import s27400.pjatk.masfinal.guiDtos.WizytaZwrotDTO;
import s27400.pjatk.masfinal.model.*;
import s27400.pjatk.masfinal.repository.LekRepository;
import s27400.pjatk.masfinal.repository.OsobaRepository;
import s27400.pjatk.masfinal.repository.PrzepisanaIloscRepository;
import s27400.pjatk.masfinal.repository.WizytaRepository;
import s27400.pjatk.masfinal.specification.OsobaSpecification;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class GUIService {
        private final OsobaRepository osobaRepository;
        private final WizytaRepository wizytaRepository;
        private final PrzepisanaIloscRepository przepisanaIloscRepository;
        private final LekRepository lekRepository;


    //Pacjent
    public PacjentZwrotDTO wyswietlPacjenta(Long id){
        Osoba pacjentZwrotDTO = osobaRepository.findByRoleContainsAndId(Role.PACJENT, id).orElseThrow(() -> new EntityNotFoundException("Brak pacjenta o tym id"));
        PacjentZwrotDTO result = new PacjentZwrotDTO();
        result.setId(pacjentZwrotDTO.getId());
        result.setImie(pacjentZwrotDTO.getImie());
        result.setNazwisko(pacjentZwrotDTO.getNazwisko());
        result.setPesel(pacjentZwrotDTO.getPesel());
        return result;
    }

    public List<WizytaZwrotDTO> wyswietlWizytyPacjenta(Long id){
        List<Wizyta> wizyty = (List<Wizyta>) wizytaRepository.findAllByPacjentIdAndReceptaIsNotNull(id);

        List<WizytaZwrotDTO> res = new ArrayList<>();
        for (Wizyta w : wizyty){
            WizytaZwrotDTO temp = new WizytaZwrotDTO();
            temp.setLekarz_id(w.getLekarz().getId());
            temp.setRecepta_id(w.getRecepta().getId());
            temp.setPacjent_id(w.getPacjent().getId());
            temp.setWizyta_id(w.getId());
            res.add(temp);
        }
        return res;
    }

    public List<PrzepisanaIloscZwrotDTO> wyswietlPrzepisaneLekiWRamachWizyty(Long id){
        List<PrzepisanaIlosc> temp = (List<PrzepisanaIlosc>) przepisanaIloscRepository.findAllByDotyczyReceptaId(id);

        List<PrzepisanaIloscZwrotDTO> res = new ArrayList<>();
        for (PrzepisanaIlosc p : temp){
            PrzepisanaIloscZwrotDTO zw = new PrzepisanaIloscZwrotDTO();
            zw.setObject_Id(p.getId());
            zw.setLek_id(p.getDotyczyLek().getId());
            zw.setRecepta_id(id);
            res.add(zw);
        }

        return res;
    }

    public LekZwrotDTO wyswietlInfoLek(Long id){
        Lek l = lekRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Brak leku."));

        LekZwrotDTO res = new LekZwrotDTO();
        res.setLek_id(id);
        res.setProducent(l.getProducent());
        res.setNazwa(l.getNazwa());
        return res;
    }

    public List<PacjentZwrotDTO> wyswietlPacjentowFiltr(String choroby,
                                                                        String miasto,
                                                                        String pesel,
                                                                        String nazwisko,
                                                                        boolean zywi){
        Specification<Osoba> osobaSpecification = OsobaSpecification.czyPacjent();
        if (StringUtils.hasText(choroby)){
            osobaSpecification = osobaSpecification.and(OsobaSpecification.posiadaChoroby(choroby));
        }

        if (StringUtils.hasText(miasto)){
            osobaSpecification = osobaSpecification.and(OsobaSpecification.filtrMiasto(miasto));
        }

        if (StringUtils.hasText(pesel)){
            osobaSpecification = osobaSpecification.and(OsobaSpecification.filtrPesel(pesel));
        }

        if (StringUtils.hasText(nazwisko)){
            osobaSpecification = osobaSpecification.and(OsobaSpecification.filtrNazwisko(nazwisko));
        }

        if (zywi){
            osobaSpecification = osobaSpecification.and(OsobaSpecification.filtrZyje());
        }

        List<Osoba> temp = osobaRepository.findAll(osobaSpecification);
        List<PacjentZwrotDTO> res = new ArrayList<>();
        for (Osoba o : temp){
            PacjentZwrotDTO to = new PacjentZwrotDTO();
            to.setPesel(o.getPesel());
            to.setImie(o.getImie());
            to.setNazwisko(o.getNazwisko());
            to.setId(o.getId());
            res.add(to);
        }
        return res;
    }
}
