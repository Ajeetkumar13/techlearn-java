/**
 * Shows the JIT compiler at work: the same method gets much faster once it is "hot".
 *
 *   java JitWarmup.java
 *   java -Xint JitWarmup.java          (interpreter only: no JIT, every round stays slow)
 *   java -XX:+PrintCompilation JitWarmup.java | grep sumTo   (watch HotSpot compile it)
 *
 * Tutorial: https://tech-learn.dev/java/introduction/java-how-it-works
 */
public class JitWarmup {

    static long sumTo(int n) {
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += (i * 31L) ^ (i >>> 3);
        }
        return total;
    }

    public static void main(String[] args) {
        long first = 0;
        long best = Long.MAX_VALUE;
        long result = 0;

        for (int round = 1; round <= 8; round++) {
            long start = System.nanoTime();
            for (int i = 0; i < 50; i++) {
                result += sumTo(100_000);
            }
            long micros = (System.nanoTime() - start) / 1_000;
            System.out.printf("Round %d: %,7d microseconds%n", round, micros);
            if (round == 1) first = micros;
            best = Math.min(best, micros);
        }
        System.out.printf("First round was %.0fx slower than the fastest round (checksum %d).%n",
                (double) first / Math.max(best, 1), result);
    }
}
