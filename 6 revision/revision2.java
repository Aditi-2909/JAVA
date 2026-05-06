//Q.write a function to print the sum of all odd number 1 to n.

import java.util.Scanner;

public class revision2 { 
    public static int calculateSumOfOdd(int n) {
        int sum =0;
        for(int i= 1 ;i <= n;i++){
            if(i % 2 != 0){
               sum  += i;
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = calculateSumOfOdd(n);
        System.out.println(sum);
        sc.close();
    
}
    
}
