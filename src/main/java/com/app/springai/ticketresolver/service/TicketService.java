package com.app.springai.ticketresolver.service;

import com.app.springai.ticketresolver.resdto.TicketResponse;

import java.util.List;

public interface TicketService {

    TicketResponse createTicket();

    TicketResponse updateTicket();

    TicketResponse getTicketById();

    List<TicketResponse> getAllTickets();

    void deleteTicket();

    void bulkUpload();
}
