class Solution {
    public int majorityElement(int[] nums) {
    //    Arrays.sort(nums);
    //    int n=nums.length/2;
    //    return nums[n];



        // HashMap<Integer, Integer> hm = new HashMap<>();
        // int majorityCount = nums.length / 2;

        // for (int i = 0; i < nums.length; i++) {
        //     int updatedCount = hm.getOrDefault(nums[i], 0) + 1;
        //     hm.put(nums[i], updatedCount);
        // }

        // for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
        //     if (entry.getValue() > majorityCount) {
        //         return entry.getKey();
        //     }
        // }

        // return -1;

        // Moore Voting Algorithm
 
        int candidate = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
                count = 1;
            } else if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        return candidate;
    }
}
