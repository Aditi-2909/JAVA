//Q.take an array input form the user & find the cumulative length of all there string
// ans - array ar total length ei cumulative length
import java.util.Scanner;

public class practice4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System .in);
        int size = sc.nextInt();
        String name [] = new String[size];

        int totalLength = 0;
        for(int i = 0; i < name.length; i++){
            name[i] = sc.next();
            totalLength += name[i].length();
        }
        System.out.println(totalLength);
      sc.close();
    }
    
}
