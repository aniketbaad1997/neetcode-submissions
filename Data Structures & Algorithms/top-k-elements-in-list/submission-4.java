class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer, Integer> freqMap = new HashMap<>();
        int[] res = new int[k];

        PriorityQueue<Map.Entry<Integer, Integer>> maxHeap = new PriorityQueue<>( 
            Map.Entry.comparingByValue(Comparator.reverseOrder()));
        
        for(int num: nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        
        maxHeap.addAll(freqMap.entrySet());

        for(int i=0; i<k; i++) {
            res[i] = maxHeap.poll().getKey();
        }

        return res;
    }
}
