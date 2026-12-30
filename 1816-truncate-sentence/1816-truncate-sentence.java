class Solution {
    public String truncateSentence(String s, int k) {
        String[] words=s.split(" ");
        String[] ch2=new String[k];
        for(int i=0;i<k;i++)
        {
            ch2[i]=words[i];
        }
        return String.join(" ",ch2);
    }
}