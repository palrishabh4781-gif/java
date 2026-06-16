import java.util.*;
// import javax.swing.plaf.synth.SynthMenuItemUI;
public class palendrome_array {
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        int size=Sc.nextInt();
        int [] a=new int[size];
        for(int i=0;i<a.length;i++){
             a[i]=Sc.nextInt();

        }
        for(int i=0;i<a.length;i++){
            int s=0;
            int c=a[i];
            while(c>0){
                int temp=c%10;
                s=s*10+temp;
                c=c/10;

            }
            if(a[i]==s){
            System.out.println("yes");
            }
            else{
                System.out.println("false");
            }
        }
    }
}

        
      

    

        
        
  
