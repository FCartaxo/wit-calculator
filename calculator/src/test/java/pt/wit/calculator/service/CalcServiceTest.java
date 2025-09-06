package pt.wit.calculator.service;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

import pt.wit.calculator.service.CalcService;

class CalcServiceTest {

    private final CalcService calcService = new CalcService();

    @Test
    void testSum() {
        assertEquals(new BigDecimal("3"), calcService.sum(new BigDecimal("1"), new BigDecimal("2")));
    }

    @Test
    void testSub() {
        assertEquals(new BigDecimal("2"), calcService.sub(new BigDecimal("5"), new BigDecimal("3")));
    }

    @Test
    void testMul() {
        assertEquals(new BigDecimal("6"), calcService.mul(new BigDecimal("2"), new BigDecimal("3")));
    }

    @Test
    void testDiv() {
        assertEquals(new BigDecimal("2"), calcService.div(new BigDecimal("6"), new BigDecimal("3")));
    }

    @Test
    void testDivByZero() {
        assertThrows(ArithmeticException.class, () -> calcService.div(new BigDecimal("1"), BigDecimal.ZERO));
    }
}
