package licence.allocine.services;

import licence.allocine.entities.Cinema;
import licence.allocine.repositories.CinemaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CinemaService
{
    @Autowired
    private CinemaRepository cinemaRepository;

    public List<Cinema> findAll()
    {
        return cinemaRepository.findAll();
    }

    public Cinema findById(String codeCine)
    {
        return cinemaRepository.findById(codeCine).get();
    }
}
