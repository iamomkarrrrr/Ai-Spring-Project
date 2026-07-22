package com.app.springai.ticketresolver.service;

import com.app.springai.ticketresolver.resdto.AnalysisResponse;

public interface AnalysisService {
    AnalysisResponse analysisIssue();

    AnalysisResponse regenerateAnalysis();
}

