//q.average 4 number

import java.util.Scanner;

public class exam5 {
    public static int calculateAverage(int a,int b,int c,int d) {
        int average= (a + b + c + d)/ 4;
        return average;

        
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int average =calculateAverage(a, b, c, d);
        System.out.println(average);
        sc.close();

             }
    
}
