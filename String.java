import java.util.Scanner;

class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        String rev = new StringBuilder(str).reverse().toString();
        System.out.println("Reversed String: " + rev);
        sc.close();
    }
}


/*
 Output:
 Enter a string: Hello
 Reversed String: olleH

*/