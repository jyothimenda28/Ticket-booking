package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Ticket;
import com.example.repository.TicketRepository;

@Service
public class TicketServiceImp implements TicketService {

    @Autowired
    private TicketRepository repository;

    @Override
    public Ticket saveTicket(Ticket ticket) {
        return repository.save(ticket);
    }

    @Override
    public List<Ticket> getAllTickets() {
        return repository.findAll();
    }

    @Override
    public Ticket getTicket(Long id) {
        Optional<Ticket> ticket = repository.findById(id);
        return ticket.orElse(null);
    }

    @Override
    public Ticket updateTicket(Ticket ticket) {
        if (repository.existsById(ticket.getId())) {
            return repository.save(ticket);
        }
        return null;
    }

    @Override
    public void deleteTicket(Long id) {
        repository.deleteById(id);
    }
}
