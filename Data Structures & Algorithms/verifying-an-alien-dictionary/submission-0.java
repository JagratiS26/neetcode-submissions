class Solution {
    public boolean isAlienSorted(String[] words, String order) 
    {
        int n=words.length;
        for(int i=0;i<n-1;i++)
        {
           if(!check(words[i].toCharArray(),words[i+1].toCharArray(),order))
             return false;
        }
        return true;
    }
    boolean check(char ch[],char c2[],String order)
    {
      int i=0,j=0;
      while(i<ch.length&&j<c2.length)
      {
        int x=order.indexOf(ch[i]);
        int y=order.indexOf(c2[j]);
        if(x>y)
          return false;
        if(x<y)
           return true;
        i++;j++;
      }
      return ch.length<=c2.length;
    }
}