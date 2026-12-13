class Solution {
    public int longestConsecutive(int[] nums) {
       Set<Integer> s=new HashSet<>();
     for(int i:nums)
     {
        s.add(i);
     }
     int l=0;
     for(int i:s)
     {
        if(!s.contains(i-1))
        {
               int cs=i;
               int c=1;
               while(s.contains(cs+1))
               {
                cs+=1;
                c+=1;
               }
               l=Math.max(l,c);  
        }
     }   
     return l;
    }
}