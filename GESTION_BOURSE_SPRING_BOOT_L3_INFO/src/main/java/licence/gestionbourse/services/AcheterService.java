package licence.gestionbourse.services;

import licence.gestionbourse.dto.ActionDto;
import licence.gestionbourse.entities.Acheter;
import licence.gestionbourse.repositories.AcheterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AcheterService
{
    @Autowired
    private AcheterRepository acheterRepository;

    public List<ActionDto> findActionsByIdTrader(int idTrader)
    {
        return acheterRepository.findActionsByNumTrader(idTrader);
    }
    public ActionDto getActionDtoById(int idAction,int idTrader)
    {
        return acheterRepository.findActionByNumTraderAndByNumAction(idAction, idTrader);
    }

    public Optional<Acheter> findById(int idTrader, int idAction)
    {
        return acheterRepository.findById(idTrader,idAction);
    }

    public void delete(Acheter acheter)
    {
        acheterRepository.delete(acheter);
    }

    public void update(Acheter acheter)
    {
        acheterRepository.saveAndFlush(acheter);
    }

    public void create(Acheter acheter)
    {
        acheterRepository.saveAndFlush(acheter);
    }
}
