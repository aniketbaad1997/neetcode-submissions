class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] topK = new int[k];
        Map<Integer, Integer> freq = new HashMap<>();
        for(int num: nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(freq.get(b), freq.get(a)));
        
        for(int num: freq.keySet()) {
            maxHeap.offer(num);
        }

        for(int i=0;i<k;i++) {
            topK[i] = maxHeap.poll();
        }
        return topK;
    }
}
