class Solution {
    public void duplicateZeros(int[] arr) {
        int[] newarr=new int[arr.length];
        int j=0;
        for(int i=0;i<arr.length && j<arr.length;i++)
        {
            int curr=arr[i];
            if(curr==0)
            {
                newarr[j]=0;
                if(j+1<arr.length)
                {
                    newarr[j+1]=0;
                }
                j+=2;
            }
                else
                {
                    newarr[j]=arr[i];
                    j++;
                }
        }
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=newarr[i];
        }
    }
}