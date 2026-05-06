//Q. take a array of name as input from the user and print them of the screen



import java.util.Scanner;

public class array7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        //sc.nextLine();
        
        String name [] = new String[size];
        //System.out.println("enter your name:");
         
        
        for (int i = 0 ; i < name.length ; i ++){
            name[i] = sc.next();                          //string bole sc.next() hoyeche
         }

         for(int i = 0; i < name.length; i++){
            System.out.println(name[i]);
         }
         sc.close();
    }
    
}
