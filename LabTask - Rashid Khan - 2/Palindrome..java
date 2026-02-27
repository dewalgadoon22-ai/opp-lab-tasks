import java.util.Scanner;   

public class Palindrome {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n, rev = 0, temp, digit;
    System.out.print("Enter number: ");
    n = sc.nextInt();

    temp = n;    
    while (n > 0) {     
    digit = n % 10;
    rev = rev * 10 + digit;
    n = n / 10;
    }

    if (temp == rev)
    System.out.println("Palindrome");
    else
    System.out.println("Not Palindrome");
    }
}