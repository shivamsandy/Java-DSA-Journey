public class M_Implement_MinHeap {  // CHAT GPT
    

    private int[] heap;
    private int size;
    private int capacity;

    public M_Implement_MinHeap(int capacity) {
        this.capacity = capacity;
        this.heap = new int[capacity];
        this.size = 0;
    }

    // Parent Index
    private int parent(int i) {
        return (i - 1) / 2;
    }

    // Left Child Index
    private int left(int i) {
        return 2 * i + 1;
    }

    // Right Child Index
    private int right(int i) {
        return 2 * i + 2;
    }

    // Swap
    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    // Insert Element
    public void insert(int key) {

        if (size == capacity) {
            System.out.println("Heap Overflow");
            return;
        }

        heap[size] = key;
        int i = size;
        size++;

        // Heapify Up
        while (i > 0 && heap[parent(i)] > heap[i]) {
            swap(parent(i), i);
            i = parent(i);
        }
    }

    // Get Minimum
    public int getMin() {

        if (size == 0)
            return -1;

        return heap[0];
    }

    // Extract Minimum
    public int extractMin() {

        if (size == 0)
            return -1;

        if (size == 1) {
            size--;
            return heap[0];
        }

        int min = heap[0];

        heap[0] = heap[size - 1];
        size--;

        heapify(0);

        return min;
    }

    // Heapify Down
    private void heapify(int i) {

        int smallest = i;

        int left = left(i);
        int right = right(i);

        if (left < size && heap[left] < heap[smallest])
            smallest = left;

        if (right < size && heap[right] < heap[smallest])
            smallest = right;

        if (smallest != i) {
            swap(i, smallest);
            heapify(smallest);
        }
    }

    // Decrease Key
    public void decreaseKey(int index, int newValue) {

        heap[index] = newValue;

        while (index > 0 && heap[parent(index)] > heap[index]) {

            swap(parent(index), index);

            index = parent(index);
        }
    }

    // Delete Key
    public void deleteKey(int index) {

        decreaseKey(index, Integer.MIN_VALUE);

        extractMin();
    }

    // Print Heap
    public void printHeap() {

        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        M_Implement_MinHeap h = new M_Implement_MinHeap(20);

        h.insert(10);
        h.insert(20);
        h.insert(15);
        h.insert(40);
        h.insert(50);
        h.insert(100);
        h.insert(25);
        h.insert(5);

        System.out.println("Heap:");
        h.printHeap();

        System.out.println("Minimum = " + h.getMin());

        System.out.println("Extract Min = " + h.extractMin());

        h.printHeap();

        h.deleteKey(2);

        System.out.println("After Delete:");

        h.printHeap();
    }
}