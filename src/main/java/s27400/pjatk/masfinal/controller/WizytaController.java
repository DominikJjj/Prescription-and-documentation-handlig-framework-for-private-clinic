package s27400.pjatk.masfinal.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import s27400.pjatk.masfinal.dto.OpiniaDTO;
import s27400.pjatk.masfinal.dto.ReceptaDTO;
import s27400.pjatk.masfinal.dto.WizytaDTO;
import s27400.pjatk.masfinal.service.WizytaService;

@RestController
@RequestMapping("api/wizyta")
@AllArgsConstructor
public class WizytaController {
    private final WizytaService wizytaService;

    @PostMapping("/dodaj")
    public ResponseEntity<?> dodajWizyta(@Valid @RequestBody WizytaDTO dto){

        String saved = wizytaService.dodajWizyte(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PostMapping("/dodaj/recepta")
    public ResponseEntity<?> dodajRecepta(@Valid @RequestBody ReceptaDTO dto){
        String saved = wizytaService.dodajRecepte(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PostMapping("/dodaj/opinia")
    public ResponseEntity<?> dodajOpinia(@Valid @RequestBody OpiniaDTO dto){
        String saved = wizytaService.dodajOpinie(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }
}
