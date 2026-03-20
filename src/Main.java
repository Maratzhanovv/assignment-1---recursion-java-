import java.util.Scanner;
public class Main {

    public static void printn(int n) {
        System.out.println(n);
        printn(n);
    }

    public static void main(String[] args) {
        recursion(5481);
        System.out.println(factorial(5));
        System.out.println(power(2, 7));
        System.out.println(fib(17));
        System.out.println(gcd(10, 7));
        if (prime(7, 2))
            System.out.println("Prime");
        else
            System.out.println("Composite");

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
    }

    static void recursion(int n) {
        if (n == 0) {
            return;
        }
        recursion(n / 10);
        System.out.println(n % 10);
    }

    static int factorial(int n) {
        if (n <= 0) {
            return 1;
        }
        return factorial(n - 1) * n;
    }

    static int power(int a, int n) {
        if (n == 0) {
            return 1;
        }
        return power(a, n -1) * a;
    }

    static int fib(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fib(n - 1) + fib(n - 2);
    }

    static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }

    static boolean prime(int n, int i) {
        if (i * i > n ) return true;
        if (n % i == 0) return false;

        return prime(n, i + 1);
    }


}


