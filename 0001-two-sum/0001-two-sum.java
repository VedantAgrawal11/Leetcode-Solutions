import java.util.Map;
import java.util.HashMap;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            Integer index = hm.get(target - nums[i]);
            if (index != null) {
                return new int [] {index, i};
            } else {
                hm.put(nums[i], i);
            }
        }
        return new int [] {-1, -1};
    }
}
