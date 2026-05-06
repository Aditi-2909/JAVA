//Q. take an array of a number as input and check if it is an array sorted in assending order


import java.util.Scanner;

public class array9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int number [] = new int[size];
        for( int i = 0 ; i < number.length; i++){
            number[i] = sc .nextInt();
        }
          boolean isascending = true;

     for (int i = 0 ; i < number.length -1; i++){
        if( number[i]> number[i+1]){
            isascending = false;
        }
    }
       if(isascending){
        System.out.println("the array is sorted in ascending order:");
       } else {
        System.out.println("the array is not sorted in ascending order");
       }
    
      sc.close();

    }
    
} 

