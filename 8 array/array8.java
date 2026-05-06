// Q. find the maxium & minimum value in an array of integer.

import java.util.Scanner;

public class array8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc .nextInt();
        int number[] = new int[size];

        for (int i = 0 ; i < number.length; i++){
            number[i] = sc .nextInt();
        }
        
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

    for(int i = 0 ; i < number.length; i++){
        if ( number[i] > max){
            max = number[i];
        }else{
            min = number[i];
        }
    }
    System.out.println("largest element is :" + max);
    System.out.println("smallest element is:"+ min);

    sc.close();
    }
    
}
