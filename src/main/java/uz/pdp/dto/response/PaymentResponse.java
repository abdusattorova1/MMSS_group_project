package uz.pdp.dto.response;


import lombok.*;

import java.time.LocalDateTime;

import uz.pdp.enums.PaymentStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponse {

    private Long id;

    private Long studentId;

    private String studentName;

    private Long groupId;

    private String groupName;

    private Double amount;

    private LocalDateTime paymentDate;

    private PaymentStatus status;

    private String description;
}
