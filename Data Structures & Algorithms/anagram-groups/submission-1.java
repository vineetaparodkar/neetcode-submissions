class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> mapper = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            int[] count = new int[26];
            for (char c : strs[i].toCharArray()) {
                count[c - 'a']++;
            }
            mapper.putIfAbsent(Arrays.toString(count), new ArrayList<>());
            mapper.get(Arrays.toString(count)).add(strs[i]);
        }
         return new ArrayList<>(mapper.values());
    }
}
