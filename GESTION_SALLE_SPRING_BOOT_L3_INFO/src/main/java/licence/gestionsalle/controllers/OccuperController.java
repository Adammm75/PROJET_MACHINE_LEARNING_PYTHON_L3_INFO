package licence.gestionsalle.controllers;

import licence.gestionsalle.dto.PlaceDTO;
import licence.gestionsalle.entities.Occuper;
import licence.gestionsalle.entities.OccuperId;
import licence.gestionsalle.services.OccuperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class OccuperController
{
    @Autowired
    private OccuperService occuperService;

    @GetMapping("/manifestation/{idManif}/salle/{idSalle}")
    @ResponseBody
    public List<PlaceDTO> getAllPlaces(@PathVariable("idManif") int idManif, @PathVariable("idSalle") int idSalle)
    {
        List<PlaceDTO> places = occuperService.findAllPlacesWithTarif(idManif, idSalle);
        return places;
    }

    @GetMapping("/reserver/{idManif}/{idSalle}/{idPlace}/{libre}")
    @ResponseBody
    public void save(@PathVariable("idManif") int idManif, @PathVariable("idSalle") int idSalle, @PathVariable("idPlace") int idPlace, @PathVariable("libre") int libre)
    {
        OccuperId occuperId = new OccuperId();
        occuperId.setNumManif(idManif);
        occuperId.setNumSalle(idSalle);
        occuperId.setNumPlace(idPlace);

        occuperService.findById(occuperId);
        Occuper occuper = new Occuper();
        occuper.setId(occuperId);
        occuper.setLibre(libre);
        occuperService.save(occuper);
    }

}
