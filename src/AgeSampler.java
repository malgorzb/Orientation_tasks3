import java.util.*;

public class AgeSampler {
    private final int[] ages;       // distinct age values, sorted ascending
    private final double[] cdf;    // cumulative probabilities, same length as ages
    private final Random rng;

    // agesArr and freqsArr must have the same length
    public AgeSampler(int[] agesArr, int[] freqsArr, long seed) {
        if (agesArr.length != freqsArr.length) throw new IllegalArgumentException();
        int n = agesArr.length;
        this.ages = Arrays.copyOf(agesArr, n);

        // compute probabilities
        double total = 0.0;
        for (int f : freqsArr) total += f;
        if (total <= 0) throw new IllegalArgumentException("Total frequency must be > 0");

        double[] probs = new double[n];
        for (int i = 0; i < n; i++) probs[i] = freqsArr[i] / total;

        // build cdf
        this.cdf = new double[n];
        double acc = 0.0;
        for (int i = 0; i < n; i++) {
            acc += probs[i];
            cdf[i] = acc;
        }
        // ensure last element is exactly 1.0 (avoid small rounding issues)
        cdf[n - 1] = 1.0;
        this.rng = new Random(seed);
    }

    // sample a single age using inverse transform + binary search
    public int sample() {
        double u = rng.nextDouble();
        int idx = Arrays.binarySearch(cdf, u);
        if (idx >= 0) return ages[idx]; // rare exact hit
        int insert = -idx - 1;
        return ages[insert];
    }

    // sample N ages -> histogram map
    public Map<Integer, Integer> sampleBatch(int N) {
        Map<Integer, Integer> counts = new TreeMap<>();
        for (int i = 0; i < N; i++) {
            int a = sample();
            counts.put(a, counts.getOrDefault(a, 0) + 1);
        }
        return counts;
    }
}
