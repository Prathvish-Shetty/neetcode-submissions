class Solution {
    private void f(int[] c, int t, int i, List<Integer> al, List<List<Integer>> res){
        if(i == c.length || t <= 0){
            if(t == 0) res.add(new ArrayList<>(al));
            return;
        }
        for(int j = i; j < c.length; j++){
            if(j > i && c[j] == c[j-1]) continue;
            if(c[j] > t) break;
            al.add(c[j]);
            f(c, t-c[j], j+1, al, res);
            al.remove(al.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        f(candidates, target, 0, new ArrayList<>(), res);
        return res;
    }
}
