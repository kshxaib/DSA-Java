class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        int sortedQueries[][] = new int[queries.length][2];
        for(int i=0; i<queries.length; i++){
            sortedQueries[i][0] = queries[i];   // querie
            sortedQueries[i][1] = i;            // original index
        }

        Arrays.sort(sortedQueries, (a, b) -> a[0] - b[0]);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );

        int ans[] = new int[queries.length];
        int i = 0;

        for(int query[] : sortedQueries){
            int q = query[0];
            int idx = query[1];

            while(i<intervals.length && intervals[i][0] <= q){
                int size = intervals[i][1] - intervals[i][0] +1;
                pq.offer(new int[] {size, intervals[i][1]});
                i++;
            }

            while(!pq.isEmpty() && pq.peek()[1] < q){
                pq.poll();
            }

            if(pq.isEmpty()){
                ans[idx] = -1;
            } else {
                ans[idx] = pq.peek()[0]; 
            }
        }

        return ans;
    }
}