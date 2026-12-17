class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        HashSet<Character> set;
        int sp = 0, np = 0;
        int maxLen = 0;
        while(sp < n){
            set = new HashSet<>();
            while(np < n && !set.contains(s.charAt(np))){
                set.add(s.charAt(np));
                np++;
            }
            int len = np-sp;
            if(len > maxLen){
                maxLen = len;
            }
            sp++;
            np = sp;
        }

        return maxLen;
    }
}
