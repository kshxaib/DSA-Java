class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int indegree[] = new int[numCourses];

        for(int i=0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }

        for(int edge[] : prerequisites){
            int course = edge[0];
            int prerequisite = edge[1];

            adj.get(prerequisite).add(course);
            indegree[course]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for(int i=0; i<numCourses; i++){
            if(indegree[i] == 0){
                queue.offer(i);
            }
        }

        int order[] = new int[numCourses];
        int count = 0;

        while(!queue.isEmpty()){
            int curr = queue.poll();
            order[count] = curr;
            count++;

            for (int neighbour : adj.get(curr)) { // : decrement dependent courses
                indegree[neighbour]--;
                if (indegree[neighbour] == 0) {
                    queue.offer(neighbour);
                }
            }
        }

        return (count == numCourses) ? order : new int[]{};
    }
}