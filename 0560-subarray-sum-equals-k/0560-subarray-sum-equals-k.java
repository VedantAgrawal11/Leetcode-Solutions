class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> hm = new HashMap<>();
        int [] prefix = new int[nums.length+1];
        int count = 0;
        for(int i = 0; i < nums.length; i++) {
            prefix[i+1] = prefix[i] + nums[i];
            if(hm.containsKey(prefix[i] - k)) {
                count += hm.get(prefix[i] - k);
            }
            if(hm.containsKey(prefix[i])) {
                hm.put(prefix[i], hm.get(prefix[i])+1);
            } else {
                hm.put(prefix[i], 1);
            }
        }
        if(hm.containsKey(prefix[nums.length] - k)) {
            count += hm.get(prefix[nums.length] - k);
        }
        return count;
    }
}
/*
nums: [1,-1,0] k = 0
prefix: [0,1,0,0]
set<0, 
*/