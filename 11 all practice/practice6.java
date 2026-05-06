// ex -orginal = 'abcdef',result = 'abcdif'
// e ar jagay e ta sorye i bosate hobe.

import java.util.Scanner;

public class practice6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String orginal = sc.next();
        String result = "";

        for ( int i =0; i < orginal.length();i++){
            if(orginal.charAt(i)== 'e'){
                result+='i';
            }else{
              result += orginal.charAt(i);
            }
        }
        System.out.println(result);
        sc.close();
    }
    
}
