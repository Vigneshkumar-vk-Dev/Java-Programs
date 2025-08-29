import java.util.Scanner;
class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean isPrime = n > 1;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println(isPrime ? n + " is Prime" : n + " is Not Prime");
        sc.close();
    }
}

/*
 Output:
 Enter a number: 7
 7 is Prime
 Enter a number: 10
 10 is Not Prime

*/