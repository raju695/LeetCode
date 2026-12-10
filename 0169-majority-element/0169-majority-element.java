class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        int majorityCount = nums.length / 2;

        for (int i = 0; i < nums.length; i++) {
            int updatedCount = hm.getOrDefault(nums[i], 0) + 1;
            hm.put(nums[i], updatedCount);
        }

        for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
            if (entry.getValue() > majorityCount) {
                return entry.getKey();
            }
        }

        return -1;
    }
}