//Q. take age from user input and searching Y and print the index at which it occur

import java.util.Scanner;

public class array6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System. in);
        int size = sc.nextInt();
        int age [] = new int[size];

        for( int i = 0; i < age.length ; i++){
            age [i] = sc.nextInt();
        }
        System.out.println("the value of y");
        int y = sc.nextInt();

        for( int i = 0; i < age .length; i++){
            if(y ==age[i]){
                System.out.println("x is found at index:" + i);
                                    
            }
            sc.close();
        }
    }
}
