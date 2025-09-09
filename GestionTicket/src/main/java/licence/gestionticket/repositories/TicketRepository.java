package licence.gestionticket.repositories;

import licence.gestionticket.entities.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Integer>
{
    @Override
    List<Ticket> findAll();

    @Override
    Optional<Ticket> findById(Integer integer);

    @Override
    <S extends Ticket> S saveAndFlush(S entity);
}
