import java.util.*;
public class createarray {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int Size=sc.nextInt();
        int[] arr= new int[Size];
        for(int i=0;i<Size;i++){
            System.out.print("Enetr the number");
            arr[i]=sc.nextInt();

        }
        for (int i =0; i < Size; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.print("insert the number ");
        int indexvalue=sc.nextInt();
        System.out.print("Enter insert the number");
        int value=sc.nextInt();
        for(int i=arr.length-1;i>indexvalue;i--)
        {

        
        arr[i]=arr[i-1];
     }
     arr[indexvalue ]=value;
     for(int i=0;i<Size;i++){
        System.out.print(arr[i]+" ");
     }
    }
}

