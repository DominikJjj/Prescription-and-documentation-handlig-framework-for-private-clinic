package s27400.pjatk.masfinal.specification;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Path;
import org.springframework.boot.autoconfigure.rsocket.RSocketProperties;
import org.springframework.data.jpa.domain.Specification;
import s27400.pjatk.masfinal.model.Osoba;
import s27400.pjatk.masfinal.model.Role;

public final class OsobaSpecification {
    private OsobaSpecification(){

    }

    public static Specification<Osoba> posiadaChoroby(String req){
        return ((root, query, criteriaBuilder) -> {
            query.distinct(true);
            Join<Osoba, String> join = root.join("przewlekleChorobyAlergie", JoinType.LEFT);
            return criteriaBuilder.equal(criteriaBuilder.lower(join), req.toLowerCase());
        });
    }

    public static Specification<Osoba> filtrMiasto(String req){
        return ((root, query, criteriaBuilder) -> {
            Path<String> pole = root.get("adresZamieszkania");
            return criteriaBuilder.like(criteriaBuilder.lower(pole), "%" + req.toLowerCase() + "%");
        });
    }

    public static Specification<Osoba> filtrPesel(String req){
        return ((root, query, criteriaBuilder) ->
            criteriaBuilder.equal(root.get("pesel"), req));
    }

    public static Specification<Osoba> filtrNazwisko(String req){
        return ((root, query, criteriaBuilder) -> {
            Path<String> pole = root.get("nazwisko");
            return criteriaBuilder.like(criteriaBuilder.lower(pole), "%" + req.toLowerCase() + "%");
        });
    }

    public static Specification<Osoba> filtrZyje(){
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.isNull(root.get("dataSmierci")));
    }

    public static Specification<Osoba> sprawdzRole(Role role){
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.isMember(role, root.get("role")));
    }

    public static Specification<Osoba> czyPacjent(){
        return sprawdzRole(Role.PACJENT);
    }
}
