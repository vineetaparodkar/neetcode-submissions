class Solution {
    public boolean hasDuplicate(int[] nums) {
       Map<Integer,Integer> mapper = new HashMap<>();
       for(int i=0;i<nums.length;i++){
        if(mapper.getOrDefault(nums[i],0)+1>1){
            return true;
        }else{
            mapper.put(nums[i],mapper.getOrDefault(nums[i],0)+1);
        }
       }
       return false;
    }
}
