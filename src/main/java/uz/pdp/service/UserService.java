package uz.pdp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import uz.pdp.dto.request.UserRequest;
import uz.pdp.dto.response.UserResponse;
import uz.pdp.enums.RoleName;
import uz.pdp.enums.UserStatus;

public interface UserService {

    Page<UserResponse> getAllUsers(RoleName role, String q, Boolean enabled, Pageable pageable);

    UserResponse getCurrentUser();

    UserResponse getUserById(Long id);

    UserResponse createUser(UserRequest request);

    UserResponse updateUser(Long id, UserRequest request);

    UserResponse changeStatus(Long id, UserStatus status);

    /** Foydalanuvchini faolsizlantiradi (soft delete). */
    void deleteUser(Long id);
}
