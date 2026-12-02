package collection.heap;

public class HeapMain {

    public static void main(String[] args) throws Exception {
        Heap<Integer> heap = new Heap<>();
        heap.insert(34);
        heap.insert(20);
        heap.insert(10);
        heap.insert(89);
        heap.insert(4);

        System.out.println(heap.heapSort());



    }
}
