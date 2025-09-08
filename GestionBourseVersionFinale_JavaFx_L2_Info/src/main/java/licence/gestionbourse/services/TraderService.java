package licence.gestionbourse.services;

import licence.gestionbourse.entities.Trader;
import licence.gestionbourse.repositories.TraderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TraderService
{
    @Autowired
    private TraderRepository traderRepository;

    public List<Trader> findAll()
    {
        return traderRepository.findAll();
    }

    public Optional<Trader> findById(Integer id)
    {
        return traderRepository.findById(id);
    }
}
