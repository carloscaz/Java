public class Ejercicio3 {
    public static void main(String args[]) {
        int a = 3, b = 2;

        System.out.println("Valor de A: " + a);
        System.out.println("VAlor de B: " + b);

        int temp;
        temp = a;
        a = b;
        b = temp;

        System.out.println("Valor de A: " + a);
        System.out.println("Valor de B: " + b);
    }
}
