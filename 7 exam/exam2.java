//voter

import java .util.Scanner;

public class exam2 {
    public static String calculateVoter(int age) {
        if (age >= 18){
            return " you are eligible to vote";
        }else{
            return "you are NOT eligible to vote";
        }
        
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System .in);
        int age = sc.nextInt();
        String eligible=calculateVoter(age);
        System.out.println(eligible);
        sc.close();
    }
    
}
