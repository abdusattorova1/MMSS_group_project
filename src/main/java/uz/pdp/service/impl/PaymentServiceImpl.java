package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.entity.Payment;
import uz.pdp.repository.PaymentRepository;
import uz.pdp.service.PaymentService;

@Service
public class PaymentServiceImpl
        extends AbstractCrudService<Payment>
        implements PaymentService {

    public PaymentServiceImpl(PaymentRepository repository) {
        super(repository);
    }
}