//Q.take an array as input from the user .search for a given number X and print the index at which it occurs.

//LINEAR SEARCHING.....

import java.util.Scanner;

public class array5 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int size = sc.nextInt();
        int number []= new int[size];

        for ( int i = 0 ; i < number.length; i++)
        {
            number[i] = sc .nextInt();
        }
        System.out.println("the value of x:");
         int x = sc.nextInt();

        for(int i = 0 ; i < number.length; i++ ){
            if(x == number[i]){
                System.out.println("x is found at index:" + i);
            }
            sc.close();
        }


    }
}
