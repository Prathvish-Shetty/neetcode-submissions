class Solution {
    private void f(String digits, String[] mp, List<String> res, int i, StringBuilder sb){
        if(i == digits.length()){
            if(sb.length() == digits.length()) res.add(sb.toString());
            return;
        }
        for(int j = i; j < digits.length(); j++){
            String val = mp[digits.charAt(j)-'0'];
            for(int k = 0; k < val.length(); k++){
                sb.append(val.charAt(k));
                f(digits, mp, res, j+1, sb);
                sb.deleteCharAt(sb.length()-1);
            }
        }
    }

    public List<String> letterCombinations(String digits) {
        if(digits.length() == 0) return new ArrayList<>();
        String[] mp = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        List<String> res = new ArrayList<>();
        f(digits, mp, res, 0, new StringBuilder());
        return res;
    }
}
