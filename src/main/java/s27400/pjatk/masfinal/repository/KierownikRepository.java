package s27400.pjatk.masfinal.repository;

import org.springframework.data.repository.CrudRepository;
import s27400.pjatk.masfinal.model.Kierownik;

import java.util.Optional;

public interface KierownikRepository extends CrudRepository<Kierownik, Long> {
}
