package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.dto.response.PaymentResponse;
import uz.pdp.entity.Payment;

@Component
public class PaymentMapper {

    public PaymentResponse toResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .studentId(payment.getStudent().getId())
                .studentName(payment.getStudent().getFullName())
                .groupId(payment.getGroup().getId())
                .groupName(payment.getGroup().getName())
                .amount(payment.getAmount())
                .paymentDate(payment.getPaymentDate())
                .status(payment.getStatus())
                .description(payment.getDescription())
                .build();
    }
}
