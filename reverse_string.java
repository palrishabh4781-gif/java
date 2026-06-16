 import java.util.*;
 public class reverse_string {
     public static void main(String[] args){
//     Scanner Sc=new Scanner(System.in);
//     String n=Sc.nextLine();
//     String rev="";
//     for(int i=n.length()-1;i>0;i--){
//         rev=rev+n.charAt(i);

//     }
//     System.out.println(rev);
    
// }
// }
 Scanner Sc=new Scanner(System.in);
 String n=Sc.nextLine();
 char  s[] =n.toCharArray();
 int start=0;

 int end=s.length-1;
 while(start<end){
    char temp=s[start];
    s[start]=s[end];
    s[end] = temp;
    start++;
    end--;

 }
  // System.out.print("[");
  System.out.println(s);
  


    }
}

