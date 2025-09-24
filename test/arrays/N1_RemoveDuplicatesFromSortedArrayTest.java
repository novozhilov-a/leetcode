package arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class N1_RemoveDuplicatesFromSortedArrayTest {
    @Test
    void t1() {
        int[] nums = new int[]{1, 1, 2}; // Input array
        int[] expectedNums = new int[]{1, 2, -999}; // The expected answer with correct length

        int k = N1_RemoveDuplicatesFromSortedArray.removeDuplicatesMy(nums); // Calls your implementation

        assertEquals(2, k);
        for (int i = 0; i < k; i++) {
            assertEquals(expectedNums[i], nums[i]);
        }
    }

    @Test
    void t2() {
        int[] nums = new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4}; // Input array
        int[] expectedNums = new int[]{0, 1, 2, 3, 4, -1, -1, -1, -1, -1}; // The expected answer with correct length

        int k = N1_RemoveDuplicatesFromSortedArray.removeDuplicatesMy(nums); // Calls your implementation

        assertEquals(5, k);
        for (int i = 0; i < k; i++) {
            assertEquals(expectedNums[i], nums[i]);
        }
    }
    @Test
    void t1_gpt() {
        int[] nums = new int[]{1, 1, 2}; // Input array
        int[] expectedNums = new int[]{1, 2, -999}; // The expected answer with correct length

        int k = N1_RemoveDuplicatesFromSortedArray.removeDuplicatesGpt(nums); // Calls your implementation

        assertEquals(2, k);
        for (int i = 0; i < k; i++) {
            assertEquals(expectedNums[i], nums[i]);
        }
    }

    @Test
    void t2_gpt() {
        int[] nums = new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4}; // Input array
        int[] expectedNums = new int[]{0, 1, 2, 3, 4, -1, -1, -1, -1, -1}; // The expected answer with correct length

        int k = N1_RemoveDuplicatesFromSortedArray.removeDuplicatesGpt(nums); // Calls your implementation

        assertEquals(5, k);
        for (int i = 0; i < k; i++) {
            assertEquals(expectedNums[i], nums[i]);
        }
    }
}