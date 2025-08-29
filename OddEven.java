import java.util.Scanner;
class OddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n % 2 == 0)
            System.out.println(n + " is Even");
        else
            System.out.println(n + " is Odd");
        sc.close();
    }
}

/*
 Output:
 Enter a number: 8
 8 is Even
 Enter a number: 13
 13 is Odd

*/