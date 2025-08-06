package s27400.pjatk.masfinal.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import s27400.pjatk.masfinal.dto.SpecjalizacjaDTO;
import s27400.pjatk.masfinal.dto.ZdobycieSpecjalizacjiDTO;
import s27400.pjatk.masfinal.service.SpecjalizacjaService;

@RestController
@RequestMapping("api/specjalizacja")
@AllArgsConstructor
public class SpecjalizacjaController {
    private final SpecjalizacjaService specjalizacjaService;

    @PostMapping("/dodaj")
    public ResponseEntity<?> dodajSpecjalizacje(@Valid @RequestBody SpecjalizacjaDTO dto){

        String saved = specjalizacjaService.dodajSpecjalizajce(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PostMapping("/zdobycie/dodaj")
    public ResponseEntity<?> dodajZdobycieSpecjalizacji(@Valid @RequestBody ZdobycieSpecjalizacjiDTO dto){

        String saved = specjalizacjaService.dodajZdobycieSpecjalizacji(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

}
