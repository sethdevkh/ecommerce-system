package co.istad.chanchhaya.ecommerce.payment.domain.dto;



import com.sethdevkh.ecommerce.system.domain.valueobject.PaymentStatus;

import java.util.UUID;

public record CreatePaymentResult(
        UUID paymentId,
        PaymentStatus paymentStatus
) {
}
