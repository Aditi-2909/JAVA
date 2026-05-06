//Q. PRINT THE SUM OF 1 ST N NATURAL NUMBER


import java .util.Scanner;
public class task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int sum = 0;
        for(int i = 1; i <= n; i++){
            sum = sum +i;
            
        }
        System.out.println(sum);
        sc.close();
    }
    
}
