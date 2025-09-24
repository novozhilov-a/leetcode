package arrays;

/**
 * Given an integer array nums sorted in non-decreasing order, remove the duplicates in-place such that each unique
 * element appears only once. The relative order of the elements should be kept the same. Then return the number of
 * unique elements in nums.
 * <p>
 * Consider the number of unique elements of nums to be k, to get accepted, you need to do the following things:
 * <p>
 * Change the array nums such that the first k elements of nums contain the unique elements in the order they were
 * present in nums initially. The remaining elements of nums are not important as well as the size of nums.
 * Return k.
 * Custom Judge:
 *
 * The judge will test your solution with the following code:
 *
 * int[] nums = [...]; // Input array
 * int[] expectedNums = [...]; // The expected answer with correct length
 *
 * int k = removeDuplicates(nums); // Calls your implementation
 *
 * assert k == expectedNums.length;
 * for (int i = 0; i < k; i++) {
 *     assert nums[i] == expectedNums[i];
 * }
 * If all assertions pass, then your solution will be accepted.
 */
public class N1_RemoveDuplicatesFromSortedArray {

    public static int removeDuplicatesGpt(int[] nums) {
        if (nums.length == 0) return 0;

        int k = 1; // Index of next unique element position
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[k - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
    public static int removeDuplicatesMy(int[] nums) {
        var curr = nums[0];
        var a2 = new int[nums.length];
        a2[0] = nums[0];
        var a2_ind = 1;
        for (int i = 1; i < nums.length; i++) {
            if (curr != nums[i]) {
                curr = nums[i];
                a2[a2_ind] = nums[i];
                a2_ind++;
            }
        }
        System.arraycopy(a2, 0, nums, 0, a2_ind);
        return a2_ind;
    }
}
