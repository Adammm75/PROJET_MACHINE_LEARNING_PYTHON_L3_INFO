package licence.gestionsalle.controllers;

import jakarta.servlet.ServletRequest;
import licence.gestionsalle.dto.ManifestationDTO;
import licence.gestionsalle.entities.Manifestation;
import licence.gestionsalle.repositories.ManifestationRepository;
import licence.gestionsalle.services.ManifestationService;
import licence.gestionsalle.services.OccuperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class ManifestationController
{
    @Autowired
    private ManifestationService manifestationService;

    @Autowired
    private OccuperService occuperService;

    @PostMapping("/creerManif")
    public String addManifestation(@RequestParam("txtNomManif") String nomManif,
                                   @RequestParam("txtDateDebut") String dateDebut,
                                   @RequestParam("txtDateFin") String dateFin,
                                   @RequestParam("lstSalles") int numSalle)
    {
        manifestationService.save(nomManif, dateDebut, dateFin, numSalle);
        return "index";
    }

    @GetMapping("/manifestations")
    @ResponseBody
    public List<ManifestationDTO> getAllManif()
    {
        //List<ManifestationDTO> manif = manifestationService.findAllManifestations();
        List<ManifestationDTO> manif = manifestationService.findAllManifestationsDTO();
        return manif;
    }
}
