//Q'write a function that takes in age as input and returns if the person is the alligible to vote or not.


import java .util.Scanner;
public class revision5 {
    public static String calculateEligiblevote(int age) {                
        if(age>=18){
            return "you are elligible to vote";                                                  
        }else{
            return "you are NOT elligible to vote";                                                   
        
        }
        
    }
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int age = sc .nextInt();
    String elligible= calculateEligiblevote(age);
    System.out.println(elligible);
    sc.close();
}
    
}