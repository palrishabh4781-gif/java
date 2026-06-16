import  java.util.*;
public class palindrome_string {
    public static void main(String[] args) {
        Scanner Sc= new Scanner(System.in);
        String S=Sc.nextLine();
        S=S.toLowerCase();
        String rev="";
        for(int i=S.length()-1;i>=0;i--){
           rev=rev+S.charAt(i);

        }
        if(S.equals(rev)){
            System.out.println("Yes");
        }   
        else{
            System.out.println("No");
        }
    }
  
    
}
