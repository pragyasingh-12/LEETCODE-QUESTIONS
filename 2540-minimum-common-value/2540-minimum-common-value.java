class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        for(int i=0;i<nums1.length;i++)
        {
            int curr=nums1[i];
            for(int j=0;j<nums2.length;j++)
            {
                if(curr==nums2[j])
                {
                    return nums2[j];
                }
                if(nums2[j]>curr)
                {
                    break;
                }
            }
        }
        return -1;
    }
}