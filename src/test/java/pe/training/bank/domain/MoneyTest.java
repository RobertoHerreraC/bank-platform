package pe.training.bank.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {

    @Test
    void shouldCreateValidMoney(){

        BigDecimal amount = new BigDecimal("100.00");
        Currency currency = Currency.getInstance("PEN");

        Money money = new Money(amount, currency);

        assertEquals(amount, money.amount());
        assertEquals(currency, money.currency());

    }

    @Test
    void shouldRejectNullAmount(){

        assertThrows(NullPointerException.class, () ->new Money(null, Currency.getInstance("PEN")));

    }

    @Test
    void shouldRejectNullCurrency(){

        assertThrows(NullPointerException.class, () ->new Money(new BigDecimal("100"), null));

    }

    @ParameterizedTest
    @ValueSource( strings = {"-0.01", "-1.00", "-100.00", "-99999.99" })
    void shouldRejectNegativeAmount(String amounts){

        BigDecimal amount = new BigDecimal(amounts);
        Currency currency = Currency.getInstance("PEN");

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                ()-> new Money(amount, currency));

        assertEquals("amount no debe ser negativo", exception.getMessage());
    }

    @Test
    void shouldAcceptAmountEqualZero(){

        BigDecimal amountZero = new BigDecimal("0.00");
        BigDecimal amount = new BigDecimal("0");
        Currency currency = Currency.getInstance("PEN");

        Money money = new Money(amount, currency);

        assertEquals(amountZero, money.amount());
    }

    @Test
    void shouldNormalizeAmountZeroDecimalPlacesToTwo(){
        BigDecimal amountZero = new BigDecimal("15.00");
        BigDecimal amount = new BigDecimal("15");
        Currency currency = Currency.getInstance("PEN");

        Money money = new Money(amount, currency);

        assertEquals(amountZero, money.amount());
    }

    @Test
    void shouldNormalizeAmountOneDecimalPlacesToTwo(){
        var amountZero = new BigDecimal("100.00");
        BigDecimal amount = new BigDecimal("100.0");
        Currency currency = Currency.getInstance("PEN");

        Money money = new Money(amount, currency);

        assertEquals(amountZero, money.amount());
    }

    @Test
    void shouldAcceptThreeDecimalPlacesWhenLastOneIsZero(){
        BigDecimal amountZero = new BigDecimal("100.25");
        BigDecimal amount = new BigDecimal("100.250");
        Currency currency = Currency.getInstance("PEN");

        Money money = new Money(amount, currency);

        assertEquals(amountZero, money.amount());
    }

    @Test
    void shouldThrowExceptionWhenAnImportRequiresRounding(){

        BigDecimal amount = new BigDecimal("100.255");
        Currency currency = Currency.getInstance("PEN");

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, ()-> new Money(amount, currency));

        assertEquals("El importe debe poder representarse con dos decimales sin redondeo",exception.getMessage());
    }

    @Test
    void shouldBeEqualAfterAmountNormalization(){
        Currency currency = Currency.getInstance("PEN");

        Money first = new Money(
                new BigDecimal("100.0"),currency
        );

        Money second = new Money(
                new BigDecimal("100.00"),currency
        );

        assertEquals(first, second);
    }
}