//clear bit opoereation akane AND with NOT(1 st not operation tarpor and opration)



public class bit3 {
    public static void main(String[] args) {
        int n = 5;
        int position = 2;   // 3rd bit =position 2

        int bitMask = 1 << position;
        int notBitMask = ~(bitMask);   
        int newNumber = notBitMask & n;
        System.out.println(newNumber); 

    }
    
}
