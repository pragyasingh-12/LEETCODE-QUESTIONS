class Solution {
    public int triangularSum(int[] nums) {
        int n=nums.length;
        if(nums.length==1)
        {
            return nums[0];
        }
        while(nums.length>1)
        {
            int[] newnums=new int[nums.length-1];
            for(int i=0;i<nums.length-1;i++)
            {
               newnums[i]=(nums[i]+nums[i+1])%10;
            }
            nums=newnums;
            n--;
        }
        return nums[0];
    }
}