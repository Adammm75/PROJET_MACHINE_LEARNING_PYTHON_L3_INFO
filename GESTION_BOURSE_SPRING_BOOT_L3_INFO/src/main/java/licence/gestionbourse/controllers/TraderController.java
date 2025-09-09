package licence.gestionbourse.controllers;

import licence.gestionbourse.services.TraderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TraderController
{
    @Autowired
    TraderService traderService;

    @GetMapping("/traders")
    public String traders(Model model)
    {
        model.addAttribute("traders",traderService.findAll());
        return "traders";
    }
}
