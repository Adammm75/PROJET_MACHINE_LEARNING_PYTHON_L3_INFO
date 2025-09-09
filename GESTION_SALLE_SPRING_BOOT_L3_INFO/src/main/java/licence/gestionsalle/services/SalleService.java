package licence.gestionsalle.services;

import licence.gestionsalle.entities.Salle;
import licence.gestionsalle.repositories.SalleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalleService
{
    @Autowired
    private SalleRepository salleRepository;

    public List<Salle> findAll()
    {
        return salleRepository.findAll();
    }
}
