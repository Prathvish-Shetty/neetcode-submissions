class Solution {
    private void f(int i, int[] nums, List<Integer> l, List<List<Integer>> res){
        res.add(new ArrayList<>(l));
        for(int j = i; j < nums.length; j++){
            if(j > i && nums[j-1] == nums[j]) continue;
            l.add(nums[j]);
            f(j+1, nums, l, res);
            l.remove(l.size()-1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        f(0, nums, new ArrayList<>(), res);
        return res;
    }
}
