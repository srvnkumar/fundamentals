package org.example;
//Concrete strategy for bubble sort
public class BubbleSort implements Sorter {
    public void sort(int[] array) {
        /*
         Example (n = 4): array = [5, 1, 4, 2]
         Outer loop pass i = 0 (bubble largest to end):
           j = 0: compare array[0]=5 and array[1]=1 -> swap -> [1, 5, 4, 2]
           j = 1: compare array[1]=5 and array[2]=4 -> swap -> [1, 4, 5, 2]
           j = 2: compare array[2]=5 and array[3]=2 -> swap -> [1, 4, 2, 5]
           After pass i=0: largest element 5 is at end.
         Outer loop pass i = 1 (next largest to its position):
           j = 0: compare 1 and 4 -> no swap -> [1, 4, 2, 5]
           j = 1: compare 4 and 2 -> swap -> [1, 2, 4, 5]
           After pass i=1: second largest 4 is in position.
         Outer loop pass i = 2:
           j = 0: compare 1 and 2 -> no swap -> [1, 2, 4, 5]
           After pass i=2: array is sorted.
         Final result: [1, 2, 4, 5]
        */
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Swap array[j] and array[j+1]
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
}
