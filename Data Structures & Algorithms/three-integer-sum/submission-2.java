class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> li=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++)
        {
               int j=i+1;
                int k=nums.length-1;
                   while(j<k)
                   {
                    if(nums[i]+nums[j]+nums[k]==0)
                    {
                List<Integer> l=new ArrayList<>();
                        l.add(nums[i]);
                        l.add(nums[j]);
                        l.add(nums[k]);
                        Collections.sort(l);
                        if(!li.contains(l))
                        {
                        li.add(l);
                        }
                        j++;
                        k--;
                        while(k<nums.length && k==i)
                        {
                            k++;
                        }
                        while(j<k && j==k)
                        {
                            j--;
                        }
                    }
                     else if(nums[i]+nums[j]+nums[k]>0)
                     {
                        k--;
                     } 
                     else
                     {
                        j++;
                     }
                    }
              
            
        }
        return li;
    }
}
