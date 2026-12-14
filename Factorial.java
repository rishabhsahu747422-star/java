public class Factorial {
    public static void main(String[] args) {
        Fact(5);
    }

    public static int Fact(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++) {
            f = f * i;
        }
        System.out.println(f);
        return f;
    }
}
