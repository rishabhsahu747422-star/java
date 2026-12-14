public class binarydecimal {
    public static void main(String[] args) {
        bindec(101);
        decbin(7);
    }

    public static void bindec(int bin) {
        int pow = 0;
        int dec = 0;
        int num = bin;

        while (bin > 0) {
            int lastdigit = bin % 10;
            dec = dec + (lastdigit * (int) Math.pow(2, pow));
            pow++;
            bin = bin / 10;
        }
        System.out.println("decimal of " + num + " = " + dec);
    }

    public static void decbin(int dec) {
        int pow = 0;
        int bin = 0;
        int num = dec;
        while (dec > 0) {
            int rem = dec % 2;
            bin = bin + rem * (int) Math.pow(10, pow);
            pow++;
            dec = dec / 2;
        }
        System.out.println("binary of " + num + " = " + bin);
    }
}
