package co.istad.chanchhaya.ecommerce.payment.domain.ports.output.message;

import co.istad.chanchhaya.ecommerce.domain.event.publisher.DomainEventPublisher;
import co.istad.chanchhaya.ecommerce.payment.domain.event.PaymentCompletedEvent;

public interface PaymentCompletedMessagePublisher extends DomainEventPublisher<PaymentCompletedEvent> {
}
