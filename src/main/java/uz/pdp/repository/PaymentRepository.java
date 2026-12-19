package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import uz.pdp.entity.Payment;
import uz.pdp.enums.PaymentStatus;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

public interface PaymentRepository
        extends JpaRepository<Payment, Long>, JpaSpecificationExecutor<Payment> {

    List<Payment> findByStudentIdOrderByPaymentDateDesc(Long studentId);

    /** Natija null bo'lishi mumkin (to'lov yo'q). */
    @Query("select sum(p.amount) from Payment p where p.status in :statuses")
    BigDecimal sumAmountByStatuses(@Param("statuses") Collection<PaymentStatus> statuses);

    /** Qatorlar: [studentId, groupId, summa]. */
    @Query("select p.student.id, p.group.id, sum(p.amount) from Payment p "
            + "where p.status in :statuses group by p.student.id, p.group.id")
    List<Object[]> sumAmountGroupedByStudentAndGroup(
            @Param("statuses") Collection<PaymentStatus> statuses);
}
