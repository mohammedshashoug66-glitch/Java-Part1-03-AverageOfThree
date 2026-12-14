import java.util.Scanner;
public class AverageOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three integers: ");
        int a = input.nextInt(), b = input.nextInt(), c = input.nextInt();
        System.out.println("Average: " + ((a + b + c) / 3.0));
        input.close();
    }
}
