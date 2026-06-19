package br.com.nandoaltz.batchtesteimpl.repository;

import br.com.nandoaltz.batchtesteimpl.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}