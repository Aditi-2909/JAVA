//tke an array of names as input from yhe user.search for agiven no X & print the index at which it occurs.

import java.util.Scanner;

public class practice3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        String names []= new String [size];

        for(int i =0; i < names.length; i++){
            names[i] = sc.next();
        }
        

        for(int i =0; i < names.length;i++){
           System.out.println(names[i]);

            }
            sc.close();
        }
        
    }

