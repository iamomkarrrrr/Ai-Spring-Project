package com.app.springai.ticketresolver.service;


import com.app.springai.ticketresolver.resdto.FeedbackResponse;

import java.util.List;

public interface FeedbackService {

    void saveFeedback();

    List<FeedbackResponse> getFedback();
}
