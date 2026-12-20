class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int count=0;
        for(int i=0;i<limits.length;i++)
        {
            int curr=limits[i];
            for(char ch:word.toCharArray())
            {
                if(ch==chars.charAt(i)&&curr>0)
                {
                    count++;
                    curr--;
                }
            }
        }
        return count;
    }
}