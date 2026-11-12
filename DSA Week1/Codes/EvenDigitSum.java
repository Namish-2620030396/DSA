import java.util.Scanner;

public class EvenDigitSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        String str = String.valueOf(Math.abs(num));
        int sum = 0;
        
        for (int i = 1; i < str.length(); i += 2) {
            sum = sum + (str.charAt(i) - '0');
        }
        
        System.out.println("Sum of digits at even places: " + sum);
        
        sc.close();
    }
}

