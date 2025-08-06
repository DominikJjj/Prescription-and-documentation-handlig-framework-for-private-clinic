package s27400.pjatk.masfinal.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import s27400.pjatk.masfinal.dto.*;
import s27400.pjatk.masfinal.model.PracownikAdministracyjny;
import s27400.pjatk.masfinal.service.OsobaService;


@RestController
@RequestMapping("api/osoba")
@AllArgsConstructor
public class OsobaController {
    private final OsobaService osobaService;



    @PostMapping("/pacjent")
    public ResponseEntity<?> dodajOsobe(@Valid @RequestBody PacjentDTO dto){

        String saved = osobaService.dodajPacjenta(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PostMapping("/pracownik/lekarz")
    public ResponseEntity<?> dodajPracownikaLekarza(@Valid @RequestBody LekarzDTO ldto){

        String saved = osobaService.dodajPracownikaLekarza(ldto);


        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PostMapping("/pracownik/administracja")
    public ResponseEntity<?> dodajPracownikaAdministracji(@Valid @RequestBody PracownikAdministracyjnyDTO dto){

        PracownikAdministracyjny p = osobaService.dodajPracownikAdministracyjny(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Dodano pracownika administacyjnego. Pracował tyle lat: " + p.wyswietlLataPracyWPrzychodni());
    }

    @PostMapping("/pracownik/kierownik")
    public ResponseEntity<?> dodajPracownikKierownik(@Valid @RequestBody KierownikDTO dto){

        String saved = osobaService.dodajPracownikKierownik(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PostMapping("/pracownik/kierownik/{id}/degradacja")
    public ResponseEntity<?> degradujKierownika(@PathVariable("id") Long id){
        String saved = osobaService.degradujKierownika(id);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PostMapping("/pracownik/administracja/{id}/awans")
    public ResponseEntity<?> awansujPracownikaAdministracji(@PathVariable("id") Long id, @RequestBody Integer lataDoswiadczeniaNaStanowiskachKierowniczych){
        String saved = osobaService.awansujPracownikaAdministacji(id, lataDoswiadczeniaNaStanowiskachKierowniczych);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PutMapping("/pracownik/{id}/pacjent")
    public ResponseEntity<?> dodajRolePacjent(@PathVariable("id") Long id, @Valid @RequestBody DodatekPacjentDTO dto){

        osobaService.dodajRolePacjent(id, dto);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Osoba o id: " + id + "została pacjentem");
    }


}
