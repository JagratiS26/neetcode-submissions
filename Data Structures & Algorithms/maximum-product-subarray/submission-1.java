class Solution {
    public int maxProduct(int[] nums) {
      int max=nums[0],min=nums[0],mul=nums[0];
       for(int i=1;i<nums.length;i++)
       {
         int temp=max*nums[i];
         max=Math.max(Math.max(nums[i],temp),nums[i]*min);
         min=Math.min(Math.min(nums[i],temp),min*nums[i]);
         mul=Math.max(mul,max);
       }
       return mul;
        
    }

}
