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

        if (amount.signum()<0) throw new IllegalArgumentException("amount no debe ser negativo");

        try{
            amount = amount.setScale(2, RoundingMode.UNNECESSARY);
        }catch (ArithmeticException a){
            throw new IllegalArgumentException("El importe debe poder representarse con dos decimales sin redondeo",a);
        }

    }
}
