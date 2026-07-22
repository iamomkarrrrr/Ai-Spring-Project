package com.app.springai.ticketresolver.repository;

import com.app.springai.ticketresolver.entity.FeedBack;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FeedbackRepository extends MongoRepository<FeedBack,String> {
}
