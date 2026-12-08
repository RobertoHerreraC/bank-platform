package pe.training.bank;

import pe.training.bank.domain.Money;
import pe.training.bank.domain.PaymentOrder;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Money money = new Money(
                new BigDecimal("100.255"),
                Currency.getInstance("PEN")
        );

        PaymentOrder order = new PaymentOrder(
                UUID.randomUUID(),
                new Money(
                        new BigDecimal("-150.50"),
                        Currency.getInstance("PEN")
                )
        );

        System.out.println(money);
        System.out.println(order);

    }
}
