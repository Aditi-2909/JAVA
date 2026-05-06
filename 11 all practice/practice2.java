import java.util.Scanner;

public class practice2 {

    public static int calculateOddNumber(int number[]) {
        int odd = 0;
        for (int i = 0; i < number.length; i++) {
            if (number[i] % 2 != 0) {
                odd++;
            }
        }
        return odd; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int number[] = new int[size];
        for (int i = 0; i < size; i++) {
            number[i] = sc.nextInt();
        }

        int odd = calculateOddNumber(number);
        System.out.println(odd);

        sc.close();
    }
}

