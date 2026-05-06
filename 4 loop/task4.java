// Q. PRINT ALL ODD NUMBER TILL N

import java .util.Scanner;


public class task4 {public static void main(String[] args) {
    java.util.Scanner sc =  new Scanner (System.in);
    int n = sc .nextInt();

    for( int i = 1; i < n ; i+=2){
        System.out.println(i);
    }
     
    sc.close();

    }
}
    

