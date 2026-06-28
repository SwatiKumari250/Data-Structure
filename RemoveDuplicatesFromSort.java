import java.util.HashSet;

public class RemoveDuplicatesFromSort {

    static int removeDuplicates(int[] nums) {

        HashSet<Integer> set = new HashSet<>();


        int idx = 0; 

        for (int i = 0; i < nums.length; i++) {
            if (!set.contains(nums[i])) {
                set.add(nums[i]);
                nums[idx++] = nums[i];
            }
        }

        return idx;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2,2,3,4,4,4,5,5};
        int newSize = removeDuplicates(arr);


        for (int i = 0; i < newSize; i++) {
            System.out.print(arr[i] + " ");
        }

    }
}