import java.util.Scanner;

public class PalindromeChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String cleaned = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        String reversed = "";

        for(int i = cleaned.length() - 1; i >= 0; i--) {
            reversed = reversed + cleaned.charAt(i);
        }

        if(cleaned.equals(reversed)) {
            System.out.println("The string is a Palindrome");
        } else {
            System.out.println("The string is Not a Palindrome");
        }

        sc.close();
    }
}