public class freq {
    public static void main(String[] args) {
        int [] arr={9,1,5,6,9,9,0,1,7,5,1,9};
        int[] freq=new int[10];
        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
            
        }
        for (int i = 0; i < 10; i++) {
            System.out.println(i+" "+freq[i]);
            
        }

        
    }
    
    
}
