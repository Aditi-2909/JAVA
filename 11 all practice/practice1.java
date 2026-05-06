// take an array and check the even number.

import java.util.Scanner;

public class practice1 {
    public static int calculateEvenNumber(int number []) {
        int even = 0;
        for(int i = 0; i< number.length; i++){
            if(number[i] %2 ==0){
             even++;


            }
            
        }
         return even;
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int number []=new int[size];
        for( int i = 0; i < size ; i++){
            number[i]= sc.nextInt();
        }
        int even =calculateEvenNumber(number);
        System.out.println(even);
        sc.close();
    }
    
}
