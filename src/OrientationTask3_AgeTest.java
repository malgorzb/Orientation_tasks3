import java.util.Map;

public class OrientationTask3_AgeTest {
    public static void main(String[] args) {
        // Example empirical data (ages and observed frequencies)
        int[] ages = {18,19,20,21,22,23,24};
        int[] freqs = {2,8,20,40,20,6,4}; // sums to 100 in this example

        AgeSampler sampler = new AgeSampler(ages, freqs, 12345L);

        // Do three test runs of 1000 samples to see variability
        for (int run = 1; run <= 3; run++) {
            Map<Integer,Integer> hist = sampler.sampleBatch(1000);
            System.out.println("Run " + run + " histogram:");
            for (int a : ages) {
                System.out.printf(" age %2d : %4d%n", a, hist.getOrDefault(a, 0));
            }
            System.out.println();
        }
    }
}
