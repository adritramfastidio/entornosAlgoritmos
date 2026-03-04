public class DividirFactorial {
    private int numerador;
    private int denominador;

    /**
     * Constructor de la clase DividirFactorial.
     * @param numerador número que será el numerador
     * @param denominador número que será el denominador
     */
    public DividirFactorial(int numerador, int denominador) {
        this.numerador = numerador;
        this.denominador = denominador;
    }

    /**
     * Calcula la división entre los factoriales de los dos números.
     * Si ambos números son iguales, el resultado es 1.
     * Si numerador > denominador, calcula numerador! / denominador!
     * Si denominador > numerador, calcula denominador! / numerador!
     * @return resultado de la división de los factoriales
     */
    public long dividir() {
        if (this.numerador == this.denominador) {
            return 1;
        }
        if (this.numerador > this.denominador) {
            long chivato = this.numerador-this.denominador;
            long result = 1;
            for (int i = this.numerador; i > (chivato+1); i--) {
                result *= i;
            }
            return result;
        } else {
            long chivato = this.denominador-this.numerador;
            long result = 1;
            for (int i = this.denominador; i > (chivato+1); i--) {
                result *= i;
            }
            return result;
        }
    }

}
