package com.demo.bank.reporting.application;

import com.demo.bank.events.*;
import com.demo.bank.reporting.domain.*;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ReportingListener {

  private final PaymentProjectionRepository repo;

  public ReportingListener(PaymentProjectionRepository repo) {
    this.repo = repo;
  }

  @KafkaListener(topics = EventTopics.PAYMENTS_EVENTS)
  public void onPaymentEvent(Object event) {

    if (event instanceof PaymentInitiatedEvent e) {
      repo.save(new PaymentProjection(
          e.paymentId(),
          e.customerId(),
          e.amountMinor(),
          e.currency(),
          "INITIATED"
      ));
    }

    if (event instanceof PaymentFinalizedEvent e) {
      repo.findById(e.paymentId()).ifPresent(p -> {
        p.updateStatus(e.finalStatus());
        repo.save(p);
      });
    }
  }
}
