package uz.pdp.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseResponse {

    private Long id;

    private String name;

    private String description;

    /** Oylik to'lov. */
    private BigDecimal price;

    private Integer durationInMonths;

    /** price * durationInMonths. */
    private BigDecimal totalPrice;

    private boolean active;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
