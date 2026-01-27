package cheatsheets.striver.heap;

/*
https://www.geeksforgeeks.org/problems/operations-on-binary-min-heap/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
 */
public class J001MinHeap {

    public static class MinHeap {
        int[] harr;
        int capacity;
        int heap_size;

        MinHeap(int cap) {
            heap_size = 0;
            capacity = cap;
            harr = new int[cap];
        }

        int parent(int i) {
            return (i-1)/2;
        }

        int left(int i){
            return 2*i + 1;
        }

        int right(int i) {
            return 2*i + 2;
        }

        int extractMin() {
            if(heap_size == 0)return -1;
            int val = harr[0];
            harr[0] = harr[heap_size - 1];
            MinHeapify(0);
            heap_size--;
            return val;
        }

        void insertKey(int k) {
            if(heap_size >= capacity)return;
            decreaseKey(heap_size, k);
            heap_size++;
        }


        void deleteKey(int i) {
            decreaseKey(i, Integer.MIN_VALUE);
            extractMin();
        }

        void decreaseKey(int i, int new_val) {
            harr[i] = new_val;
            while(i != 0 && harr[parent(i)] > harr[i]) {
                swap(i, parent(i));
                i = parent(i);
            }
        }

        void MinHeapify(int i) {
            int smallest = i, l = left(i), r = right(i);
            if(l < heap_size && harr[l] < harr[smallest])smallest = l;
            if(r < heap_size && harr[r] < harr[smallest])smallest = r;
            if(smallest != i) {
                int temp = harr[smallest];
                harr[smallest] = harr[i];
                harr[i] = temp;
                MinHeapify(smallest);
            }
        }

        private void swap(int i, int j) {
            int temp = harr[i];
            harr[i] = harr[j];
            harr[j] = temp;
        }
    }

}