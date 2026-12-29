class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> res = new ArrayList<>();
        for(int i=0;i<nums.length-2;i++) {
            if(nums[i] > 0) break;
            if(i > 0 && nums[i] == nums[i-1]) {
                continue;
            }
            int left = i+1;
            int right = nums.length - 1;

            while(left < right) {
                int targetSum = -1 * nums[i];
                if(nums[left] + nums[right] > targetSum) {
                    right--;
                } else if(nums[left] + nums[right] < targetSum) {
                    left++;
                } else {
                    List<Integer> triplets = new ArrayList<>();
                    triplets.add(nums[i]);
                    triplets.add(nums[left]);
                    triplets.add(nums[right]);
                    res.add(triplets);
                    left++;
                    right--;
                    while(left < right && nums[left] == nums[left-1]) {
                        left++;
                    }
                }
            }
        }

        return res;
    }
}
