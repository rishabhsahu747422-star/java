public class charpattern {
    public static void main(String[] args) {
        char chars = 'A';
        for (int line = 1; line <= 4; line++) {
            for (int ch = 1; ch <= line; ch++) {
                System.out.print(chars);
                chars++;
            }
            System.out.println();
        }
    }
}
