class Solution {
    public void moveZeroes(int[] nums) {
        
        int j = 0;

        for(int i = 0; i < nums.length; i++) {

            if(nums[i] != 0) {

                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;

                j++;
            }
        }
        for(int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }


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
