package com.dailycodebuffer.PaymentService.model;

import lombok.*;
import org.springframework.data.repository.NoRepositoryBean;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentRequest {

    private long orderId;
    private long amount;
    private String referenceNumber;
    private paymentMode paymentMode;


}
