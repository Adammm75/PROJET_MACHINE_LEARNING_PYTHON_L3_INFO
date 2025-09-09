package licence.gestionsalle.repositories;

import licence.gestionsalle.dto.ManifestationDTO;
import licence.gestionsalle.entities.Manifestation;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ManifestationRepository extends JpaRepository<Manifestation, Integer>
{
    @Override
    <S extends Manifestation> S saveAndFlush(S entity);

    /*@Query(value = "select m.idManif,m.nomManif, m.dateDebut,m.dateFin,s.idSalle,s.nomSalle,s.nbPlaces\n" +
            "from manifestation m \n" +
            "inner join salle s on m.numSalle = s.idSalle",
            nativeQuery = true)
    List<Object[]> findAllManifestations();*/

    @Query("SELECT new licence.gestionsalle.dto.ManifestationDTO(m.id, m.nomManif, m.dateDebut, m.dateFin, s.id, s.nomSalle, s.nbPlaces) " +
            "FROM Manifestation m JOIN m.numSalle s")
    List<ManifestationDTO> findAllManifestationsDTO();

    @Override
    Optional<Manifestation> findById(Integer integer);

    @Query(value = "select m.idManif from Manifestation m where m.nomManif = :nomManif",nativeQuery = true)
    Manifestation findManifestationByNomManif(@Param("nomManif") String nomManif);
}