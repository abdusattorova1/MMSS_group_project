package uz.pdp.dto.response;

    import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class UserResponse {

        private Long id;

        private String fullName;

        private String username;

        private String phoneNumber;

        private Set<String> roles;

        private boolean enabled;

        private LocalDateTime createdAt;
    }

