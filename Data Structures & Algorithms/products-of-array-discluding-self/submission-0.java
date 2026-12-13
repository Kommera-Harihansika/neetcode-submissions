class Solution {
    public int[] productExceptSelf(int[] nums) {
     int[] r=new int[nums.length];
     int p=1;
     for(int i=0;i<nums.length;i++)
     {
        r[i]=p;
        p*=nums[i];
     }   
     int s=1;
     for(int i=nums.length-1;i>=0;i--)
     {
        r[i]*=s;
        s*=nums[i];
     }
     return r;
    }
}  
