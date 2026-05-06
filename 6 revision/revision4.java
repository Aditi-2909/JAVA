//Q.write a function that takes in the radius as input and return the circumference of acircle

import java.util.Scanner;

public class revision4 {
    public static double calculateCircumference(double r) {

double circumference = 2 * Math .PI *r;
return circumference;
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r =sc.nextDouble();
        double circumference=calculateCircumference(r);
        System.out.println(circumference);
        sc.close();
        
        
    }
    
}
