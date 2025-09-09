package licence.allocine.services;

import licence.allocine.entities.Film;
import licence.allocine.repositories.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FilmService
{
    @Autowired
    private FilmRepository filmRepository;

    public void saveAndFlush(Film film,int note)
    {
        film.setNbVotes(film.getNbVotes()+1);
        film.setTotalVotes(film.getTotalVotes()+note);
        filmRepository.saveAndFlush(film);
    }

    public Film findById(long id)
    {
        return filmRepository.findById(id).get();
    }
}
