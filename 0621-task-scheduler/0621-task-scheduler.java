class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int task : tasks){
            map.put(task, map.getOrDefault(task, 0) + 1);   
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> b - a
        );
        for(int count : map.values()){
            pq.add(count);
        }

        int time = 0;
        while(!pq.isEmpty()){
            List<Integer> temp = new ArrayList<>();

            for(int i=1; i<=n+1; i++){
                if(!pq.isEmpty()){
                    int freq = pq.poll();
                    freq--;
                    temp.add(freq);
                }
            }

            for (int i = 0; i < temp.size(); i++) {
                if (temp.get(i) > 0) {
                    pq.add(temp.get(i));
                }
            }

            time += pq.isEmpty() ? temp.size() : n +1;
        }

        return time;
    }
}