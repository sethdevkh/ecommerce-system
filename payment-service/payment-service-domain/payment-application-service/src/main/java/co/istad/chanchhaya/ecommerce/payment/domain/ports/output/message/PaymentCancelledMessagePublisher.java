package co.istad.chanchhaya.ecommerce.payment.domain.ports.output.message;

import co.istad.chanchhaya.ecommerce.domain.event.publisher.DomainEventPublisher;
import co.istad.chanchhaya.ecommerce.payment.domain.event.PaymentCancelledEvent;

public interface PaymentCancelledMessagePublisher extends DomainEventPublisher<PaymentCancelledEvent> {
}
