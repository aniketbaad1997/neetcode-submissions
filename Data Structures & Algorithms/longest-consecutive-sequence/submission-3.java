class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();

        for(int num: nums) {
            numSet.add(num);
        }

        int k = 0;
        for(int num: numSet) {
            if(!numSet.contains(num-1)) {
                int temp = 0;
                while(numSet.contains(num++)) {
                    temp++;
                }
                k = Math.max(k, temp);
            }
        }

        return k;
    }
}
