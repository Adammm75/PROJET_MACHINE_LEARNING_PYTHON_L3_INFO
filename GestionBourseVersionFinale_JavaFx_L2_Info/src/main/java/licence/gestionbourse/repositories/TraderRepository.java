package licence.gestionbourse.repositories;

import licence.gestionbourse.entities.Trader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TraderRepository extends JpaRepository<Trader,Integer>
{
    @Override
    List<Trader> findAll();

    @Override
    Optional<Trader> findById(Integer integer);
}
