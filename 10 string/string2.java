//concateenation    ata mane 2 to word ke add kora ex- aditi  das

public class string2 {
    public static void main(String[] args) {
    
        String firstName = "aditi";
        String lastName = "Das";
        String fullName =firstName + " " +lastName ;
        System.out.println(fullName);

       //length ar jonno
       System.out.println(fullName.length());


       //charAt     chracter ar joono
       for(int i = 0; i < fullName.length();i++)
       System.out.println(fullName.charAt(i));
        
    }
    
}
