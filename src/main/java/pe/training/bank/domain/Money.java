package pe.training.bank.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;


public record Money(
        BigDecimal amount,
        Currency currency
) {
    public Money{
        Objects.requireNonNull(amount, "amount no puede ser nulo");
        Objects.requireNonNull(currency, "currency no puede ser nulo");

        if (amount.signum()<0) throw new IllegalArgumentException("amount debe ser positivo");

        if ( !currency.equals(Currency.getInstance("PEN"))) throw new IllegalArgumentException("currency debe ser PEN");

        try{
            amount = amount.setScale(2, RoundingMode.UNNECESSARY);
        }catch (ArithmeticException a){
            throw new IllegalArgumentException("amount no puede tener mas de 2 decimales");
        }

    }
}
