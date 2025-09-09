package licence.gestionsalle.services;

import licence.gestionsalle.dto.ManifestationDTO;
import licence.gestionsalle.dto.PlaceDTO;
import licence.gestionsalle.entities.Occuper;
import licence.gestionsalle.entities.OccuperId;
import licence.gestionsalle.repositories.OccuperRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class OccuperService
{
    @Autowired
    private OccuperRepository occuperRepository;

    public List<PlaceDTO> findAllPlacesWithTarif(int numManif, int numSalle)
    {
        List<Object[]> results = occuperRepository.findAllPlacesWithTarif(numManif, numSalle);

        List<PlaceDTO> places = new ArrayList<>();
        int numPlace;
        int libre;
        double tarif;
        for (Object[] result : results) {
            numPlace = (int) result[0];
            libre = (int) result[1];
            tarif = (double) result[2];

            places.add(new PlaceDTO(numPlace, libre, tarif));
        }
        return places;
    }

    public Occuper findById(OccuperId id)
    {
        return occuperRepository.findById(id).get();
    }

    public void save(Occuper place)
    {
        occuperRepository.saveAndFlush(place);
    }
}
