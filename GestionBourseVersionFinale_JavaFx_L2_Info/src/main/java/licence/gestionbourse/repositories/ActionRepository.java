package licence.gestionbourse.repositories;

import licence.gestionbourse.entities.Action;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ActionRepository extends JpaRepository<Action, Integer>
{
    @Override
    Optional<Action> findById(Integer integer);

    @Query(value="select a.idAction,a.nomAction from action a where a.idAction not in (select ach.numAction from acheter ach where ach.numTrader=:idTrader)",nativeQuery = true)
    public List<Action> getAllActionsNotOwn(@Param("idTrader") int idTrader);
}
