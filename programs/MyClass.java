public class MyClass {
    public static void PrintText(String arg) {
        System.out.println(arg);
    }

    public static void main(String args[]) {
        if (args.length != 0) {
            PrintText(args[0]);
        }

        else {
            PrintText("No args provided");
        }
    }
}