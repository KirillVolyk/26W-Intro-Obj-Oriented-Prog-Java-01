import java.util.Scanner;

public class MathOperationsWithUserInput {
    static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        //ask the user for 2 numbers
        //output the sum, diff, product, quotient

        System.out.println("Enter number 1: ");
        int n1 = input.nextInt();
        System.out.println("Enter number 2: ");
        int n2 = input.nextInt();
        System.out.println("Sum: " + (n1 + n2));
        //souf+tab => System.out.printf();
        //%d => whole numbers
        //%f => decimal numbers
        //%s => string values
        System.out.printf("Difference of %d and %d is %d", n1, n2, n1 - n2);
    }
}
