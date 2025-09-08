package licence.gestionbourse.repositories;

import licence.gestionbourse.dto.ActionDto;
import licence.gestionbourse.entities.Acheter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AcheterRepository extends JpaRepository<Acheter, Integer>
{
    @Override
    <S extends Acheter> S saveAndFlush(S entity);

    @Override
    void delete(Acheter entity);

    //@Query("select * from Acheter a where a .numTrader.id= :numTrader and a .numAction.id= :numAction")
    @Query(value = "select * from acheter where acheter.numTrader= :numTrader and acheter.numAction= :numAction",nativeQuery = true)
    Optional<Acheter> findById(@Param("numTrader") int numTrader, @Param("numAction") int numAction);

    @Query("select new licence.gestionbourse.dto.ActionDto(a.id,a.nomAction,ach.quantite,ach.montantAchat,ach.numTrader.id) from " +
            "Action a inner join Acheter ach on a.id = ach.numAction.id where ach.numTrader.id = :numTrader")
    List<ActionDto> findActionsByNumTrader(@Param("numTrader") int numTrader);

    @Query("select new licence.gestionbourse.dto.ActionDto(a.id,a.nomAction,ach.quantite,ach.montantAchat,ach.numTrader.id) from " +
            "Action a inner join Acheter ach on a.id = ach.numAction.id where ach.numTrader.id = :numTrader and ach.numAction.id = :numAction")
    ActionDto findActionByNumTraderAndByNumAction(@Param("numAction") int numAction,@Param("numTrader") int numTrader);
}
