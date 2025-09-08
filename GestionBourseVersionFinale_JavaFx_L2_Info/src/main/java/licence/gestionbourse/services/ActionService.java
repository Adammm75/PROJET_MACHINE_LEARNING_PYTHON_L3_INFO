package licence.gestionbourse.services;

import licence.gestionbourse.entities.Action;
import licence.gestionbourse.repositories.ActionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActionService
{
    @Autowired
    private ActionRepository actionRepository;

    public Optional<Action> getActionByID(int id )
    {
        return actionRepository.findById(id);
    }

    public List<Action> getAllActionsNotOwn(int idTrader)
    {
        return actionRepository.getAllActionsNotOwn(idTrader);
    }
}
