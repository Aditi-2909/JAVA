
//calculate poewr of x to the power n

import java.util.Scanner;



public class exam1 {
    public static int calculatePower(int x,int n) {
        int power = (int) Math.pow (x,n);
        return power;
    
}
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();
        int power = calculatePower(x, n);
        System.out.println(power);
        sc.close();
        
    }
    
}
