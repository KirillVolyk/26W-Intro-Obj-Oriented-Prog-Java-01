import java.io.Console;
import java.util.Scanner;
import java.util.logging.ConsoleHandler;

public class Main {
    // main + tab, psvm + tab

    public static void main(String[] args) {
        // sout
        System.out.println("HelloWorld(Print);");

        /* console doesn't work in ide environment
        Console console = System.console();
        System.out.println("Enter your name: ");
        String name = console.readLine();
        */

        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = input.nextLine();
        System.out.println("Hello " + name);
    }
}
