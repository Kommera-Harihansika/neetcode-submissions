class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
        {
            return false;
        }
          char[] d=s.toCharArray();
          Arrays.sort(d);
          char[] e=t.toCharArray();
          Arrays.sort(e);
          for(int i=0;i<s.length();i++)
          {
               if(d[i]!=e[i])
               {
                      return false;
               }
          }
          return true;
    }
}
