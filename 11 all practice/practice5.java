//email ='replyaditi01@gmail.com' username = 'replyaditi01' 
//akta emali ar @ start hobe sekhane code ta break korbe.

import java.util.Scanner;

public class practice5 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    String email = sc.next();
    String username = "";

    for(int i = 0; i < email.length();i++){
        if(email.charAt(i)=='@'){
        break;
    }else{
        username += email.charAt(i);
    }
    }
          System.out.println(username);
          sc.close();
}
    
}
