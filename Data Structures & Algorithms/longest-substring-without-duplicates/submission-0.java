class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> se=new HashSet<>();
        int m=0;
        int l=0;
        for(int r=0;r<s.length();r++)
        {
            if(se.contains(s.charAt(r)))
            {
                 while(se.contains(s.charAt(r)))
                 {
                 se.remove(s.charAt(l));
                 l++;
                 }
                m=Math.max(m,r-l+1);
                
            }
                se.add(s.charAt(r));
                m=Math.max(m,r-l+1);
        }
        return m;    
    }
}
