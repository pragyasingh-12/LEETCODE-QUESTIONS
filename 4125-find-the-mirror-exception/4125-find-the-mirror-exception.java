class Solution {
    public int findMirrorException(int[] nums) {
        for(int i=0;i<nums.length;i++) 
        {
            int curr=nums[i];
            int rev=0;
            while(curr>0) 
            {
                int ld=curr%10;
                rev=rev*10+ld;
                curr=curr/10;
            }
            boolean found=false;
            for(int j=0;j<nums.length; j++) 
            {
                if(nums[j]==rev) 
                {
                    found=true;
                    break;
                }
            }
            if(!found) 
            {
                return nums[i];
            }
        }
        return -1;
    }
}
