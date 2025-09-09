package licence.gestionsalle.services;

import licence.gestionsalle.dto.ManifestationDTO;
import licence.gestionsalle.entities.Manifestation;
import licence.gestionsalle.entities.Occuper;
import licence.gestionsalle.entities.OccuperId;
import licence.gestionsalle.repositories.ManifestationRepository;
import licence.gestionsalle.repositories.OccuperRepository;
import licence.gestionsalle.repositories.SalleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class ManifestationService
{
    @Autowired
    private ManifestationRepository manifestationRepository;

    @Autowired
    private SalleRepository salleRepository;

    @Autowired
    private OccuperRepository occuperRepository;

    public void save(String nomManif, String dateDebut, String dateFin,int numSalle)
    {
        Manifestation manifestation = new Manifestation();
        manifestation.setNomManif(nomManif);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate date = LocalDate.parse(dateDebut, formatter);
        manifestation.setDateDebut(date);
        date = LocalDate.parse(dateFin, formatter);
        manifestation.setDateFin(date);
        manifestation.setNumSalle(salleRepository.findById(numSalle).get());
        manifestationRepository.saveAndFlush(manifestation);

        for(int i = 1 ; i <= salleRepository.findById(numSalle).get().getNbPlaces();i++)
        {
            Occuper occuper = new Occuper();
            OccuperId occuperId = new OccuperId();
            occuperId.setNumManif(manifestation.getId());
            occuperId.setNumPlace(i);
            occuperId.setNumSalle(numSalle);
            occuper.setId(occuperId);
            occuper.setLibre(0);
            occuperRepository.save(occuper);
        }
    }

    public List<ManifestationDTO> findAllManifestationsDTO()
    {
        List<ManifestationDTO> manifestationsDTO = new ArrayList<>();
        manifestationsDTO =  manifestationRepository.findAllManifestationsDTO();
        return manifestationsDTO;
    }
}
