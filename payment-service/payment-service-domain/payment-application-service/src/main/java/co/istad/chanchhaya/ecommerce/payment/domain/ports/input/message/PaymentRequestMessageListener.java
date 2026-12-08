package co.istad.chanchhaya.ecommerce.payment.domain.ports.input.message;

import co.istad.chanchhaya.ecommerce.payment.domain.dto.CreatePaymentCommand;

public interface PaymentRequestMessageListener {

    void completePayment(CreatePaymentCommand createPaymentCommand);

    void cancelPayment(CreatePaymentCommand cancelPaymentCommand);

}
