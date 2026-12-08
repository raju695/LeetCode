class Solution {
    public int maxArea(int[] height) {
        
        int n= height.length;
        int left =0;
        int right =n-1;
        int maxarea=0;
        // for(int i=0;i<n;i++)
        // {
        //     for(int j=i+1;j<n;j++)
        //     {
        //         int width = j-i;
        //         int h = Math.min(height[i],height[j]);
        //         maxarea = Math.max(maxarea,width*h);
        //     }
        // }
        while(left<right)
        {
            int width = right-left;
            int h = Math.min(height[left],height[right]);
            if( height[left]<height[right])
            {
                left++;
            }else
            {
                right--;
            }
            maxarea=Math.max(maxarea,width*h);
        }
        return maxarea;
    }
}