class Solution {
    public boolean isPalindrome(String s) {
        String res = s.toLowerCase();

        String r = res.replaceAll("[^a-z0-9]", "");

        int f = 0, l = r.length() -1 ;

        while(f < l){
            if(r.charAt(f) == r.charAt(l)){
                f++;
                l--;
            }
            else{
                return false;
            }
        }

        return true;
    }
}
