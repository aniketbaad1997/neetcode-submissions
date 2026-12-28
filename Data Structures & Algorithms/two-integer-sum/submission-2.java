class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        int[] pairs = new int[2];
        for(int i=0;i<nums.length;i++) {
            int targetNum = target - nums[i];
            if(indexMap.containsKey(targetNum)) {
                pairs[0] = indexMap.get(targetNum);
                pairs[1] = i;
                break;
            } else {
                indexMap.put(nums[i], i);
            }
        }

        return pairs;
    }
}
