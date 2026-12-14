public class primeNo {
    public static void main(String[] args) {
        System.out.println(prime(17));
        System.out.println(optprime(17));
        primeinrange(17);
    }

    public static boolean prime(int n) {
        for (int i = 2; i <= n - 1; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean optprime(int n) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    static void primeinrange(int n) {
        for (int i = 2; i <= n; i++) {

            if (optprime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
