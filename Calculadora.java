public class Calculadora {
    public int potencia(int base, int exponente) {
        if (exponente < 0) {
            throw new IllegalArgumentException("Exponente no válido");
        }
        return (int) Math.pow(base, exponente);
    }
}