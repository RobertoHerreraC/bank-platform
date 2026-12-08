package pe.training.bank.domain;

import java.util.Currency;
import java.util.Objects;
import java.util.UUID;

public record PaymentOrder(
        UUID id,
        Money total
) {
    public PaymentOrder{
        Objects.requireNonNull(id, "id no puede ser nulo");
        Objects.requireNonNull(total, "total no puede ser nulo");

        if( total.amount().signum()==0) throw new IllegalArgumentException("el monto total debe ser positivo");

        if ( !total.currency().equals(Currency.getInstance("PEN"))) throw new IllegalArgumentException("currency debe ser PEN");

    }
}
