package com.app.springai.ticketresolver.service;

import com.app.springai.ticketresolver.reqdto.SimilarTicketReq;
import com.app.springai.ticketresolver.resdto.SimilarTicketResponse;

import java.util.List;

public interface RagService {

    List<SimilarTicketResponse> searchSimilarTickets(SimilarTicketReq req);

    List<SimilarTicketResponse> getSimilarTickets(String ticketId);
}
