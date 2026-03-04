public class Anyo {
    private long ano;

    /**
     * Constructor de la clase Anyo.
     * @param ano Año que se almacena.
     */
    public Anyo(long ano) {
        this.ano = ano;
    }

    /**
     * Calcula la cantidad de dígitos diferentes que tiene el año.
     * @return número de dígitos distintos que contiene el año.
     */
    public long digitosDiferentes() {
        String chivato = String.valueOf(ano);
        int contador = 0;
        for (int i = 0; i < chivato.length(); i++) {
            boolean repetido = false;
            for (int j = 0; j < i; j++) {
                if (chivato.charAt(i) == chivato.charAt(j)) {
                    repetido = true;
                }
            }
            if (!repetido) {
                contador++;
            }
        }
        return contador;
    }
}
