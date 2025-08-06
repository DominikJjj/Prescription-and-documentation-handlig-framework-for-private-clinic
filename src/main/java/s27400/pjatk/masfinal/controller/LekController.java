package s27400.pjatk.masfinal.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import s27400.pjatk.masfinal.dto.LekDTO;
import s27400.pjatk.masfinal.dto.PrzepisanaIloscDTO;
import s27400.pjatk.masfinal.service.LekService;

@RestController
@RequestMapping("api/lek")
@AllArgsConstructor
public class LekController {
    private final LekService lekService;

    @PostMapping("/dodaj")
    public ResponseEntity<?> dodajLek(@Valid @RequestBody LekDTO dto){


        String saved = lekService.dodajLek(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PostMapping("przepis/dodaj")
    public ResponseEntity<?> dodajPrzepisanaIlosc(@Valid @RequestBody PrzepisanaIloscDTO dto){

        String saved = lekService.dodajLekRecepta(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }
}
