package cli;

import algorithms.MinHeap;
import metrics.PerformanceTracker;

import java.util.Random;

public class BenchmarkRunner {

    public static void main(String[] args) {
        int[] inputSizes = {100, 1000, 10000};

        for (int n : inputSizes) {
            System.out.println("=== Benchmark for n = " + n + " ===");
            benchmark(n);
            System.out.println();
        }
    }

    private static void benchmark(int n) {
        PerformanceTracker tracker = new PerformanceTracker();
        MinHeap heap = new MinHeap(n, tracker);

        Random rand = new Random();

        long startTime = System.nanoTime();

        // Insert random numbers
        for (int i = 0; i < n; i++) {
            heap.insert(rand.nextInt(100000));
        }

        // Extract all elements
        while (!heap.isEmpty()) {
            heap.extractMin();
        }

        long endTime = System.nanoTime();

        System.out.println("Time: " + (endTime - startTime) / 1_000_000.0 + " ms");
        tracker.printStats();
    }
}
