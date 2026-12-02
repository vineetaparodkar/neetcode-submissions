class Solution {
    public boolean isAnagram(String s, String t) {
       Map<Character,Integer> mapperS = new HashMap<>();

       if(s.length() != t.length()) return false;
       
       for(char s1 : s.toCharArray()){
            if(mapperS.containsKey(s1)){
                mapperS.put(s1,mapperS.get(s1)+1);
            }else{
                mapperS.put(s1,mapperS.getOrDefault(s1,0)+1);
            }
       }

       for(char t1 : t.toCharArray()){
            if(mapperS.containsKey(t1)){
                mapperS.put(t1,mapperS.get(t1)-1);
                if(mapperS.get(t1)==0){
                    mapperS.remove(t1);
                }
            }else{
                break;
            }
       }
       if(mapperS.isEmpty()){
        return true;
       }else{
        return false;
       }
    }
}
