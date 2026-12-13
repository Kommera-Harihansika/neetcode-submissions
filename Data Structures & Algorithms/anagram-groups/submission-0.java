class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> mp=new HashMap<>();
        for(String s:strs)
        {
            char[] d=s.toCharArray();
            Arrays.sort(d);
            String p=new String(d);
            if(!mp.containsKey(p))
            {
                mp.put(p,new ArrayList<>());
                mp.get(p).add(s);
            }
            else
            {
                mp.get(p).add(s);
            }
        }
        List<List<String>> l=new ArrayList<>();
        for(Map.Entry<String,List<String>> m:mp.entrySet())
        {
            List<String> o=new ArrayList<>();
            for(String s:m.getValue())
            {
                o.add(s);
            }
            l.add(o);
        }
        return l;
    }
}
