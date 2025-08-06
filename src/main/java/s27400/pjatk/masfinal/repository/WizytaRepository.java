package s27400.pjatk.masfinal.repository;

import org.springframework.data.repository.CrudRepository;
import s27400.pjatk.masfinal.model.Wizyta;

public interface WizytaRepository extends CrudRepository<Wizyta, Long> {
    Iterable<Wizyta> findAllByPacjentIdAndReceptaIsNotNull(Long id);
}
