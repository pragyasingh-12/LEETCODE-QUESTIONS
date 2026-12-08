import java.util.Arrays;

class Solution {
    public int[] simulateArray(int[] nums, int k) {
        for (int step=0;step<k;step++) 
        {
            int[] update=Arrays.copyOf(nums,nums.length);
            for(int i=0;i<update.length;i++) 
            {
                int change=0;
                if(i>0 && update[i]>update[i-1]) 
                {
                    change+=1;
                }
                if(i<update.length-1 && update[i]<=update[i+1]) 
                {
                    change-=1;
                }
                nums[i]=update[i]+change;
            }
        }
        return nums;
    }
}