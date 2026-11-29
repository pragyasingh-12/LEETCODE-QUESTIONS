class Solution {
    public boolean validMountainArray(int[] arr) {
        if(arr.length<3)
        {
            return false;
        }
        boolean peak=false;
        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i]==arr[i+1])
            {
                return false;
            }
            else if(arr[i]<arr[i+1])
            {
                if(peak)
                {
                    return false;
                }
            }
            else
            {
                if(i==0)
                {
                    return false;
                }
                peak=true;
            }
        }
        return peak;
    }
}