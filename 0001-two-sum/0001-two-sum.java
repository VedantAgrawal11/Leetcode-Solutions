// import java.util.Arrays;
// class Solution {
//     public int[] twoSum(int[] nums, int target) {
//         int [] ret = {-1, -1};
//         int [] arr = Arrays.copyOf(nums, nums.length); // nums will be sorted
//         Arrays.sort(nums);
        

//         boolean found = false;
//         int first = 0;
//         int last = nums.length-1;
//         while(found == false){
//             if(nums[first] + nums[last] == target) {
//                 found = true;
//             }
//             else if(nums[first] + nums[last] > target){
//                 last--;
//             }
//             else if(nums[first] + nums[last] < target){
//                 first++;
//             }
//         }
        
//         for(int i = 0; i < nums.length; i++){
//             if (ret[0] == -1 && arr[i] == nums[first]){
//                 ret[0] = i;
//             } else if (ret[1] == -1 && arr[i] == nums[last]){
//                 ret[1] = i;
//             }              
//         }
        

//         return ret;       
//     }
// }        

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