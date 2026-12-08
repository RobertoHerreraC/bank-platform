package pe.training.bank.domain;

import java.util.Objects;
import java.util.UUID;

public record PaymentOrder(
        UUID id,
        Money total
) {
    public PaymentOrder{
        Objects.requireNonNull(id, "id no puede ser nulo");
        Objects.requireNonNull(total, "total no puede ser nulo");

    }
}
