import Math.Calculator;
import java.util.Scanner;

public class MyClass {

    public static void PrintText(String arg) {
        System.out.println(arg);
    }

    public static void PrintMenu() {
        System.out.println("Calculator Options:");
        System.out.println("1: Add");
        System.out.println("2: Substract");
        System.out.println("3: Multiply");
        System.out.println("4: Divide");
        System.out.println();
        System.out.println(": ");
    }

    public static void main(String args[]) {
        Calculator calc = new Calculator();
        PrintMenu();
        try (Scanner sc = new Scanner(System.in)) {
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println(calc.add(1, 2));
                    break;
                case 2:
                    System.out.println(calc.sub(1, 2));
                    break;
                case 3:
                    System.out.println(calc.mult(1, 2));
                    break;
                case 4:
                    System.out.println(calc.div(1, 2));
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }
    }
}