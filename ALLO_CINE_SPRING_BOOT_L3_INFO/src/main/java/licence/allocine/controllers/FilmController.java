package licence.allocine.controllers;

import licence.allocine.entities.Film;
import licence.allocine.services.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class FilmController
{
    @Autowired
    private FilmService filmService;

    @GetMapping("/film/{codeFilm}/{note}")
    public ResponseEntity<Void> getFilmsByCinema(@PathVariable("codeFilm") int codeFilm, @PathVariable("note") int note) {
        Film film = filmService.findById(codeFilm);
        filmService.saveAndFlush(film,note);
        return ResponseEntity.ok().build();
    }
}
