class Solution {
    public int findJudge(int n, int[][] trust) 
    {
      List<List<Integer>>list=new ArrayList<>(n);
      for(int i=0;i<n;i++)
        list.add(new ArrayList<Integer>());
      for(int x[]:trust)
      {
        list.get(x[0]-1).add(x[1]);
      }
      ArrayList<Integer> candy=new ArrayList<>();
      for(int i=0;i<n;i++)
       if(list.get(i).size()==0)
         candy.add(i+1);
      for(Integer x:candy)
      {
        int count=0;
        for(int i=0;i<n;i++)
          if(check(list.get(i),x))
            count++;
        if(count==n-1)
          return x;
      }
     return -1;
    }
    boolean check(List<Integer> arr,int target)
    {
        for(Integer i:arr)
          if(i==target)
            return true;
        return false;
    }
}