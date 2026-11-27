class Solution {
    private void swap(int[] nums, int i, int j){
        int t = nums[i];
        nums[i] = nums[j];
        nums[j] = t;
    }
    private void f(int[] nums, int i, List<List<Integer>> res){
        if(i == nums.length){
            List<Integer> l = new ArrayList<>(nums.length);
            for(int e : nums) l.add(e);
            res.add(l);
            return;
        }
        for(int j = i; j < nums.length; j++){
            swap(nums, i, j);
            f(nums, i+1, res);
            swap(nums, i, j);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        f(nums, 0, res);
        return res;
    }
}
