package uz.pdp.dto.response;

import lombok.*;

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

    private Double price;

    private Integer durationInMonths;

    private boolean active;

    private LocalDateTime createdAt;
}

