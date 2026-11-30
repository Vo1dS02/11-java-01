import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lucky {

    private static final int LIMIT = 999_999;
    private static final int THREADS = 3;

    // Сумма первых трёх цифр равна сумме последних трёх.
    private static boolean isLucky(int x) {
        int low  =  x % 10 + (x / 10) % 10 + (x / 100) % 10;
        int high = (x / 1000) % 10 + (x / 10000) % 10 + (x / 100000) % 10;
        return low == high;
    }

    private static final class LuckyThread extends Thread {
        private final int from;
        private final int to;
        private final List<Integer> lucky = new ArrayList<>();

        LuckyThread(int from, int to) {
            this.from = from;
            this.to = to;
        }

        @Override
        public void run() {
            for (int x = from; x <= to; x++) {
                if (isLucky(x)) {
                    lucky.add(x);
                }
            }
        }

        List<Integer> lucky() {
            return lucky;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        LuckyThread[] threads = new LuckyThread[THREADS];
        int chunk = LIMIT / THREADS;

        for (int i = 0; i < THREADS; i++) {
            int from = i * chunk + 1;
            int to = (i == THREADS - 1) ? LIMIT : (i + 1) * chunk;
            threads[i] = new LuckyThread(from, to);
            threads[i].start();
        }

        List<Integer> all = new ArrayList<>();
        for (LuckyThread t : threads) {
            t.join();
            all.addAll(t.lucky());
        }

        Collections.sort(all);

        StringBuilder out = new StringBuilder();
        for (int value : all) {
            out.append(value).append(System.lineSeparator());
        }
        out.append("Total: ").append(all.size());
        System.out.println(out);
    }
}