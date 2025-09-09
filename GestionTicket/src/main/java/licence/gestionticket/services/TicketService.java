package licence.gestionticket.services;

import licence.gestionticket.entities.Ticket;
import licence.gestionticket.repositories.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketService
{
    @Autowired
    private TicketRepository ticketRepository;

    public List<Ticket> findAll()
    {
        return ticketRepository.findAll();
    }

    public Optional<Ticket> findById(int id)
    {
        return ticketRepository.findById(id);
    }

    public void save(Ticket ticket)
    {
        ticketRepository.saveAndFlush(ticket);
    }
}
