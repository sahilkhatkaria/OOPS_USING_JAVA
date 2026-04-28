import java.util.Scanner;

public class Experiment_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try
        {
            System.out.println("enter value of A :");
            int a = sc.nextInt();
            System.out.println("enter value of B :");
            int b = sc.nextInt();
            int c = a/b;
            System.out.println(c);
        }
        catch (ArithmeticException arr)
        {
            System.out.println("can't divide by zero");
        }

        finally
        {
            System.out.println("finally block executed");
        }
    }
}
