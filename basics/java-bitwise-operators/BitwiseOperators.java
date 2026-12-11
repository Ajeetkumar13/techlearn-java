/*
 * Bitwise Operators in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-bitwise-operators
 *
 * Run:  java basics/java-bitwise-operators/BitwiseOperators.java
 */
public class BitwiseOperators {

    static final int READ = 0b001, WRITE = 0b010, EXECUTE = 0b100;

    static int setBit(int v, int n)       { return v | (1 << n); }
    static int clearBit(int v, int n)     { return v & ~(1 << n); }
    static int toggleBit(int v, int n)    { return v ^ (1 << n); }
    static boolean isBitSet(int v, int n) { return ((v >> n) & 1) == 1; }
    static boolean isPowerOfTwo(int n)    { return n > 0 && (n & (n - 1)) == 0; }

    static int countBits(int n) {
        int count = 0;
        while (n != 0) {
            n &= n - 1;   // clears the lowest set bit
            count++;
        }
        return count;
    }

    static String bin(int v) {
        return String.format("%8s", Integer.toBinaryString(v & 0xFF)).replace(' ', '0');
    }

    public static void main(String[] args) {
        section("& | ^ ~");
        System.out.println("5 & 3 = " + (5 & 3) + ", 5 | 3 = " + (5 | 3) + ", 5 ^ 3 = " + (5 ^ 3) + ", ~5 = " + (~5));
        System.out.println("12 & 10 = " + (12 & 10) + ", 12 | 10 = " + (12 | 10) + ", 12 ^ 10 = " + (12 ^ 10));

        section("Masks and permission flags");
        int value = 0b10110101;
        System.out.println("value        " + bin(value));
        System.out.println("lower nibble " + bin(value & 0x0F));
        System.out.println("bit 2 set?   " + ((value & 0b100) != 0));
        int perms = READ | WRITE;
        System.out.println("READ|WRITE = " + perms + ", can execute? " + ((perms & EXECUTE) != 0));
        perms &= ~WRITE;
        System.out.println("after removing WRITE = " + perms);

        section("XOR tricks");
        int a = 5, b = 3;
        a ^= b; b ^= a; a ^= b;
        System.out.println("swapped: a=" + a + ", b=" + b);
        int unique = 0;
        for (int n : new int[]{1, 2, 3, 2, 1}) unique ^= n;
        System.out.println("the non-duplicate in {1,2,3,2,1} = " + unique);

        section("Shifts");
        System.out.println("1 << 10 = " + (1 << 10) + ", 5 << 2 = " + (5 << 2));
        System.out.println("1 << 31 = " + (1 << 31) + ", 1 << 32 = " + (1 << 32) + "  (shift distance is taken mod 32)");
        System.out.println("-16 >> 1 = " + (-16 >> 1) + ", -16 >>> 1 = " + (-16 >>> 1) + ", -1 >>> 1 = " + (-1 >>> 1));

        section("ARGB colour channels");
        int color = 0xFF5733AA;
        System.out.printf("alpha=%d red=%d green=%d blue=%d%n",
                (color >>> 24) & 0xFF, (color >>> 16) & 0xFF, (color >>> 8) & 0xFF, color & 0xFF);

        section("Bit helpers");
        System.out.println("setBit(0, 3)=" + setBit(0, 3) + " clearBit(15, 0)=" + clearBit(15, 0)
                + " toggleBit(8, 3)=" + toggleBit(8, 3) + " isBitSet(5, 2)=" + isBitSet(5, 2));
        System.out.println("isPowerOfTwo(8)=" + isPowerOfTwo(8) + " isPowerOfTwo(6)=" + isPowerOfTwo(6));
        System.out.println("countBits(255)=" + countBits(255) + " Integer.bitCount(255)=" + Integer.bitCount(255));
        int n = 12;
        System.out.println("lowest set bit of 12 = " + (n & -n));
        System.out.println("-7 >> 1 = " + (-7 >> 1) + " but -7 / 2 = " + (-7 / 2) + "  (>> rounds toward -infinity)");
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
