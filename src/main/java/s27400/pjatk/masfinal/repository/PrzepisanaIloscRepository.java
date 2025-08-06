package s27400.pjatk.masfinal.repository;

import org.springframework.data.repository.CrudRepository;
import s27400.pjatk.masfinal.model.PrzepisanaIlosc;

public interface PrzepisanaIloscRepository extends CrudRepository<PrzepisanaIlosc, Long> {
    Iterable<PrzepisanaIlosc> findAllByDotyczyReceptaId(Long id);
}
