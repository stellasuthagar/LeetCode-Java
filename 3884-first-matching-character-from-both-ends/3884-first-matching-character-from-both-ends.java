class Solution {
    public int firstMatchingIndex(String s) 
    {
        int n=s.length();
         int h=-1;
        for(int i=0;i<n;i++)
        {
            if(s.charAt(i)==s.charAt(n-i-1))
            {
                h=i;
               return h;
            }
        }
        return h;
    }
}