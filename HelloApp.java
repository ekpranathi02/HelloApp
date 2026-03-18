public class HelloApp {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Using enhanced for loop
            for (String name : args) {
                System.out.println("Hello, " + name + "!");
            }
        }
    }
}