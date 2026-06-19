import java.util.*;

class Delivery {
    int over, ball;
    int batsmanId, bowlerId, runs;

    Delivery(int over, int ball) {
        this.over = over;
        this.ball = ball;
    }
}

public class CountingSortDelivery {

    static Delivery[] countingSortByOver(Delivery[] in) {
        final int K = 50;
        int[] count = new int[K + 1];

        // Count occurrences
        for (Delivery d : in) {
            count[d.over]++;
        }

        // Prefix sum
        for (int i = 1; i <= K; i++) {
            count[i] += count[i - 1];
        }

        Delivery[] out = new Delivery[in.length];

        // Reverse iteration for stability
        for (int i = in.length - 1; i >= 0; i--) {
            Delivery d = in[i];
            out[--count[d.over]] = d;
        }

        return out;
    }

    public static void main(String[] args) {
        Delivery[] arr = {
            new Delivery(2, 1),
            new Delivery(1, 2),
            new Delivery(2, 3),
            new Delivery(0, 4),
            new Delivery(1, 5)
        };

        Delivery[] sorted = countingSortByOver(arr);

        System.out.println("Sorted by over:");
        for (Delivery d : sorted) {
            System.out.println("Over: " + d.over + ", Ball: " + d.ball);
        }
    }
}