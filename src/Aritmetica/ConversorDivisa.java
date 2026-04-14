package Aritmetica;

/**
 * Clase que representa un conversor de divisas.
 *
 * <p>Incluye métodos para convertir el valor de una cantidad determinada de una moneda al de otra entre Doares, Euros y Yenes.</p>
 *
 * @author Walter
 * @version 1.0
 * @since 2026
 */

public class ConversorDivisa {
    
    private static final double EUR_TO_USD = 1.10;
    private static final double EUR_TO_JPY = 160.0;

    // --- De Euros a otras divisas ---
    /**
     * @param euros cantidad inicial
     * @return valor recibido en dolares
     */
    public double eurosADolares(double euros) {
        return euros * EUR_TO_USD;
    }

    /**
     * @param euros cantidad inicial
     * @return valor recibido en yenes
     */
    public double eurosAYenes(double euros) {
        return euros * EUR_TO_JPY;
    }

    // --- De Dólares a otras divisas ---
    /**
     * @param dolares como cantidad inicial
     * @return valor recibido en euros
     */
    public double dolaresAEuros(double dolares) {
        return dolares / EUR_TO_USD;
    }

    /**
     * @param dolares como cantidad inicial
     * @return valor recibido en yenes
     */
    public double dolaresAYenes(double dolares) {
        return dolaresAEuros(dolares) * EUR_TO_JPY;
    }

    // --- De Yenes a otras divisas ---
    /**
     * @param yenes como cantidad inicial
     * @return valor recibido en euros
     */
    public double yenesAEuros(double yenes) {
        return yenes / EUR_TO_JPY;
    }

    /**
     * @param yenes como cantidad inicial
     * @return valor recibido en dolares
     */
    public double yenesADolares(double yenes) {
        return yenesAEuros(yenes) * EUR_TO_USD;
    }
}