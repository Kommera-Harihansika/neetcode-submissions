class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i:nums)
        {
            mp.put(i,mp.getOrDefault(i,0)+1);
        }
        List<Map.Entry<Integer,Integer>> l=new ArrayList<>(mp.entrySet());
        l.sort((a,b)->{ return b.getValue()-a.getValue();});
        int[] a=new int[k];
        for(int i=0;i<k;i++ )
        {
           a[i]=l.get(i).getKey();
        }
        return a;
    }
}
