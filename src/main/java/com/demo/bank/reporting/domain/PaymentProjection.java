package com.demo.bank.reporting.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "payment_projections")
public class PaymentProjection {

  @Id
  private String paymentId;

  private String customerId;
  private long amountMinor;
  private String currency;
  private String status;

  public PaymentProjection() {}

  public PaymentProjection(String paymentId, String customerId,
                           long amountMinor, String currency, String status) {
    this.paymentId = paymentId;
    this.customerId = customerId;
    this.amountMinor = amountMinor;
    this.currency = currency;
    this.status = status;
  }

  public void updateStatus(String status) {
    this.status = status;
  }
}
