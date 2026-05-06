//Q.make a function divition 2 numbers and return the devision


import java .util. Scanner;


public class task5 {
    public static int calculateDiv(int p,int q) {
        int div = p / q;
        return div; 
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p =sc .nextInt(); 
        int q =sc .nextInt();
        int div= calculateDiv(p,q);
        System.out.println(div);
        sc.close();
    }
}
