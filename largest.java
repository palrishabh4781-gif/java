
import java.util.Scanner;

public class largest {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number");
        int size=sc.nextInt();
// defining the array size one by one
        int [] arr= new int[size];
        for (int i = 0; i < size; i++) {

            arr[i]=sc.nextInt();
            
        }

        int large = arr[0];
        for(int i=0;i<arr.length;i++){
        
        if(arr[i]>large){
            large=arr[i];

        }
    }
       
     System.err.println("laggest value is "+ large);
     
        
    }
}


