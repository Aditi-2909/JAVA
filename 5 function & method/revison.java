//Q. enter the 3 number from thee user & make a function print their avearage.



import java.util.Scanner;

public class revison {
    public static int calculateAvearage(int a, int b, int c) {
        //int sum = a +b + c;
        int avearage =(a +b +c) /3;
        return avearage;

        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System .in);
        int a = sc .nextInt();
        int b = sc .nextInt();
        int c = sc .nextInt();
        int avearage=calculateAvearage(a, b, c);
        System.out.println(avearage);

        sc.close();

        
    }
}
