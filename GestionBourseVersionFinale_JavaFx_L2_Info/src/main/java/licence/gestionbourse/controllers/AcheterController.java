package licence.gestionbourse.controllers;

import licence.gestionbourse.entities.Acheter;
import licence.gestionbourse.entities.AcheterId;
import licence.gestionbourse.services.AcheterService;
import licence.gestionbourse.services.ActionService;
import licence.gestionbourse.services.TraderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AcheterController
{
    @Autowired
    private ActionService actionService;
    @Autowired
    private AcheterService acheterService;
    @Autowired
    private TraderService traderService;


    @GetMapping("/trader/{idTrader}/actions")
    public String getAllActionsByIdTrader(@PathVariable int idTrader, Model model)
    {
        model.addAttribute("actions",acheterService.findActionsByIdTrader(idTrader));
        model.addAttribute("idTrader",idTrader);
        return "actions";
    }
    @GetMapping("/action/{idAction}/{idTrader}/vendre")
    public String getAction(@PathVariable int idAction,@PathVariable int idTrader, Model model)
    {
        model.addAttribute("action",acheterService.getActionDtoById(idAction,idTrader));
        return "vendreAction";
    }
    @PostMapping("/action/vendre")
    public String vendreAction(@RequestParam("txtIdAction") int idAction, @RequestParam("txtQuantiteAction") int quantite,
                               @RequestParam("txtIdTrader") int idTrader, Model model)
    {
        Acheter acheter = acheterService.findById(idTrader,idAction).get();
        if(quantite > acheter.getQuantite())
        {
            model.addAttribute("action",acheterService.getActionDtoById(idAction,idTrader));
            model.addAttribute("erreur","Impossible de vendre plus que ce que vous possédez");
            return "vendreAction";
        }
        else if(quantite < acheter.getQuantite())
        {
            acheter.setQuantite(acheter.getQuantite() - quantite);
            acheterService.update(acheter);
            model.addAttribute("actions",acheterService.findActionsByIdTrader(idTrader));
            model.addAttribute("idTrader",idTrader);
            return "actions";
        }
        else
        {
            acheterService.delete(acheter);
            model.addAttribute("actions",acheterService.findActionsByIdTrader(idTrader));
            model.addAttribute("idTrader",idTrader);
            return "actions";
        }
    }
    @PostMapping("/action/acheter")
    public String acheterAction(@RequestParam("txtIdAction") int idAction,
                                @RequestParam("txtNomAction") String nomAction,
                                @RequestParam("txtQuantiteAction") int quantite,
                                @RequestParam("txtPrixAction") double prixAction,
                                @RequestParam("txtIdTrader") int idTrader,
                                Model model)
    {
        Acheter acheter = new Acheter();
        AcheterId acheterId = new AcheterId();
        acheterId.setNumAction(idAction);
        acheterId.setNumTrader(idTrader);
        acheter.setId(acheterId);
        acheter.setNumAction(actionService.getActionByID(idAction).get());
        acheter.setNumTrader(traderService.findById(idTrader).get());
        acheter.setQuantite(quantite);
        acheter.setMontantAchat(prixAction);
        acheterService.create(acheter);
        model.addAttribute("actions",actionService.getAllActionsNotOwn(idTrader));
        model.addAttribute("idTrader",idTrader);
        return "actionsNotIn";
    }
}
