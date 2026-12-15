package uz.pdp.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

import uz.pdp.enums.PaymentStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {

    @NotNull
    private Long studentId;

    @NotNull
    private Long groupId;

    @NotNull
    @Positive
    private Double amount;

    @NotNull
    private LocalDateTime paymentDate;

    @NotNull
    private PaymentStatus status;

    private String description;
}
