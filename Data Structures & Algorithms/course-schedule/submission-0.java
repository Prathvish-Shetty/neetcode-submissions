class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> pr = new ArrayList<>();
        int[] curPr = new int[numCourses];
        Queue<Integer> q = new ArrayDeque<>();
        int cnt = 0;
        for(int i = 0; i < numCourses; i++) pr.add(new ArrayList<>());
        for(int[] p : prerequisites){
            pr.get(p[0]).add(p[1]);
            curPr[p[1]]++;
        }
        for(int i = 0; i < numCourses; i++){
            if(curPr[i] == 0) q.offer(i);
        }
        while(!q.isEmpty()){
            int f = q.poll();
            cnt++;
            for(int i : pr.get(f)){
                curPr[i]--;
                if(curPr[i] == 0) q.offer(i);
            }
        }
        return cnt == numCourses;
    }
}
