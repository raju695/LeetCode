class Solution {
    public void moveZeroes(int[] nums) {

        int j = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] != 0) {

                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;

                j++;
            }
        }
        System.out.println(Arrays.toString(nums));

        // int k = 0;

        // // Move all non-zero elements to the front
        // for (int i = 0; i < nums.length; i++) {
        //     if (nums[i] != 0) {
        //         nums[k] = nums[i];
        //         k++;
        //     }
        // }

        // // Fill remaining positions with zero
        // while (k < nums.length) {
        //     nums[k] = 0;
        //     k++;
        // }

        //2nd method but requires More Space
        //         int k=0;
        //         int res[]=new int[nums.length];
        //         for(int i=0;i<nums.length;i++)
        // 	{
        // 	if(nums[i]!=0)
        // 		{
        // 		res[k++]=nums[i];
        // 		}
        // 	}
        //     for(int i=0;i<nums.length;i++)
        //     {
        //  nums[i]=res[i];
        //     }
        // }
    }
}
