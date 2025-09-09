package licence.gestionbourse.controllers;

import licence.gestionbourse.services.ActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ActionController
{
    @Autowired
    private ActionService actionService;

    @GetMapping("/actions/trader/{idTrader}")
    public String trader(@PathVariable int idTrader, Model model)
    {
        model.addAttribute("actions",actionService.getAllActionsNotOwn(idTrader));
        model.addAttribute("idTrader",idTrader);
        return "actionsNotIn";
    }
    @GetMapping("/action/{idAction}/{idTrader}/acheter")
    public String getActionById(@PathVariable int idAction,@PathVariable int idTrader, Model model)
    {
        model.addAttribute("action",actionService.getActionByID(idAction).get());
        model.addAttribute("idTrader",idTrader);
        return "acheterAction";
    }
}
