import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {
    @Test
    public void testPotenciaExito() {
        Calculadora calc = new Calculadora();
        assertEquals(8, calc.potencia(2, 3));
    }
}