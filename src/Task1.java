import java.util.Scanner;

class MaxHeap {
    private int[] heap;
    private int size;

    public MaxHeap(int capacity) {
        heap = new int[capacity];
        size = 0;
    }

    private int parent(int i) {
        return (i - 1) / 2;
    }

    private int leftChild(int i) {
        return 2 * i + 1;
    }

    private int rightChild(int i) {
        return 2 * i + 2;
    }

    public void insert(int value) {
        heap[size] = value;
        int current = size;
        size++;

        // Heapify Up
        while (current > 0 && heap[current] > heap[parent(current)]) {
            int temp = heap[current];
            heap[current] = heap[parent(current)];
            heap[parent(current)] = temp;

            current = parent(current);
        }
    }

    public int extractMax() {
        if (size == 0) {
            return -1;
        }

        int max = heap[0];
        heap[0] = heap[size - 1];
        size--;

        heapify(0);

        return max;
    }

    private void heapify(int i) {
        int largest = i;
        int left = leftChild(i);
        int right = rightChild(i);

        if (left < size && heap[left] > heap[largest]) {
            largest = left;
        }

        if (right < size && heap[right] > heap[largest]) {
            largest = right;
        }

        if (largest != i) {
            int temp = heap[i];
            heap[i] = heap[largest];
            heap[largest] = temp;

            heapify(largest);
        }
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void displayHeap() {
        System.out.print("Max Heap: ");
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }
}

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        MaxHeap heap = new MaxHeap(n);

        System.out.println("Enter merit scores of students:");
        for (int i = 0; i < n; i++) {
            int score = sc.nextInt();
            heap.insert(score);
        }

        heap.displayHeap();

        System.out.println("\nSeat Allocation Order (Highest Merit First):");
        while (!heap.isEmpty()) {
            System.out.println("Seat allocated to student with score: " + heap.extractMax());
        }

    }
}