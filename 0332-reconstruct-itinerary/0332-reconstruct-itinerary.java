class Solution {
    Map<String, PriorityQueue<String>> adj = new HashMap<>();
    List<String> ans = new LinkedList<>();

    public List<String> findItinerary(List<List<String>> tickets) {
        for(List<String> ticket : tickets){
            String u = ticket.get(0);
            String v = ticket.get(1);

            adj.putIfAbsent(u, new PriorityQueue<>());
            adj.get(u).add(v);
        }

        dfs("JFK");

        return ans;
    }

    public void dfs(String src){
        PriorityQueue<String> pq = adj.get(src);

        while(pq != null && !pq.isEmpty()){
            String neighbor = pq.poll();
            dfs(neighbor);
        }

        ans.addFirst(src);
    } 
}