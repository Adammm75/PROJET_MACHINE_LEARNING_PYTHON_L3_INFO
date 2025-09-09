package licence.gestionticket.controllers;

import licence.gestionticket.entities.Etat;
import licence.gestionticket.entities.Ticket;
import licence.gestionticket.entities.User;
import licence.gestionticket.services.EtatService;
import licence.gestionticket.services.TicketService;
import licence.gestionticket.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class HomeController
{
    @Autowired
    private UserService userService;

    @Autowired
    private TicketService ticketService;

    @Autowired
    private EtatService etatService;

    private User user;

    @GetMapping("/login")
    public String loginForm() {
        return "index";
    }

    @PostMapping("/connexion")
    public String connexion(@RequestParam String txtLogin, @RequestParam String txtMdp, Model model)
    {
        user =  userService.findByLoginUser(txtLogin, txtMdp);
        if(user != null)
        {
            model.addAttribute("user", user);
            if(user.getStatutUser().equals("admin"))
            {
                model.addAttribute("tickets", ticketService.findAll());
            }
            else
            {
                model.addAttribute("tickets", user.getTickets().stream().toList());
            }
            return "afficherTickets";
        }
        else
        {
            model.addAttribute("erreur", "Identifiants incorrects.");
            return "index";
        }
    }

    @GetMapping("/ticket/{idTicket}")
    public String ticket(@PathVariable int idTicket, Model model)
    {
        model.addAttribute("user", user);
        model.addAttribute("ticket", ticketService.findById(idTicket).get());
        model.addAttribute("etats", etatService.findAll());
        model.addAttribute("users", userService.findAll());
        return "modifierTicket";
    }

    @PostMapping("/update")
    public String updateTicket(@RequestParam int txtIdTicket, @RequestParam String txtDateTicket,
            @RequestParam int lstEtats, @RequestParam int lstUsers,Model model)
    {
        Ticket ticket = ticketService.findById(txtIdTicket).get();
        ticket.setDateTicket(LocalDate.parse(txtDateTicket));
        Etat etat = etatService.findById(lstEtats).get();
        ticket.setNumEtat(etat);
        User user1 = userService.findById(lstUsers).get();
        ticket.setNumUser(user1);
        ticketService.save(ticket);
        model.addAttribute("user", user);
        if(user.getStatutUser().equals("admin"))
        {
            model.addAttribute("tickets", ticketService.findAll());
        }
        else
        {
            user = userService.findById(lstUsers).get();
            model.addAttribute("tickets", user.getTickets().stream().toList());
        }
        return "afficherTickets";
    }
}
