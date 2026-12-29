class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int [] ret = new int[k];
        int n = nums.length;
        Map<Integer, Integer> hm = new HashMap<>();
        for(int i = 0; i < n; i++) {
            if(hm.containsKey(nums[i])) {
                hm.put(nums[i], hm.get(nums[i]) + 1);
            } else {    
                hm.put(nums[i], 1);
            }
        }

        List<Integer> [] buckets = new ArrayList[n+1];
        for(int i = 0; i < n+1; i++) {
            buckets[i] = new ArrayList<>();
        }

        for(int i = 0; i < n; i++) {
            buckets[hm.get(nums[i])].add(nums[i]);
            hm.put(nums[i], 0);
        }

        int a = 0;
        for(int i = n; i >= 0; i--) {
            for(int x : buckets[i]) {
                if(a >= k) return ret;
                ret[a] = x;
                a++;
            }
        }
        return ret;
    }
}