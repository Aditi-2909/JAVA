//update bit operation .
//Q . update yhe 2 nd bit(1 position)of a number n to 1.

import java.util.Scanner;

public class bit4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int operation= sc.nextInt();
       int n = 5;
       int position= 1;
       
       int bitMask = 1 << position;
       if(operation== 1){
        //set operation
        int newNumber = bitMask| n;
        System.out.println(newNumber);
       }else{
        int newBitMask = ~(bitMask);
        int newNumber = newBitMask & n;
        System.out.println(newNumber);
       }
       sc.close();
    }
    
}
