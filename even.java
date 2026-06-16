import java.util.Scanner;

public class even {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n1 = sc.nextInt(); 

        if (n1 % 2 == 0) {
            System.out.println("Even number");
        }else {
            System.out.println("Odd number");
        }

    }
}
    

