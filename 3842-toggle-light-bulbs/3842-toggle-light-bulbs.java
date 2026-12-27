class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        int[] arr=new int[bulbs.size()];
        for(int i=0;i<bulbs.size();i++)
        {
            arr[i]=bulbs.get(i);
        }
        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i]==arr[i+1])
            {
                bulbs.remove(Integer.valueOf(arr[i]));
                bulbs.remove(Integer.valueOf(arr[i+1]));
                i++;
            }
        }
        return bulbs;
    }
}