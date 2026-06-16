import  java.util.*;
public class sumarray {
    
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number");
        int size=sc.nextInt();

// defining the array size one by one
        int [] arr= new int[size];
        int sum=0;
        for (int i = 0; i < size; i++) {

            arr[i]=sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            sum=sum+arr[i];
            
        }
        System.out.println("Sum of array" +  sum);
    }
    
}
