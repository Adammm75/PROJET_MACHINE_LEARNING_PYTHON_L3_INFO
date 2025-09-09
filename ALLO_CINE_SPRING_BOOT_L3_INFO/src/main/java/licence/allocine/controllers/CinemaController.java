package licence.allocine.controllers;

import licence.allocine.entities.Cinema;
import licence.allocine.entities.Film;
import licence.allocine.services.CinemaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CinemaController
{
    @Autowired
    private CinemaService cinemaService;

    @GetMapping("/listecinemas")
    public String listCinemas(Model model) {
        model.addAttribute("cinemas", cinemaService.findAll());
        return "pagecinemas";
    }

    @GetMapping("/cinemas/{codeCine}/films")
    @ResponseBody
    public List<Film> getFilmsByCinema(@PathVariable("codeCine") String codeCine) {
        Cinema cinema = cinemaService.findById(codeCine);
            return cinema.getFilms().stream().toList();
    }
}
