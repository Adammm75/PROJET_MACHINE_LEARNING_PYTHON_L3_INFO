package licence.gestionsalle.repositories;

import licence.gestionsalle.dto.PlaceDTO;
import licence.gestionsalle.entities.Occuper;
import licence.gestionsalle.entities.OccuperId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OccuperRepository extends JpaRepository<Occuper, OccuperId>
{
    // Pour vous montrer que l'on n'est pas obligé de construire des objets DTO
    // et que l'on peut faire du SQL natif
    @Query(value = "SELECT DISTINCT o.numPlace, o.libre,t.prix " +
            "from occuper o " +
            "inner join place p on o.numPlace = p.idPlace " +
            "inner join tarif t on p.numTarif = t.idTarif " +
            "where o.numManif = :numManif " +
            "and o.numSalle = p.numSalle " +
            "and o.numSalle = :numSalle", nativeQuery = true)
    List<Object[]> findAllPlacesWithTarif(@Param("numManif") int numManif, @Param("numSalle") int numSalle);

    @Override
    <S extends Occuper> S saveAndFlush(S entity);

    @Override
    Optional<Occuper> findById(OccuperId occuperId);
}