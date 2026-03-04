import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {
    @Test
    public void testPotenciaExito() {
        Calculadora calc = new Calculadora();
        assertEquals(8, calc.potencia(2, 3));
    }
}

@Test
    public void testPotenciaExponenteNegativo() {
        Calculadora calc = new Calculadora();
        assertThrows(IllegalArgumentException.class, () -> {
            calc.potencia(2, -1);
        });
    }

@Test
    public void testPotenciaOverflow() {
        Calculadora calc = new Calculadora();
        assertThrows(ArithmeticException.class, () -> {
            calc.potencia(10, 10); // 10^10 supera el límite de un int de 32 bits
        });
    }