package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.edutrack.entity.Payment;

public interface PaymentRepository
        extends JpaRepository<Payment, Long> {
}
