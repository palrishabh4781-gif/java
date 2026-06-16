import java.util.Scanner;

public class rotate_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int [] arr=new int[n];
        for (int i = 0; i < arr.length; i++) {

            arr[i]=sc.nextInt();
            
        }
         int target=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i-1]==arr[i]){
                arr[i-1]=target;
            }
        }
        System.out.println(target);

    }

    
}
