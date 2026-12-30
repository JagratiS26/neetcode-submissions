class Solution {
    public int shipWithinDays(int[] weights, int days) 
    {
    int sum=0,max=0;
    for(int i:weights)
    {
        sum+=i;
        max=Math.max(i,max);
    }
    int ans=max;   
    while(max<=sum)
    {
        int mid=(sum-max)/2+max;
        if(check(weights,mid,days))
          {
            ans=mid;
            sum=mid-1;
          }
          else
           max=mid+1;
    } 
    return ans;
    }
    boolean check(int [] w,int mid,int d)
    {
        int days=1;
        int sum=0;
        for(int i=0;i<w.length;i++)
        {
            sum+=w[i];
            if(sum>mid)
             {
                days++;
                sum=w[i];
             }
        }
        return days<=d;
    }

}