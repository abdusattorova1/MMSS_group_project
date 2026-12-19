package uz.pdp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.response.ApiResponse;
import org.springframework.data.domain.Pageable;
import uz.pdp.dto.request.UserRequest;
import uz.pdp.dto.response.PageResponse;
import uz.pdp.dto.response.UserResponse;
import uz.pdp.enums.RoleName;
import uz.pdp.enums.UserStatus;
import uz.pdp.service.UserService;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "Users")
public class UserController {

    private final UserService userService;

    @Operation(summary = "Foydalanuvchilar: sahifalash, filter (role, q, enabled) (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ApiResponse<PageResponse<UserResponse>> getAll(
            @RequestParam(required = false) RoleName role,
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Boolean enabled,
            Pageable pageable) {
        return ApiResponse.success(PageResponse.of(userService.getAllUsers(role, q, enabled, pageable)));
    }

    @Operation(summary = "Joriy foydalanuvchi profili")
    @GetMapping("/me")
    public ApiResponse<UserResponse> me() {
        return ApiResponse.success(userService.getCurrentUser());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ApiResponse<UserResponse> getById(@PathVariable Long id) {
        return ApiResponse.success(userService.getUserById(id));
    }

    @Operation(summary = "TEACHER/ADMIN/STUDENT yaratish (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<UserResponse> create(@Valid @RequestBody UserRequest request) {
        return ApiResponse.success("User created", userService.createUser(request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ApiResponse<UserResponse> update(@PathVariable Long id, @Valid @RequestBody UserRequest request) {
        return ApiResponse.success("User updated", userService.updateUser(id, request));
    }

    @Operation(summary = "Foydalanuvchini bloklash/faollashtirish (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}/status")
    public ApiResponse<UserResponse> status(@PathVariable Long id, @RequestParam UserStatus status) {
        return ApiResponse.success(userService.changeStatus(id, status));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
