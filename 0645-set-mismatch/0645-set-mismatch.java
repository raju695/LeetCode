class Solution {
    public int[] findErrorNums(int[] nums) {
        int n=nums.length;
        HashSet<Integer> hs = new HashSet<>();
        int sum = n*(n+1)/2;
        int arrsum=0;
        int duplicates =-1;
        for(int i=0;i<nums.length;i++)
        {
            if(!hs.add(nums[i]))
            {
                duplicates = nums[i];
            }
arrsum=arrsum+nums[i];
        }
        int missing = sum-(arrsum-duplicates);
    return new int[]{duplicates,missing};
    }
}