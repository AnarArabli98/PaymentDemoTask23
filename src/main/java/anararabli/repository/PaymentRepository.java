package anararabli.repository;

import anararabli.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long> {
    Payment save(Payment payment);
    List<Payment> findAll();
    List<Payment> findByUserId(Long id);
    Optional<Payment> findById(Long paymentId);
}
