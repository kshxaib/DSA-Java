class Solution {
    class Pair{
        int stops;
        int node;
        int cost;

        Pair(int stops, int node, int cost){
            this.stops = stops;
            this.node = node;
            this.cost = cost;
        }
    }

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>(); // : O(V + E) adjacency list
        for (int i = 0; i < n; i++) { // : O(V) initialize city nodes
            adj.add(new ArrayList<>());
        }

        for (int[] flight : flights) { // : O(E) build directed flight edges
            int u = flight[0];
            int v = flight[1];
            int price = flight[2];

            adj.get(u).add(new int[]{v, price});
        }

        int cost[] = new int[n]; // : O(V) minimum cost array
        Arrays.fill(cost, Integer.MAX_VALUE);

        Queue<Pair> queue = new LinkedList<>(); // : O(V) BFS queue
        queue.offer(new Pair(0, src, 0));

        cost[src] = 0;

        while(!queue.isEmpty()){
            Pair curr = queue.poll();
            int stops = curr.stops;
            int node = curr.node;
            int currCost = curr.cost;

            if(stops > k){
                break;
            }

            for(int neighbor[] : adj.get(node)){
                int v = neighbor[0];
                int price = neighbor[1];

                if (currCost + price < cost[v]) {
                    cost[v] = currCost + price;
                    queue.offer(new Pair(stops + 1, v, cost[v]));
                }
            }
        }

        return cost[dst] == Integer.MAX_VALUE ? -1 : cost[dst];
    }
}