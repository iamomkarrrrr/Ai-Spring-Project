package com.app.springai.ticketresolver.repository;

import com.app.springai.ticketresolver.entity.AnalysisHistory;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AnalysisHistoryRepository extends MongoRepository<AnalysisHistory, String> {
}
