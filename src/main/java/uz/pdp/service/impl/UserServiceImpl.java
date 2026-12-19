package uz.pdp.service.impl;

import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.dto.request.UserRequest;
import uz.pdp.dto.response.UserResponse;
import uz.pdp.entity.Role;
import uz.pdp.entity.User;
import uz.pdp.enums.RoleName;
import uz.pdp.enums.UserStatus;
import uz.pdp.exception.BadRequestException;
import uz.pdp.exception.ResourceAlreadyExistsException;
import uz.pdp.exception.ResourceNotFoundException;
import uz.pdp.mapper.UserMapper;
import uz.pdp.repository.RoleRepository;
import uz.pdp.repository.UserRepository;
import uz.pdp.security.AccessGuard;
import uz.pdp.service.UserService;
import uz.pdp.util.QueryUtils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AccessGuard accessGuard;

    @Override
    @Transactional(readOnly = true)
    public Page<UserResponse> getAllUsers(RoleName role, String q, Boolean enabled, Pageable pageable) {
        Specification<User> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (role != null) {
                predicates.add(cb.equal(root.join("roles", JoinType.INNER).get("name"), role));
            }
            if (QueryUtils.hasText(q)) {
                String pattern = QueryUtils.contains(q);
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("fullName")), pattern, '\\'),
                        cb.like(cb.lower(root.get("username")), pattern, '\\'),
                        cb.like(cb.lower(cb.coalesce(root.<String>get("phoneNumber"), "")), pattern, '\\')));
            }
            if (enabled != null) {
                predicates.add(cb.equal(root.get("enabled"), enabled));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
        return userRepository.findAll(spec, pageable).map(userMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getCurrentUser() {
        return userMapper.toResponse(find(accessGuard.currentUser().getId()));
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        return userMapper.toResponse(find(id));
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new BadRequestException("Password is required");
        }
        String username = request.getUsername().trim();
        if (userRepository.existsByUsername(username)) {
            throw new ResourceAlreadyExistsException("Username already exists: " + username);
        }

        User user = User.builder()
                .fullName(request.getFullName().trim())
                .username(username)
                .phoneNumber(request.getPhoneNumber())
                .password(passwordEncoder.encode(request.getPassword()))
                .enabled(true)
                .roles(roleSet(request.getRole()))
                .build();

        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User user = find(id);
        String username = request.getUsername().trim();

        if (!user.getUsername().equals(username) && userRepository.existsByUsername(username)) {
            throw new ResourceAlreadyExistsException("Username already exists: " + username);
        }

        boolean roleChanges = user.getRoles().stream().noneMatch(r -> r.getName() == request.getRole());
        if (roleChanges && accessGuard.hasRole(user, RoleName.ADMIN) && isLastActiveAdmin(user)) {
            throw new BadRequestException("The last active admin's role cannot be changed");
        }

        user.setFullName(request.getFullName().trim());
        user.setUsername(username);
        user.setPhoneNumber(request.getPhoneNumber());
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        if (roleChanges) {
            user.setRoles(roleSet(request.getRole()));
        }

        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse changeStatus(Long id, UserStatus status) {
        User user = find(id);
        boolean enable = status == UserStatus.ACTIVE;
        if (!enable) {
            guardDeactivation(user);
        }
        user.setEnabled(enable);
        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public void deleteUser(Long id) {
        User user = find(id);
        guardDeactivation(user);
        user.setEnabled(false);
        userRepository.save(user);
    }

    private void guardDeactivation(User user) {
        if (user.getId().equals(accessGuard.currentUser().getId())) {
            throw new BadRequestException("You cannot deactivate your own account");
        }
        if (accessGuard.hasRole(user, RoleName.ADMIN) && isLastActiveAdmin(user)) {
            throw new BadRequestException("The last active admin cannot be deactivated");
        }
    }

    private boolean isLastActiveAdmin(User admin) {
        if (!admin.isEnabled()) {
            return false;
        }
        return userRepository.findAll().stream()
                .filter(User::isEnabled)
                .filter(u -> accessGuard.hasRole(u, RoleName.ADMIN))
                .count() <= 1;
    }

    private Set<Role> roleSet(RoleName name) {
        Role role = roleRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + name));
        Set<Role> roles = new HashSet<>();
        roles.add(role);
        return roles;
    }

    private User find(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }
}
