package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.entity.Payment;
import uz.pdp.edutrack.repository.PaymentRepository;
import uz.pdp.edutrack.service.PaymentService;

@Service
public class PaymentServiceImpl
        extends AbstractCrudService<Payment>
        implements PaymentService {

    public PaymentServiceImpl(PaymentRepository repository) {
        super(repository);
    }
}