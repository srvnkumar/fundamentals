package org.example;

public class HeapSort implements Sorter {
    @Override
    public void sort(int[] array) {
        int n = array.length;

        // Build heap (rearrange array)
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(array, n, i);

        // One by one extract elements from heap
        for (int i = n - 1; i > 0; i--) {
            // Move current root to end
            int temp = array[0];
            array[0] = array[i];
            array[i] = temp;

            // call max heapify on the reduced heap
            heapify(array, i, 0);
        }
    }



    void heapify(int[] array, int n, int i) {
        // Step 1: Assume the current node 'i' is the largest (root of this subtree).
        int largest = i;

        // Step 2: Calculate the indices of the left and right children.
        int left = 2 * i + 1; // left child index
        int right = 2 * i + 2; // right child index

        // Step 3: If left child exists and is greater than current largest, mark left as largest.
        if (left < n && array[left] > array[largest]) {
            largest = left;
        }

        // Step 4: If right child exists and is greater than current largest, mark right as largest.
        if (right < n && array[right] > array[largest]) {
            largest = right;
        }

        // Step 5: If the largest element is not the root 'i', swap root with largest.
        if (largest != i) {
            int swap = array[i];
            array[i] = array[largest];
            array[largest] = swap;

            // Step 6: After the swap, the subtree rooted at 'largest' may violate the heap property.
            // Recursively heapify the affected subtree to restore the max-heap property.
            heapify(array, n, largest);
        }
    }

}
