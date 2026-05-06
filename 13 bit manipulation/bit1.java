//get bit

public class bit1 {
    public static void main(String[] args) {
        System.out.println("Hello, Java is running!");  // test line
        int n = 5;
        int pos = 3;
        int bitMask = 1 << pos;

        if ((bitMask & n) == 0) {                  //akhane and operation hoyeche
            System.out.println("bit was zero");
        } else {
            System.out.println("bit was one");
        }
    }
}
