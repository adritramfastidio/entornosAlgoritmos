public class Main {
    public static void main(String[] args) {
        System.out.println("---Ejercicio 1---");
        Hyperpar h1 = new Hyperpar(2468884);
        System.out.println("El primero es: " + h1.esHyperpar());
        Hyperpar h2 = new Hyperpar(2468584);
        System.out.println("El segundo es: " + h2.esHyperpar());

        System.out.println("---Ejercicio 2---");
        Anyo a1 = new Anyo(2024);
        System.out.println("Digitos repetidos: " + a1.digitosDiferentes());
        Anyo a2 = new Anyo(2019);
        System.out.println("Digitos repetidos: " + a2.digitosDiferentes());

        System.out.println("---Ejercicio 3---");
        DividirFactorial d1 = new DividirFactorial(5, 3);
        System.out.println("Su división es: " + d1.dividir());
    }
}