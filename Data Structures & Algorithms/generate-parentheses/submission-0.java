class Solution {
    private void f(int o, int c, int n, List<String> res, StringBuilder s){
        if(s.length() == 2*n){
            res.add(s.toString());
            return;
        }
        if(o < n){
            s.append("(");
            f(o+1, c, n, res, s);
            s.deleteCharAt(s.length()-1);
        } 
        if(o > c){
            s.append(')');
            f(o, c+1, n, res, s);
            s.deleteCharAt(s.length()-1);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        f(0, 0, n, res, new StringBuilder());
        return res;
    }
}
