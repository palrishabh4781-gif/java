import java.util.Scanner;
public class count_occurrences {
    
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number");
        int size=sc.nextInt();
// defining the array size one by one
        int [] arr= new int[size];
        for (int i = 0; i < size; i++) {

            arr[i]=sc.nextInt();
        }
        int count = 0;
     int target=arr[0];
for (int i = 0; i < arr.length; i++) {
    if (arr[i] == target) {
        count++;
    }
}
System.out.println("Target value: " + target);
System.out.println(count);

            
            
        }
    }
    


