// Q. PRINT THE TABLE OF A NUMBER BY USER INPUT



import java .util.Scanner;
public class task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
         
        for( int i = 1; i <= 10 ; i++){
            System.out.println(n*i);
        }
        sc.close();
    }
    
}
