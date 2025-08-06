package s27400.pjatk.masfinal.repository;

import org.springframework.data.repository.CrudRepository;
import s27400.pjatk.masfinal.model.Lekarz;
import s27400.pjatk.masfinal.model.ZdobycieSpecjalizacji;

import java.util.Optional;

public interface ZdobycieSpecjalizacjiRepository extends CrudRepository<ZdobycieSpecjalizacji, Long> {
}
