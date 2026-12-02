class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int m = n-k+1;
        int[] ans = new int[m];
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(nums[b], nums[a]));
        for(int i = 0; i < k; i++) pq.offer(i);
        ans[0] = nums[pq.peek()];
        for(int i = k; i < n; i++){
            while(!pq.isEmpty() && pq.peek() <= i-k) pq.poll();
            pq.offer(i);
            ans[i-k+1] = nums[pq.peek()];
        }
        return ans;
    }
}
