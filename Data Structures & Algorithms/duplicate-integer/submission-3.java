class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.getOrDefault(nums[i],0)+1 <=1){
                map.put(nums[i],map.getOrDefault(i+1,0)+1);
            }else{
                return true;
            }
        }
        return false;
    }
}
