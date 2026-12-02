class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> mapper = new HashMap<>();
        int[] res = new int[k];
        List<Integer>[] freq = new List[nums.length + 1];
        for (int i = 0; i < freq.length; i++) {
            freq[i] = new ArrayList<>();
        }
        for(int i=0;i<nums.length;i++){
            mapper.put(nums[i],mapper.getOrDefault(nums[i],0)+1);
        }

        for (Map.Entry<Integer, Integer> entry : mapper.entrySet()) {
            freq[entry.getValue()].add(entry.getKey());
        }

        int index=0;
        for(int i=freq.length-1;i>0 && index<k;i--){
            for(int n: freq[i]){
                res[index++] = n;
                if(index == k){
                    return res;
                }
            }
        }
        return res;
    }
}
