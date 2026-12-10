class Solution {
    public int[] sortedSquares(int[] nums) {

        int left=0;
        int right=nums.length-1;
        int res[] = new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=nums[i]*nums[i];
        }
        for(int k=nums.length-1;k>=0;k--)
        {
            if(nums[left]>nums[right])
            {
                res[k]=nums[left];
                left++;
            }
            else
            {
                res[k]=nums[right];
                right--;
            }
        }
        return res;
    }
}