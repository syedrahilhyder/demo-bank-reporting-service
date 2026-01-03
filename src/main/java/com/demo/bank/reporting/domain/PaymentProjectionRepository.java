package com.demo.bank.reporting.domain;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface PaymentProjectionRepository
    extends MongoRepository<PaymentProjection, String> {}
