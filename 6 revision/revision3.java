//Q.write a function which takes in 2 numbers and return the greater of those two.

import java.util.Scanner;


public class revision3 {
    public static int CalculateGreater(int a,int b) {
        if(a > b){
            return a;
        }else{
             return b;
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         
        int a = sc.nextInt();
        int b = sc.nextInt();
        int greater=CalculateGreater(a,b);

        System.out.println(greater);

        sc.close();
        
    }
    
}
