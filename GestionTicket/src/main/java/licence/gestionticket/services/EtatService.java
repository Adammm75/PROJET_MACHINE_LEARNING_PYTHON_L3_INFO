package licence.gestionticket.services;

import licence.gestionticket.entities.Etat;
import licence.gestionticket.repositories.EtatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EtatService
{
    @Autowired
    private EtatRepository etatRepository;

    public List<Etat> findAll()
    {
        return etatRepository.findAll();
    }

    public Optional<Etat> findById(int id)
    {
        System.out.println("id état = " +id);
        Optional<Etat> etat = etatRepository.findById((int)id);
        return etat;
    }
}
