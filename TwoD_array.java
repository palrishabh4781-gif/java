
// import java.util.Scanner;

// public class TwoD_array{
//     public static void main(String[] args) {
//         Scanner Sc=new Scanner(System.in);
//         System.err.println("Enter the bSize");
//         int bsize=Sc.nextInt();
//         System.err.println("Enter the sub Size");
//         int ssize=Sc.nextInt();
//         int [][] arr=new int[bsize][ssize];
//         for(int i=0;i<bsize;i++){
//             for(int j=0;j<ssize;j++){
//                 System.err.println("Enter value at"+i+""+j);
//                 arr[i][j]=Sc.nextInt();
//             }
//             for(int []a1:arr){
//             for (int a2 : a1) {
//             System.out.print(a2 + " ");

//         }
//         System.err.println();
//         }
//     }
// }
// }


import java.util.Scanner;

public class TwoD_array{
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.err.println("Enter the bSize");
        int bsize=Sc.nextInt();
        int [][] arr=new int[bsize][];
        for(int i=0;i<bsize;i++){
            System.err.println("Enetr the size of array");
            int ssize=Sc.nextInt();
            arr[i]=new int[ssize];
           
            }
            for(int i=0;i<bsize;i++){                                
                for(int j=0;j<arr[i].length;j++){
            System.out.println("Enter rhe value at");
            arr[i][j]=Sc.nextInt();
                }                           
              }
           
            for(int []a1:arr){
            for (int a2 : a1) {
            System.out.print(a2 + " ");

        }
        System.err.println();
        }
    }
}



