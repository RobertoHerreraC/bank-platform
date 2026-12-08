package pe.training.bank.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Month;
import java.util.Currency;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class PaymentOrderTest {

    @Test
    void shouldCreateValidPaymentOrder(){

        BigDecimal amount = new BigDecimal("100.00");
        Currency currency = Currency.getInstance("PEN");
        UUID uuid = UUID.randomUUID();

        Money money = new Money(amount, currency);
        PaymentOrder paymentOrder = new PaymentOrder(uuid, money);

        assertAll(
                () -> assertEquals(uuid, paymentOrder.id()),
                () -> assertEquals(amount, paymentOrder.total().amount()),
                () -> assertEquals(currency, paymentOrder.total().currency())
        );
    }

    @Test
    void shouldThrowExceptionWhenIDIsNull(){

        BigDecimal amount = new BigDecimal("100.00");
        Currency currency = Currency.getInstance("PEN");

        Money money = new Money(amount, currency);
        NullPointerException exception = assertThrows( NullPointerException.class, ()->
                new PaymentOrder(null, money)
                );

        assertEquals("id no puede ser nulo", exception.getMessage());

    }

    @Test
    void shouldThrowExceptionWhenMoneyIsNull(){
        UUID uuid = UUID.randomUUID();

        NullPointerException exception = assertThrows(NullPointerException.class, () ->
                    new PaymentOrder(uuid, null)
                );

        assertEquals("total no puede ser nulo", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenAmountIsZero(){

        BigDecimal amount = new BigDecimal("0.00");
        Currency currency = Currency.getInstance("PEN");
        UUID uuid = UUID.randomUUID();

        Money money = new Money(amount,currency);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,()->
                    new PaymentOrder(uuid,money)
                );

        assertEquals("el monto total debe ser positivo",exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenCurrencyIsUSD(){

        BigDecimal amount = new BigDecimal("100.0");
        Currency currency = Currency.getInstance("USD");
        UUID uuid = UUID.randomUUID();

        Money money = new Money(amount, currency);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, ()->
                    new PaymentOrder(uuid, money)
                );

        assertEquals("currency debe ser PEN", exception.getMessage());


    }

}