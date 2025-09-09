package licence.gestionsalle.controllers;

import licence.gestionsalle.entities.Salle;
import licence.gestionsalle.services.SalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class SalleController
{
    @Autowired
    private SalleService salleService;

    @GetMapping("/salle")
    @ResponseBody
    public List<Salle> findAll()
    {
        return salleService.findAll();
    }
}
