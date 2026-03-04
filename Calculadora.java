public class Calculadora {
    public int potencia(int base, int exponente) {
        if (exponente < 0) {
            throw new IllegalArgumentException("Exponente no válido");
        }
        
        long resultado = 1;
        for (int i = 0; i < exponente; i++) {
            resultado *= base;
            if (resultado > Integer.MAX_VALUE || resultado < Integer.MIN_VALUE) {
                throw new ArithmeticException("Desbordamiento de enteros (Overflow)");
            }
        }
        return (int) resultado;
    }
}