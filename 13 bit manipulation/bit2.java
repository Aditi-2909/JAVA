//set bit

public class bit2 {
    public static void main(String[] args) {
        int n = 5;
        int pos= 1;
        int bitMask =1<<pos;

        int newNumber = bitMask | n;   // ata or operation 
        System.out.println(newNumber);
    }
    
}
