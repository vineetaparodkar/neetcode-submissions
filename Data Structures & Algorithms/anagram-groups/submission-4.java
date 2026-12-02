class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> mapper = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            int[] charArray = new int[26];
            for(char c: strs[i].toCharArray()){
                charArray[c-'a'] = charArray[c-'a']+1;
            }
            List<String> temp = mapper.getOrDefault(Arrays.toString(charArray),new ArrayList());
            temp.add(strs[i]);
            mapper.put(Arrays.toString(charArray),temp);
        }
        return new ArrayList(mapper.values());
    }
}
