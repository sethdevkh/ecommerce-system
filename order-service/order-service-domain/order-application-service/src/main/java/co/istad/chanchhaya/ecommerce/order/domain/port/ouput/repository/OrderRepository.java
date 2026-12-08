package co.istad.chanchhaya.ecommerce.order.domain.port.ouput.repository;

import co.istad.chanchhaya.ecommerce.domain.valueobject.OrderId;
import co.istad.chanchhaya.ecommerce.order.domain.entity.Order;

import java.util.Optional;

public interface OrderRepository {

    Order saveOrder(Order order);

    Optional<Order> findById(OrderId orderId);
}
