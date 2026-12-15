package uz.pdp.controller;



import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.request.PaymentRequest;
import uz.pdp.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<?> createPayment(
            @RequestBody PaymentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentService.createPayment(request));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getStudentPayments(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(
                paymentService.getByStudent(studentId));
    }

    @GetMapping("/debt/{studentId}")
    public ResponseEntity<?> getStudentDebt(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(
                paymentService.calculateDebt(studentId));
    }

    @GetMapping
    public ResponseEntity<?> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }
}
