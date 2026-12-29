import java.util.List;
import java.util.ArrayList;
class Solution {
    public int removeDuplicates(int[] nums) {
        List<Integer> arr = new ArrayList<>();
        int count = 1;
        if(nums.length <= 1) {
            return nums.length;
        }
        arr.add(nums[0]);
        for(int i = 1; i < nums.length; i++) {
            if(nums[i] == nums[i-1]) {
                continue;
            } 
            arr.add(nums[i]);
            count++;
        }
        for(int i = 0; i < count; i++) {
            nums[i] = arr.get(i);
        }
        for(int i = count; i<nums.length; i++) {
            nums[i] = -1;
        }

        return count;
    }
}