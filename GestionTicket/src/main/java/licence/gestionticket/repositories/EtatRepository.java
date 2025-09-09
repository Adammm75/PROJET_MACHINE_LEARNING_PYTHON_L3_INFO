package licence.gestionticket.repositories;

import licence.gestionticket.entities.Etat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EtatRepository extends JpaRepository<Etat, Integer>
{
    @Override
    List<Etat> findAll();

    @Override
    Optional<Etat> findById(Integer integer);
}
