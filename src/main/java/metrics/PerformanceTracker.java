package metrics;

public class PerformanceTracker {
    public long comparisons = 0;
    public long swaps = 0;
    public long arrayAccess = 0;
    public long memoryAllocated = 0;

    public void reset() {
        comparisons = 0;
        swaps = 0;
        arrayAccess = 0;
        memoryAllocated = 0;
    }

    public void printStats() {
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Swaps: " + swaps);
        System.out.println("Array Access: " + arrayAccess);
        System.out.println("Memory Allocated: " + memoryAllocated + " bytes");
    }
}
