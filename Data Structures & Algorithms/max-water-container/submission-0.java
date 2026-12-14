class Solution {
    public int maxArea(int[] heights) {
        int l=0;
        int r=heights.length-1;
        int ws=0;
        while(l<r)
        {
             ws=Math.max(ws,(r-l)*Math.min(heights[l],heights[r]));
             
            if(heights[l]<heights[r])
            {
                l++;
            }
            else
            {
                r--;
            }
        }
        return ws;
    }
}
