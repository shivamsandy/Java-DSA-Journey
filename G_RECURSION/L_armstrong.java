import java.util.Scanner;

public class L_armstrong {
    
        static int armstrongSum(int num, int power) {
        if (num == 0) {
            return 0;
        }
        int digit = num % 10;
        return (int) Math.pow(digit, power) + armstrongSum(num / 10, power);
    }

      static int countDigits(int num) {
        if (num == 0) {
            return 0;
        }
        return 1 + countDigits(num / 10);
    }

    
    static boolean isArmstrong(int num) {
        int power = countDigits(num);
        return num == armstrongSum(num, power);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        scanner.close();

        if (isArmstrong(num)) {
            System.out.println(num + " is an Armstrong number.");
        } else {
            System.out.println(num + " is not an Armstrong number.");
        }
    }
}
