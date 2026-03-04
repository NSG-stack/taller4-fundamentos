# Calculadora TDD - Operación Potenciación

Este proyecto implementa la operación de potenciación utilizando un enfoque estricto de Desarrollo Guiado por Pruebas (TDD).

## Casos de Prueba Diseñados
- **Casos de Éxito**: Se verificaron valores normales donde la operación funciona como se espera (ej. base 2, exponente 3 retorna 8).
- **Valores Prohibidos (Excepciones)**: Se incluyeron validaciones para evitar exponentes negativos, lanzando explícitamente una `IllegalArgumentException`.
- **Validaciones de Rangos Válidos**: Para prevenir errores de arquitectura (enteros de 32 bits), el sistema lanza una `ArithmeticException` de forma controlada si el cálculo supera `Integer.MAX_VALUE` o cae por debajo de `Integer.MIN_VALUE`, evitando devolver números truncados.