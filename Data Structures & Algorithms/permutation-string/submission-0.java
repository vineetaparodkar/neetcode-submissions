class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int[] s1Count = new int[26];
        int[] s2Count = new int[26];
        int i=0;

        for(int k=0; k<s1.length(); k++){
            s1Count[s1.charAt(k)-'a']++;
        }

        for(int j=0; j<s2.length(); j++){
            s2Count[s2.charAt(j)-'a']++;

            while((j-i+1)>s1.length()){
                s2Count[s2.charAt(i)-'a']--;
                i++;
            }

            if(Arrays.equals(s1Count,s2Count)){
                return true;
            }
        }
        return false;
    }
}