package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MinHeapTest {

    @Test
    public void testInsertAndExtractMin() {
        PerformanceTracker tracker = new PerformanceTracker();
        MinHeap heap = new MinHeap(10, tracker);

        heap.insert(5);
        heap.insert(2);
        heap.insert(8);
        heap.insert(1);

        assertEquals(1, heap.extractMin());
        assertEquals(2, heap.extractMin());
        assertEquals(5, heap.extractMin());
        assertEquals(8, heap.extractMin());
    }

    @Test
    public void testDecreaseKey() {
        PerformanceTracker tracker = new PerformanceTracker();
        MinHeap heap = new MinHeap(10, tracker);

        heap.insert(10);
        heap.insert(20);
        heap.insert(30);

        heap.decreaseKey(2, 5); // заменяем 30 на 5

        assertEquals(5, heap.extractMin());
    }

    @Test
    public void testEmptyHeap() {
        PerformanceTracker tracker = new PerformanceTracker();
        MinHeap heap = new MinHeap(10, tracker);

        assertTrue(heap.isEmpty());
        assertEquals(-1, heap.extractMin()); // временное поведение
    }

    @Test
    public void testSingleElement() {
        PerformanceTracker tracker = new PerformanceTracker();
        MinHeap heap = new MinHeap(10, tracker);

        heap.insert(42);
        assertEquals(42, heap.extractMin());
        assertTrue(heap.isEmpty());
    }
}
