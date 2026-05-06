//Q. akta array r moddhe X koto no index e ache bar koro

import java.util.Scanner;

public class practice2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int number[]= new int[size];

        for(int i = 0; i < number.length;i++){
            number[i] = sc.nextInt();
        }
        System.out.println("the value of X");
        int x = sc.nextInt();
        for(int i = 0;i< number.length;i++){
            if(x == number[i]){
                System.out.println("x is found at index:" + i);

            }

        }
           sc.close();
    }
}
