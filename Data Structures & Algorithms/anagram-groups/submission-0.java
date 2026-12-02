class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Char,int>, List<String>> mapper = HashMap<>();
        for( String s: strs){
            Map<Char,int> key = HashMap<>();
            for(Char c: s){
                key.get(c-'a') +=1;
            }
            mapper.put(key,List.of(s));
        }
        return List.of(mapper.values());
    }
}
