package algorithms;

import metrics.PerformanceTracker;

public class MinHeap {
    private int[] heap;
    private int size;
    private PerformanceTracker tracker;

    public MinHeap(int capacity, PerformanceTracker tracker) {
        this.heap = new int[capacity];
        this.size = 0;
        this.tracker = tracker;
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int left(int i) { return 2 * i + 1; }
    private int right(int i) { return 2 * i + 2; }

    public void insert(int value) {
        if (size == heap.length) {
            System.out.println("Heap overflow");
            return;
        }

        heap[size] = value;
        tracker.arrayAccess++;
        int current = size;
        size++;

        // bubble-up
        while (current > 0 && heap[parent(current)] > heap[current]) {
            tracker.comparisons++;
            // swap
            int temp = heap[current];
            heap[current] = heap[parent(current)];
            heap[parent(current)] = temp;
            tracker.swaps++;
            tracker.arrayAccess += 4; // 2 reads + 2 writes
            current = parent(current);
        }
    }


    public int extractMin() {
        if (size == 0) {
            return -1; // можно позже заменить на exception
        }

        int min = heap[0];
        tracker.arrayAccess++;

        heap[0] = heap[size - 1]; // move last element to root
        tracker.arrayAccess += 2;

        size--;

        heapifyDown(0);

        return min;
    }

    private void heapifyDown(int i) {
        int smallest = i;
        int leftChild = left(i);
        int rightChild = right(i);

        if (leftChild < size) {
            tracker.arrayAccess += 2; // read parent & left
            tracker.comparisons++;
            if (heap[leftChild] < heap[smallest]) {
                smallest = leftChild;
            }
        }

        if (rightChild < size) {
            tracker.arrayAccess += 2; // read parent & right
            tracker.comparisons++;
            if (heap[rightChild] < heap[smallest]) {
                smallest = rightChild;
            }
        }

        if (smallest != i) {
            int temp = heap[i];
            heap[i] = heap[smallest];
            heap[smallest] = temp;
            tracker.swaps++;
            tracker.arrayAccess += 4;

            heapifyDown(smallest);
        }
    }


    public void decreaseKey(int index, int newValue) {
        if (index < 0 || index >= size) {
            System.out.println("Index out of bounds");
            return;
        }

        if (newValue > heap[index]) {
            System.out.println("New value is greater than current value");
            return;
        }

        tracker.arrayAccess++;
        heap[index] = newValue;

        // bubble-up
        int current = index;
        while (current > 0 && heap[parent(current)] > heap[current]) {
            tracker.comparisons++;
            int temp = heap[current];
            heap[current] = heap[parent(current)];
            heap[parent(current)] = temp;
            tracker.swaps++;
            tracker.arrayAccess += 4;
            current = parent(current);
        }
    }


    public void merge(MinHeap other) {
        for (int i = 0; i < other.size; i++) {
            this.insert(other.heap[i]);
            tracker.arrayAccess++;
        }
    }


    public boolean isEmpty() {
        return size == 0;
    }

    // Optional: print heap for debugging
    public void printHeap() {
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }
}
