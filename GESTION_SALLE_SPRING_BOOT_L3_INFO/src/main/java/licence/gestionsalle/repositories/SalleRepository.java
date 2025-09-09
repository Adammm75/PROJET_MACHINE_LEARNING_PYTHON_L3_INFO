package licence.gestionsalle.repositories;

import licence.gestionsalle.entities.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SalleRepository extends JpaRepository<Salle, Integer>
{
    @Override
    List<Salle> findAll();

    @Override
    Optional<Salle> findById(Integer integer);
}