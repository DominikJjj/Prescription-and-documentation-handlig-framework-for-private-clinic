package s27400.pjatk.masfinal.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import s27400.pjatk.masfinal.dto.OddzialDTO;
import s27400.pjatk.masfinal.service.OddzialService;

@RestController
@RequestMapping("api/oddzial")
@AllArgsConstructor
public class OddzialController {
    private final OddzialService oddzialService;

    @PostMapping("/dodaj")
    public ResponseEntity<?> dodajOddzial(@Valid @RequestBody OddzialDTO dto){


        String saved = oddzialService.dodajOddzial(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }
}
