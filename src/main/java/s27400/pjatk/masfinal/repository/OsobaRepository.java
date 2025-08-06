package s27400.pjatk.masfinal.repository;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;
import s27400.pjatk.masfinal.model.Osoba;
import s27400.pjatk.masfinal.model.Role;

import java.util.Optional;

public interface OsobaRepository extends CrudRepository<Osoba, Long>, JpaSpecificationExecutor<Osoba> {
    Optional<Osoba> findByRoleContainsAndId(Role role , Long id);
}
