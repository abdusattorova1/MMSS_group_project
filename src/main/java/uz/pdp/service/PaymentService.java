package uz.pdp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import uz.pdp.dto.request.PaymentRequest;
import uz.pdp.dto.response.DebtResponse;
import uz.pdp.dto.response.PaymentResponse;
import uz.pdp.enums.PaymentStatus;

import java.time.LocalDate;
import java.util.List;

public interface PaymentService {

    PaymentResponse createPayment(PaymentRequest request);

    List<PaymentResponse> getByStudent(Long studentId);

    DebtResponse calculateDebt(Long studentId);

    List<DebtResponse> getDebtors();

    Page<PaymentResponse> getAllPayments(Long studentId, Long groupId, PaymentStatus status,
                                         LocalDate from, LocalDate to, Pageable pageable);
}
