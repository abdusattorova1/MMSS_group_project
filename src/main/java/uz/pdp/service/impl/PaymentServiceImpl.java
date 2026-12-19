package uz.pdp.service.impl;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.dto.request.PaymentRequest;
import uz.pdp.dto.response.DebtResponse;
import uz.pdp.dto.response.PaymentResponse;
import uz.pdp.entity.Group;
import uz.pdp.entity.Payment;
import uz.pdp.entity.User;
import uz.pdp.enums.PaymentStatus;
import uz.pdp.exception.BadRequestException;
import uz.pdp.exception.ResourceNotFoundException;
import uz.pdp.mapper.PaymentMapper;
import uz.pdp.repository.EnrollmentRepository;
import uz.pdp.repository.GroupRepository;
import uz.pdp.repository.PaymentRepository;
import uz.pdp.repository.UserRepository;
import uz.pdp.security.AccessGuard;
import uz.pdp.service.DebtCalculator;
import uz.pdp.service.PaymentService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final PaymentMapper paymentMapper;
    private final DebtCalculator debtCalculator;
    private final AccessGuard accessGuard;

    @Override
    public PaymentResponse createPayment(PaymentRequest request) {
        User student = findStudent(request.getStudentId());
        Group group = groupRepository.findById(request.getGroupId())
                .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + request.getGroupId()));

        if (!enrollmentRepository.existsByStudentIdAndGroupIdAndActiveTrue(student.getId(), group.getId())) {
            throw new BadRequestException("Student is not enrolled in this group");
        }

        Payment payment = Payment.builder()
                .student(student)
                .group(group)
                .amount(request.getAmount())
                .paymentDate(request.getPaymentDate() != null ? request.getPaymentDate() : LocalDateTime.now())
                .status(request.getStatus())
                .description(request.getDescription())
                .build();

        return paymentMapper.toResponse(paymentRepository.save(payment));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentResponse> getByStudent(Long studentId) {
        accessGuard.requireSelfOrAdmin(studentId);
        return paymentRepository.findByStudentIdOrderByPaymentDateDesc(studentId)
                .stream().map(paymentMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DebtResponse calculateDebt(Long studentId) {
        accessGuard.requireSelfOrAdmin(studentId);
        return debtCalculator.forStudent(findStudent(studentId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DebtResponse> getDebtors() {
        return debtCalculator.debtors();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PaymentResponse> getAllPayments(Long studentId, Long groupId, PaymentStatus status,
                                                LocalDate from, LocalDate to, Pageable pageable) {
        if (from != null && to != null && from.isAfter(to)) {
            throw new BadRequestException("'from' must not be after 'to'");
        }

        Specification<Payment> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (studentId != null) {
                predicates.add(cb.equal(root.get("student").get("id"), studentId));
            }
            if (groupId != null) {
                predicates.add(cb.equal(root.get("group").get("id"), groupId));
            }
            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }
            if (from != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("paymentDate"), from.atStartOfDay()));
            }
            if (to != null) {
                predicates.add(cb.lessThan(root.get("paymentDate"), to.plusDays(1).atStartOfDay()));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return paymentRepository.findAll(spec, pageable).map(paymentMapper::toResponse);
    }

    private User findStudent(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + id));
    }
}
