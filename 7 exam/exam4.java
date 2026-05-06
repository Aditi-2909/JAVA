//Q.circumference of circle which has radius r

import java.util.Scanner;

public class exam4 {
    public static double calculateCircumference(double r) {
        double circumference =2 * Math .PI* r;
        return circumference;
        
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        double r = sc.nextDouble();
        double circumference =calculateCircumference(r);
        System.out.println(circumference);
        sc.close();
    }
    
}
