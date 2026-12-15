package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.edutrack.entity.Payment;

@Component
public class PaymentMapper {

    public Payment toEntity(Payment entity) {
        return entity;
    }

    public Payment toModel(Payment entity) {
        return entity;
    }
}
