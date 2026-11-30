class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>((a, b) -> Integer.compare(b, a));
        for(int i : stones) pq.offer(i);
        while(pq.size() > 1){
            int a = pq.poll();
            int b = pq.poll();
            if(a != b) pq.offer(Math.abs(a - b));
        }
        return pq.isEmpty() ? 0 : pq.poll();
    }
}
