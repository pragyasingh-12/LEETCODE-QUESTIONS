class Solution {
    public int reverseDegree(String s) {
        int j=1;
        int ans=0;
        for(int i=0;i<s.length();i++)
        {
            int a=26;
            for(char ch='a';ch<='z';ch++)
            {
                if(s.charAt(i)==ch)
                {
                    ans=ans+a*j;
                }
                a--;
            }
            j++;
        }
        return ans;
    }
}