class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        if(prerequisites.length == 0) return true;
        List<Integer>[] adj = new ArrayList[numCourses];
        int[] indegree = new int[numCourses];
        for(int i = 0; i < numCourses; i++) adj[i] = new ArrayList<>();
        for(int[] p : prerequisites){
            adj[p[0]].add(p[1]);
            indegree[p[1]]++;
        }
        int[] q = new int[numCourses];
        int head = 0, tail = 0, visited = 0;
        for(int i = 0; i < numCourses; i++){
            if(indegree[i] == 0) q[tail++] = i;
        }
        while(head < tail){
            int cur = q[head++];
            visited++;
            for(int i : adj[cur]){
                if(--indegree[i] == 0) q[tail++] = i;
            }
        }
        return visited == numCourses;
    }
}
