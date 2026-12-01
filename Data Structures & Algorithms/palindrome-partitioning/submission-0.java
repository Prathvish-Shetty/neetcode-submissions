class Solution {
    private boolean isPalindrome(String s, int i, int j){
        while(i < j){
            if(s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
    private void f(String s, List<List<String>> res, List<String> cur, int i){
        if(i == s.length()){
            res.add(new ArrayList<>(cur));
            return;
        }
        for(int j = i; j < s.length(); j++){
            if(isPalindrome(s, i, j)){
                cur.add(s.substring(i, j+1));
                f(s, res, cur, j+1);
                cur.remove(cur.size()-1);
            } 
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        f(s, res, new ArrayList<>(), 0);
        return res;
    }
}
