import java.util.Scanner;
class Add {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        System.out.println("Sum = " + (a + b));
        sc.close();
    }
}

/*
 Output: 
 Enter first number: 5
 Enter second number: 7
 Sum = 12

*/