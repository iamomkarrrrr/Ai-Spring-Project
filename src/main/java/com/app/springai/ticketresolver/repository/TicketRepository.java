package com.app.springai.ticketresolver.repository;

import com.app.springai.ticketresolver.entity.Ticket;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TicketRepository extends MongoRepository<Ticket,String> {
}
