import Math.Calculator;

public class MyClass {

    public static void PrintText(String arg) {
        System.out.println(arg);
    }

    public static void main(String args[]) {
        Calculator calc = new Calculator();
        System.out.println("Result 2 + 3: " + calc.add(2, 3));
        if (args.length != 0) {
            PrintText(args[0]);
        }

        else {
            PrintText("No args provided");
        }
    }
}