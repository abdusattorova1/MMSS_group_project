package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.dto.response.UserResponse;
import uz.pdp.entity.Role;
import uz.pdp.entity.User;

import java.util.Set;
import java.util.TreeSet;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        Set<String> roles = new TreeSet<>();
        for (Role role : user.getRoles()) {
            roles.add(role.getName().name());
        }
        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .username(user.getUsername())
                .phoneNumber(user.getPhoneNumber())
                .roles(roles)
                .enabled(user.isEnabled())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
