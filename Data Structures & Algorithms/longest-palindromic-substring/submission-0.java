class Solution {
    private boolean isPalindrome(int i, int j, String s){
        while(i < j){
            if(s.charAt(i) != s.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }
    public String longestPalindrome(String s) {
        int n = s.length(), maxLen = 0;
        int l = -1, r = -1;
        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                if(isPalindrome(i, j, s)){
                    if(j-i+1 > maxLen){
                        maxLen = j-i+1;
                        l = i;
                        r = j;
                    }
                }
            }
        }
        return s.substring(l, r+1);
    }
}
