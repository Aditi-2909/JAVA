//Q.make a function substruction 2 numbers and return the substraction



import java .util.Scanner;
public class task4 { 
    public static int calculateSub(int a,int b) {
       int sub =a - b;
        return sub;
        
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int a =sc.nextInt();
        int b =sc.nextInt();
        int sub =calculateSub(a, b);

        System.out.println(sub);
        sc.close();
    }


    
}
