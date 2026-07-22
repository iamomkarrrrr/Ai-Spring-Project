package com.app.springai.ticketresolver.serviceimpl;

import com.app.springai.ticketresolver.reqdto.SimilarTicketReq;
import com.app.springai.ticketresolver.resdto.SimilarTicketResponse;
import com.app.springai.ticketresolver.service.RagService;

import java.util.List;

public class RagServiceImpl implements RagService {
    @Override
    public List<SimilarTicketResponse> searchSimilarTickets(SimilarTicketReq req) {
        return List.of();
    }

    @Override
    public List<SimilarTicketResponse> getSimilarTickets(String ticketId) {
        return List.of();
    }
}
