class Solution {
    public int firstUniqueEven(int[] nums) {
        for(int i=0;i<nums.length;i++) 
        {
            if(nums[i]%2!=0) 
            {
                continue;
            }
            boolean isDuplicate=false;
            for(int j=0;j<nums.length;j++) 
            {
                if(i!=j && nums[i]==nums[j]) 
                {
                    isDuplicate=true;
                    break;
                }
            }
            if(!isDuplicate) 
            {
                return nums[i];
            }
        }
        return -1;
    }
}
