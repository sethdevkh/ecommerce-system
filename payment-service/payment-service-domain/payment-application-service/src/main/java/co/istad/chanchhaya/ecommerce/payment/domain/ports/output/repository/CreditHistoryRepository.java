package co.istad.chanchhaya.ecommerce.payment.domain.ports.output.repository;


import co.istad.chanchhaya.ecommerce.payment.domain.entity.CreditHistory;
import com.sethdevkh.ecommerce.system.domain.valueobject.CustomerId;

import java.util.List;
import java.util.Optional;

public interface CreditHistoryRepository {

    CreditHistory save(CreditHistory creditHistory);

    Optional<List<CreditHistory>> findByCustomerId(CustomerId customerId);
}
