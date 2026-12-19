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
import org.springframework.format.annotation.DateTimeFormat;
import uz.pdp.dto.request.PaymentRequest;
import uz.pdp.dto.response.DebtResponse;
import uz.pdp.dto.response.PageResponse;
import uz.pdp.dto.response.PaymentResponse;
import uz.pdp.enums.PaymentStatus;
import uz.pdp.service.PaymentService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Tag(name = "Payments")
public class PaymentController {

    private final PaymentService paymentService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<PaymentResponse> create(@Valid @RequestBody PaymentRequest request) {
        return ApiResponse.success("Payment saved", paymentService.createPayment(request));
    }

    @Operation(summary = "To'lovlar: sahifalash, saralash, filter (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ApiResponse<PageResponse<PaymentResponse>> getAll(
            @RequestParam(required = false) Long studentId,
            @RequestParam(required = false) Long groupId,
            @RequestParam(required = false) PaymentStatus status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            Pageable pageable) {
        return ApiResponse.success(PageResponse.of(
                paymentService.getAllPayments(studentId, groupId, status, from, to, pageable)));
    }

    @Operation(summary = "O'quvchi to'lovlari (o'zi yoki ADMIN)")
    @GetMapping("/student/{studentId}")
    public ApiResponse<List<PaymentResponse>> byStudent(@PathVariable Long studentId) {
        return ApiResponse.success(paymentService.getByStudent(studentId));
    }

    @Operation(summary = "Qarzdorlik hisobi (o'zi yoki ADMIN)")
    @GetMapping("/debt/{studentId}")
    public ApiResponse<DebtResponse> debt(@PathVariable Long studentId) {
        return ApiResponse.success(paymentService.calculateDebt(studentId));
    }

    @Operation(summary = "Qarzdorlar ro'yxati (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/debtors")
    public ApiResponse<List<DebtResponse>> debtors() {
        return ApiResponse.success(paymentService.getDebtors());
    }
}
