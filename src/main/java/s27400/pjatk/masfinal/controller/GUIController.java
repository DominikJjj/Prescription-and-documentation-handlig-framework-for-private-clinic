package s27400.pjatk.masfinal.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import s27400.pjatk.masfinal.guiDtos.LekZwrotDTO;
import s27400.pjatk.masfinal.guiDtos.PacjentZwrotDTO;
import s27400.pjatk.masfinal.guiDtos.PrzepisanaIloscZwrotDTO;
import s27400.pjatk.masfinal.guiDtos.WizytaZwrotDTO;
import s27400.pjatk.masfinal.service.GUIService;

import java.util.List;

@RestController
@RequestMapping("api/gui")
@AllArgsConstructor
public class GUIController {
    private final GUIService guiService;

    @GetMapping("/pacjent/{id}")
    public ResponseEntity<PacjentZwrotDTO> wyswietlPacjent(@PathVariable("id") Long id){
        PacjentZwrotDTO pacjentZwrotDTO = guiService.wyswietlPacjenta(id);

        return ResponseEntity.ok(pacjentZwrotDTO);
    }

    @GetMapping("/pacjent/{id}/wizyty")
    public ResponseEntity<List<WizytaZwrotDTO>> wyswietlWizytyZReceptamiPacjenta(@PathVariable("id") Long id){
        List<WizytaZwrotDTO> res = guiService.wyswietlWizytyPacjenta(id);

        return ResponseEntity.ok(res);
    }

    @GetMapping("/recepta/{id}/przepisaneLeki")
    public ResponseEntity<List<PrzepisanaIloscZwrotDTO>> wyswietlPrzepisaneLekiWRamachRecepty(@PathVariable("id") Long id){
        List<PrzepisanaIloscZwrotDTO> res = guiService.wyswietlPrzepisaneLekiWRamachWizyty(id);

        return ResponseEntity.ok(res);
    }

    @GetMapping("/lek/{id}")
    public ResponseEntity<LekZwrotDTO> wyswietlInfoLek(@PathVariable("id")Long id){
        LekZwrotDTO res = guiService.wyswietlInfoLek(id);

        return ResponseEntity.ok(res);
    }

    @GetMapping("/pacjenci/zaawansowane")
    public ResponseEntity<List<PacjentZwrotDTO>> wyswietlPacjentowFiltr(@RequestParam(required = false) String choroby,
                                                                        @RequestParam(required = false) String miasto,
                                                                        @RequestParam(required = false) String pesel,
                                                                        @RequestParam(required = false) String nazwisko,
                                                                        @RequestParam(defaultValue = "false") boolean zywi){
        List<PacjentZwrotDTO> res = guiService.wyswietlPacjentowFiltr(choroby, miasto, pesel, nazwisko, zywi);

        return ResponseEntity.ok(res);
    }

}
