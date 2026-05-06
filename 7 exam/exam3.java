//Q.greater between to number


import java .util.Scanner;
public class exam3 {
    public static int calculateGreater(int a,int b) {
        if (a > b){
            return a;
        }else{
            return b;
        }
        
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int a = sc.nextInt();
        int b =sc.nextInt();
        int greater =calculateGreater(a, b);
        System.out.println(greater);
        sc.close();
    }
}
