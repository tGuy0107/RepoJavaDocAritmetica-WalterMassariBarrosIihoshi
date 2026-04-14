package Aritmetica;


/**
 * Clase que representa una calculadora sencilla con operaciones básicas.
 *
 * <p>Incluye métodos para sumar, restar, multiplicar y dividir.</p>
 *
 * @author Walter
 * @version 1.0
 * @since 2026
 */

public class Calculadora {

    /**
     *
     * @param a primer sumando
     * @param b segundo sumando
     * @return la suma de a y b
     */
    public double sumar(double a, double b) {
        return a + b;
    }

    /**
     *
     * @param a minuendo
     * @param b sustraendo
     * @return la resta de a y b
     */
    public double restar(double a, double b) {
        return a - b;
    }

    /**
     *
     * @param a primer factor
     * @param b segundo factor
     * @return la multipliacion de a y b
     */
    public double multiplicar(double a, double b) {
        return a * b;
    }

    /**
     * @param a dividendo
     * @param b divisor
     * @return la division de a entre b
     * @throws IllegalArgumentException si b es igual a cero
    */
    public double dividir(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("No se puede dividir entre cero");
        }
        return a / b;
    }

    /**
     * Metodo obsoleto que suma tres números.
     *
     * @param a primer número
     * @param b segundo número
     * @param c tercer número
     * @return la suma de los tres números
     *
     * @deprecated Este metodo sera eliminado en futuras versiones.
     */
    public double sumarTres(double a, double b, double c) {
        return a + b + c;
    }



}