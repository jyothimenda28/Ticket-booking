package com.example.service;

import java.util.List;
import com.example.entity.Ticket;

public interface TicketService {

    Ticket saveTicket(Ticket ticket);

    List<Ticket> getAllTickets();

    Ticket getTicket(Long id);

    Ticket updateTicket(Ticket ticket);

    void deleteTicket(Long id);
}

